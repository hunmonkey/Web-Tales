# Upstream Sync Procedure

First verified during SV-001 on 2026-06-18. Rewritten for SV-1341 on
2026-12-19, when a plain `git merge` stopped being possible
([ADR-0024](ADR/ADR-0024-upstream-sync-by-file-merge.md)).

This document and `docs/upstream-sync/` name the upstream project. That is a
deliberate exception to the branding rule: the sync cannot be described, or
repeated, without the real names.

## Current baseline

- Project remote: `origin` -> `https://github.com/hunmonkey/Web-Tales.git`
- Upstream remote: `upstream` -> `https://github.com/gotson/komga.git`
- Upstream push URL: `DISABLED`
- Base tag: upstream `1.30.3` (commit `d47baee44c8382b3d2eb66d4b65a14d1dc9d6f30`)
- Previous base tag: upstream `1.24.4` (commit `9c84690a07aa7dcc5c54b58dd67de3fb8b9deb5d`)
- Active development branch: `dev`
- Deployment branch: `main`

## Why not `git merge`

- The history was rewritten before the repository was made public; the only
  commit still shared with upstream is from 2019.
- Every upstream name was replaced: directories `komga*` -> `tales*`, package
  `org.gotson.komga` -> `org.tales`, and `komga` / `Komga` / `KOMGA` ->
  `tales` / `Tales` / `TALES` in file contents. Library coordinates that
  contain the upstream author's name (`com.github.gotson...`) are real
  dependencies and keep their names.

## What is not taken from upstream

Repeat these exclusions at every sync. `docs/upstream-sync/excludes.txt` holds
the path list for the script.

| Left out | Why |
| --- | --- |
| `next-ui/` and everything that builds, serves or links to it | Second web UI (Vue 3). This project keeps one UI. |
| Upstream icon artwork | Upstream brand. |
| Kobo and KOReader sync, `BOOK_PROJECTION`, the KOReader hash migration | Removed here by ADR-0017, with their tables and columns. |
| `.github/`, `CHANGELOG.md`, `README.md`, `SECURITY.md`, `AGENTS.md`, `CONTRIBUTING.md`, `DEVELOPING.md`, `scripts/`, `res/` | Upstream's own repository housekeeping. |
| `komga/docs/openapi.json` | Generated; regenerate it here instead. |
| `komga-webui/package-lock.json` | Regenerate with `npm install` after merging `package.json`. |

For 1.30.3 the `next-ui` wiring and the icon change were removed by building a
merge target first: upstream `1.30.3` with these commits reverted, newest
first: `78c40fd2`, `dca0769d`, `758f6ee9`, `d234dea7`, `6d937d91`,
`57de2e8e`, `66a8f6af`, `50094a17`, `ee79798a`, `c802267e`, `531e3b23`.
Find the equivalent commits of the next range with
`git log --oneline <old>..<new> -- next-ui komga/build.gradle.kts`.

## Sync steps

1. Make sure nothing is uncommitted that you are not prepared to merge into,
   and record a restore point (`git update-ref refs/backup/pre-upstream-sync
   $(git stash create)` or a commit on a side branch).
2. `git fetch upstream --tags`. Read the release notes between the two tags
   for security fixes, database migrations and dependency jumps.
3. Build the merge target in a scratch worktree of the upstream tag: revert
   the commits that wire in excluded features, and keep the result as a ref.
4. Dry run, which changes nothing in the repository:

   ```bash
   python docs/upstream-sync/upstream_sync.py . <old-tag> <target-ref> <out-dir> \
     $(sed 's/^/--exclude /' docs/upstream-sync/excludes.txt)
   ```

   Read `<out-dir>/report.json`: `conflict`, `modified-but-absent-in-fork`,
   `delete-but-fork-modified` and `add-exists-different` need a decision.
5. Run it again with `--apply`, then resolve the conflict markers
   (`<<<<<<< fork` / `>>>>>>> upstream-target`) by hand. Priority: keep
   upstream behaviour, keep this project's hooks small.
6. Database migrations: see the rule below.
7. Remove what the merge brought in for excluded features. Search for
   `kobo`, `koreader`, `kepub`, `nextui`, `next-ui`, case-insensitive, in
   sources, tests, locale files and tray resources.
8. Server: compile, `ktlintFormat`, the full test suite.
9. Web UI: `npm install`, lint, `tsc`, unit tests, build.
10. Build the JAR with the web UI inside and smoke-test it against a copy of
    a real configuration directory.
11. Update the baseline above, record the work in `docs/BACKLOG.md`, then
    merge to `dev`, and to `main` once verified.

## Database migrations

Never modify or renumber an existing upstream or Tales Flyway migration to resolve ordering. Add a new corrective migration when required.

- An upstream migration whose version is higher than every migration already
  applied here is taken unchanged.
- One whose version is lower would be refused by Flyway. Its statements are
  carried by a new migration with a current version, and the upstream file is
  not added. Done once so far: upstream `V20260225161438__tags_view.sql` is
  `V20261219120000__series_and_book_tag_view.sql` here.
- A migration that only serves an excluded feature is not added.

## Things that bit the 1.30.3 sync

- **Binary test fixtures.** The rename also replaced bytes inside sample
  archives. junrar 8 verifies RAR header checksums, so the patched samples
  stopped extracting; their header checksums were recomputed. Expect the same
  for any library that starts verifying a container checksum.
- **Two Gradle builds at once.** An IDE that builds the project in the
  background shares `tales/build` and the task history in `.gradle/` with a
  command-line build, and each deletes the other's output as stale. Close the
  IDE's Gradle build or give the command-line build its own
  `--project-cache-dir` and build directory.
- **Kotlin import order.** Upstream sorts its own package among the others;
  under the mapped name it sorts elsewhere. The script re-sorts import blocks
  on both sides before merging, otherwise every import change conflicts.
