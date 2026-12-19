# ADR-0024: Sync with Upstream by Per-File Three-Way Merge, Without the Second UI

- Status: Accepted — the owner asked for the upstream 1.30.3 merge on
  2026-12-19. The method and the exclusions below were chosen while carrying
  it out; they are recorded here so they can be reviewed, and reversed, before
  the work is committed.
- Date: 2026-12-19
- Tickets: SV-1341
- Related: `docs/UPSTREAM_SYNC.md`,
  [ADR-0017](ADR-0017-remove-kobo-and-koreader-sync.md),
  [ADR-0019](ADR-0019-reduce-to-folder-and-reader-app.md)

## Context

`docs/UPSTREAM_SYNC.md` described a plain `git merge` of an upstream release
tag. That stopped being possible:

- The repository history was rewritten before it was made public. The only
  commit this repository still shares with upstream is from 2019, so git sees
  every file as changed on both sides.
- Every upstream name was replaced (directories, packages, class names,
  configuration keys), so upstream paths no longer exist here.

Upstream moved from 1.24.4 (2026-04-24) to 1.30.3 (2026-12-08) in 561 commits.
Measured with `git diff --name-status 1.24.4 1.30.3`:

- 765 files are `next-ui`, a second web UI written for Vue 3;
- about 180 server files, 30 files of the existing web UI, 27 tray files and
  the build files make up the rest.

The server part carries what the 2026-12-19 audit asked for: missing
content-restriction checks on several endpoints, a race in first-user
creation, thread-safety fixes, and newer archive, PDF and image libraries.

## Decision

### 1. Method

A release range is merged file by file:

- base = the file at the old upstream tag, theirs = the file at the new one,
  both with upstream names mapped to this project's names; ours = the working
  tree;
- `git merge-file` produces the result; conflicts are resolved by hand;
- files upstream added are added under the mapped path, files it deleted are
  deleted when this project had not changed them.

The script is `docs/upstream-sync/upstream_sync.py`; the paths it is told to
skip are in `docs/upstream-sync/excludes.txt`. It runs without `--apply` first
and reports what would conflict.

### 2. What is left out

- **`next-ui/` and the commits that wire it in.** This project has its own
  reader and UI on Vue 2 and is being reduced to folders plus reader
  (ADR-0019); a second UI is neither built nor served. The target of the merge
  is therefore upstream 1.30.3 with these commits reverted: `531e3b23`,
  `c802267e`, `ee79798a`, `50094a17`, `66a8f6af`, `57de2e8e`, `6d937d91`,
  `d234dea7`.
- **Upstream icon artwork**: `758f6ee9`, `dca0769d`, `78c40fd2` (reverted in
  the same target). The icons are the upstream brand.
- **Kobo and KOReader changes.** ADR-0017 removed both, with their tables and
  columns. Upstream changes to files that no longer exist here are skipped,
  and so are the `BOOK_PROJECTION` table and classes (a cache for Kobo
  downloads) and the migration that resets `FILE_HASH_KOREADER`, a column this
  project dropped.
- **Upstream's repository housekeeping**: `.github/`, `CHANGELOG.md`,
  `README.md`, `SECURITY.md`, `AGENTS.md`, `scripts/`.

### 3. Database migrations

Upstream migration files are taken unchanged when their version is higher
than every migration this project has already applied. One is not:
`V20260225161438__tags_view.sql` is older than migrations already applied in
production, so Flyway would refuse it. Following the standing rule (never
renumber, add a corrective migration), its statement is carried by a new
migration with a current version, and the upstream file is not added.

### 4. What is taken although it is large

- Gradle 9.8.2, Kotlin 2.4.10, Spring Boot 3.5.16 and the library updates.
- HTTP sessions stored in a third SQLite file (`sessions.sqlite`) in the
  configuration directory, upstream's new default. Logins now survive a
  restart.
- RAR5 and solid RAR archives read in plain Java (junrar 8); the native
  `libarchive` dependency goes away, from the Docker image too. This project's
  archive limits stay in front of the new reader, with one adjustment: in a
  solid archive the entries share one compressed stream, so the compression
  ratio is checked once over the whole archive instead of per entry. Reading
  one page of a solid archive unpacks every entry before it; that cost is
  upstream's and is accepted.
- New API surface that came with the range (v2 referential endpoints, notable
  entities from ComicInfo, public settings). Nothing in this project's UI uses
  it yet; leaving it out would mean hand-editing dozens of shared files and
  would make the next sync harder.

### 5. Upstream additions for excluded features are removed after the merge

The merge is textual, so it also brings changes that only serve a feature this
project removed (KOReader hashes in the scanner and its tests, a tray menu
entry and locale keys for the second UI). They are deleted by hand after the
merge; the sync document lists the words to search for.

## Consequences

- A sync is repeatable: the same script with the next pair of tags.
- The exclusions have to be repeated at every sync. `docs/UPSTREAM_SYNC.md`
  lists them.
- The mapping and the sync documents necessarily name the upstream project.
  That is an exception to the branding rule, alongside the licence notice in
  `README.md`.
- Removing more server features (ADR-0019 Phase D) will turn more upstream
  changes into "file no longer exists here", which the script reports and
  skips.
