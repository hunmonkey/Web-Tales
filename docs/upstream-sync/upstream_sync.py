#!/usr/bin/env python3
"""Three-way merge of an upstream release range into the renamed fork.

The fork's history no longer shares a usable ancestor with upstream and every
upstream name was renamed, so `git merge` cannot be used. For each file that
upstream changed between BASE and TARGET this script maps the path and the
text to the fork's names and merges (ours = working tree, base = mapped BASE,
theirs = mapped TARGET) with `git merge-file`.

  python upstream_sync.py REPO BASE TARGET OUT_DIR [--apply] [--exclude PREFIX ...]

Without --apply nothing in REPO changes: results go to OUT_DIR/tree and the
report to OUT_DIR/report.json.
"""
import json
import os
import subprocess
import sys


def map_path(p):
    p = p.replace('org/gotson/komga', 'org/tales')
    return p.replace('komga', 'tales').replace('Komga', 'Tales').replace('KOMGA', 'TALES')


def map_text(s):
    s = s.replace('org.gotson.komga', 'org.tales').replace('org/gotson/komga', 'org/tales')
    return s.replace('komga', 'tales').replace('Komga', 'Tales').replace('KOMGA', 'TALES')


def sort_kotlin_imports(text):
    """Order the import block the way ktlint leaves it in this project.

    Upstream sorts its own package among the others; under the mapped name it
    sorts elsewhere, and this project's files were re-sorted after the rename.
    Without this every upstream import change conflicts.
    """
    lines = text.split('\n')
    idx = [i for i, l in enumerate(lines) if l.startswith('import ')]
    if not idx:
        return text
    start, end = idx[0], idx[-1]
    block = [l for l in lines[start:end + 1] if l.strip()]
    if any(not l.startswith('import ') for l in block):
        return text

    def key(line):
        name = line[7:].strip()
        if ' as ' in name:
            group = 4
        elif name.startswith('java.'):
            group = 1
        elif name.startswith('javax.'):
            group = 2
        elif name.startswith('kotlin.'):
            group = 3
        else:
            group = 0
        return group, name.replace('`', '')

    return '\n'.join(lines[:start] + sorted(block, key=key) + lines[end + 1:])


def git(repo, *args, text=False):
    r = subprocess.run(['git', '-C', repo, *args], capture_output=True)
    if r.returncode != 0:
        raise RuntimeError(f"git {' '.join(args)}: {r.stderr.decode(errors='replace')}")
    return r.stdout.decode('utf-8') if text else r.stdout


def blob(repo, ref, path):
    return git(repo, 'cat-file', 'blob', f'{ref}:{path}')


def as_text(b, path=''):
    """Mapped, LF-normalised text, or None when the bytes are not UTF-8 text."""
    if b'\x00' in b[:8000]:
        return None
    try:
        t = map_text(b.decode('utf-8')).replace('\r\n', '\n')
    except UnicodeDecodeError:
        return None
    return sort_kotlin_imports(t) if path.endswith(('.kt', '.kts')) else t


def main():
    args = sys.argv[1:]
    apply = '--apply' in args
    excludes = []
    while '--exclude' in args:
        i = args.index('--exclude')
        excludes.append(args[i + 1])
        del args[i:i + 2]
    args = [a for a in args if a != '--apply']
    repo, base, target, out = args
    tree = os.path.join(out, 'tree')
    tmp = os.path.join(out, 'tmp')
    os.makedirs(tree, exist_ok=True)
    os.makedirs(tmp, exist_ok=True)

    report = []
    lines = git(repo, 'diff', '--name-status', '-M', '-z', base, target, text=True).split('\0')
    i = 0
    entries = []
    while i < len(lines) and lines[i]:
        st = lines[i]
        if st[0] in 'RC':
            entries.append((st[0], lines[i + 1], lines[i + 2]))
            i += 3
        else:
            entries.append((st[0], lines[i + 1], lines[i + 1]))
            i += 2

    def ours_path(p):
        return os.path.join(repo, map_path(p).replace('/', os.sep))

    def read_ours(p):
        fp = ours_path(p)
        if not os.path.isfile(fp):
            return None
        with open(fp, 'rb') as f:
            return f.read()

    def emit(rel, data, crlf=False):
        """Write a result under OUT/tree and, with --apply, into the repo."""
        if isinstance(data, str):
            data = (data.replace('\n', '\r\n') if crlf else data).encode('utf-8')
        for root in ([tree, repo] if apply else [tree]):
            fp = os.path.join(root, rel.replace('/', os.sep))
            os.makedirs(os.path.dirname(fp), exist_ok=True)
            with open(fp, 'wb') as f:
                f.write(data)

    def remove(rel):
        if apply:
            fp = os.path.join(repo, rel.replace('/', os.sep))
            if os.path.isfile(fp):
                os.remove(fp)

    def merge3(ours, base_t, theirs_t):
        names = [os.path.join(tmp, n) for n in ('ours', 'base', 'theirs')]
        for n, c in zip(names, (ours, base_t, theirs_t)):
            with open(n, 'w', encoding='utf-8', newline='\n') as f:
                f.write(c)
        r = subprocess.run(['git', 'merge-file', '-p', '--diff3', '-L', 'fork', '-L', 'upstream-base',
                            '-L', 'upstream-target', *names], capture_output=True)
        if r.returncode < 0 or r.returncode > 127:
            raise RuntimeError(r.stderr.decode(errors='replace'))
        return r.stdout.decode('utf-8'), r.returncode

    for st, old, new in entries:
        if any(old.startswith(e) or new.startswith(e) for e in excludes):
            report.append({'status': st, 'path': new, 'result': 'excluded'})
            continue
        dst = map_path(new)
        src = map_path(old)
        rec = {'status': st, 'path': new, 'fork_path': dst}
        ours_b = read_ours(old)
        if st == 'A':
            theirs_b = blob(repo, target, new)
            theirs_t = as_text(theirs_b, new)
            if ours_b is None:
                emit(dst, theirs_t if theirs_t is not None else theirs_b)
                rec['result'] = 'added'
            else:
                ours_t = as_text(ours_b)
                same = (ours_t == theirs_t) if theirs_t is not None else (ours_b == theirs_b)
                rec['result'] = 'add-identical' if same else 'add-exists-different'
        elif st == 'D':
            base_b = blob(repo, base, old)
            if ours_b is None:
                rec['result'] = 'delete-already-absent'
            else:
                base_t, ours_t = as_text(base_b, old), as_text(ours_b)
                same = (ours_t == base_t) if base_t is not None else (ours_b == base_b)
                if same:
                    remove(src)
                    rec['result'] = 'deleted'
                else:
                    rec['result'] = 'delete-but-fork-modified'
        else:  # M, R, T
            base_b, theirs_b = blob(repo, base, old), blob(repo, target, new)
            if ours_b is None:
                # the fork may already hold the file at the new place
                moved = read_ours(new) if st == 'R' else None
                rec['result'] = 'modified-but-absent-in-fork' if moved is None else 'rename-fork-has-target'
                report.append(rec)
                continue
            base_t, theirs_t, ours_t = as_text(base_b, old), as_text(theirs_b, new), as_text(ours_b)
            crlf = b'\r\n' in ours_b
            if None in (base_t, theirs_t, ours_t):
                if ours_b == base_b:
                    emit(dst, theirs_b)
                    rec['result'] = 'binary-updated'
                else:
                    rec['result'] = 'binary-conflict'
            elif ours_t == base_t:
                emit(dst, theirs_t, crlf)
                rec['result'] = 'updated'
            elif ours_t == theirs_t or base_t == theirs_t:
                rec['result'] = 'already-same'
            else:
                merged, conflicts = merge3(ours_t, base_t, theirs_t)
                emit(dst, merged, crlf)
                rec['result'] = 'conflict' if conflicts else 'merged'
                rec['conflicts'] = conflicts
            if st == 'R' and src != dst and rec['result'] in ('updated', 'merged', 'conflict', 'binary-updated'):
                remove(src)
                rec['renamed_from'] = src
        report.append(rec)

    with open(os.path.join(out, 'report.json'), 'w', encoding='utf-8') as f:
        json.dump(report, f, indent=1)
    counts = {}
    for r in report:
        counts[r['result']] = counts.get(r['result'], 0) + 1
    for k in sorted(counts, key=counts.get, reverse=True):
        print(f'{counts[k]:5d}  {k}')
    print('conflict hunks:', sum(r.get('conflicts', 0) for r in report))


if __name__ == '__main__':
    main()
