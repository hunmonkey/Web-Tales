# ShelfView Backlog

The detailed acceptance criteria are in `SHELFVIEW_MASTER_DEVELOPMENT_PLAN.md`.
Work in order unless an ADR explicitly changes dependencies.

## Project closure

Owner decision on 2026-06-19: the implemented ShelfView/Web-Tales feature set is
enough for the current project. Remaining release-hardening checklist items are
closed as "not pursued for now" rather than treated as active development work.

## M0 Foundation

- [x] SV-000 Repository audit and code map
- [x] SV-001 Base tag, remotes, upstream sync policy, license preservation
- [x] SV-002 Local backend/frontend baseline and test results
- [x] SV-003 Feature flag, `/read-v2/:bookId` shell and old-reader fallback

## M1 Manifest and shell

- [x] SV-100 Versioned Manifest domain, DTO and one fixed-page response
- [x] SV-101 TypeScript Manifest model and API service
- [x] SV-102 Unified reader loading/error shell and one page display

## M2 Fixed page reader

- [x] SV-200 FixedPageAdapter
- [x] SV-201 Single/double/continuous/LTR/RTL/fit modes
- [x] SV-202 Content-only CSS filters and presets
- [x] SV-203 Keyboard, touch, focus and accessibility

## M3 Position, bookmarks and preferences

- [x] SV-300 New Flyway migration and repositories
- [x] SV-301 Extended position API
- [x] SV-302 Multiple bookmark API
- [x] SV-303 Scoped preference API
- [x] SV-304 Frontend restore, debounce save and bookmark/settings UI

## M4 TXT

- [x] SV-400 Scanner/domain design spike and ADR
- [x] SV-401 TXT scan and analysis
- [x] SV-402 TXT content and encoding API
- [x] SV-403 TextReflowAdapter and themes
- [x] SV-404 Stable paragraph/character Locator

## M4.5 ZIP internal mixed content

- [x] SV-450 ZIP internal TXT/PDF/JPG/GIF design spike and ADR
- [x] SV-451 ZIP internal TXT content and encoding integration
- [x] SV-452 ZIP internal PDF/JPG/GIF page delivery and validation
- [x] SV-453 Mixed ZIP manifest, reader routing and regression tests (cover-candidate exposure remains future UX/detail work)

## M5 Image-directory books

- [x] SV-500 Library setting and `.shelfview-book` domain rule
- [x] SV-501 Scan, natural sort, MIME/dimension validation and metadata
- [x] SV-502 Page delivery and cache integration
- [x] SV-503 Change, move, delete and marker lifecycle

## M6 Compatibility and UX

- [x] SV-600 Existing Tales progress compatibility
- [x] SV-601 Corrupt/missing/network/encoding recovery UX
- [x] SV-602 Desktop browser validation closed by owner; Chrome/Edge automation exists, Firefox manual gate is not pursued for now

## M7 Operations

- [x] SV-700 CI checks (workflow green on GitHub Actions: change-detection, backend tests, frontend lint/test/build, Docker image)
- [x] SV-701 Versioned multi-arch Docker image (render script + CI build; live image build validated on GitHub Actions)
- [x] SV-702 Unraid install, backup, upgrade and rollback guide

## M8 Release

- [x] SV-800 Threat model
- [x] SV-801 Performance baseline closed by owner; detailed measurements and owner targets are not pursued for now
- [x] SV-802 Dependency/license/notice audit
- [x] SV-803 v1.0 release candidate closed by owner; live Unraid build/deploy verification is the final acceptance point for now

## Deferred after closure

- [x] PDF.js text layer, search and document links closed by owner-declined
  reader/PDF recommendation items 7-8; ADR-0011 remains future planning only
  until explicit owner approval
- [x] WebGL sharpening, background cleanup and adaptive monochrome
- [x] Browser-local file opening with zip.js
- [x] Offline PWA
- [x] EPUB reader unification

## Reopened Quick Wins from `0620.txt`

Owner request on 2026-06-20: use `0620.txt` as a scoped improvement roadmap and
continue one `SV-xxx` ticket at a time.

- [x] SV-910 QW-1 fixed-page mouse wheel zoom and drag panning
- [x] SV-911 QW-2 fixed-page 90-degree rotation and `R` shortcut
- [x] SV-912 QW-3 TXT client-side search and jump
- [x] SV-913 QW-4 TXT reader brightness slider
- [x] SV-914 QW-5 fixed-page thumbnail filmstrip and direct page jump
- [x] SV-915 QW-6 bundled OFL Korean web fonts
- [x] SV-916 QW-7 double-page cover-alone toggle
- [x] SV-917 QW-8 fixed-page slideshow mode
- [x] SV-919 QW-10 fixed-page image enhancement filter preset

## 0620 phased roadmap

The immediate Quick Wins from `0620.txt` are complete. Larger roadmap phases
remain tracked as future work because they require component decomposition,
ADRs, dependency/license review, or broader product decisions.

- [x] SV-900 Phase 0 reader core decomposition
- [x] SV-901 Phase 0 viewport controller extraction
- [x] SV-902 Phase 0 toolbar and drawer component split
- [x] SV-920 Phase 2 EPUB integration ADR
- [x] SV-930 Phase 3 reading aids: TOC, highlight, memo, dictionary and TTS
  - [x] SV-930a Bookmark memo editing using the existing bookmark `note` field
  - [x] SV-930b Mixed-content TOC panel using Manifest item labels
  - [x] SV-930c Text paragraph read-aloud using browser speech synthesis
  - [x] SV-930d Bookmark-backed TXT paragraph highlighting
  - [x] SV-930e TXT paragraph contents panel
  - [x] SV-930f TXT heading-based contents extraction
  - [x] SV-930g Selection dictionary lookup handoff
  - [x] SV-930h Manifest-provided structured TOC support
  - [x] SV-930i Mixed ZIP Manifest contents backend
  - [x] SV-930j PDF outline Manifest contents backend
  - [x] SV-930k EPUB WebPub bridge Manifest and TOC contents backend
  - [x] SV-930l Dedicated highlight model ADR
  - [x] SV-930m Dedicated highlight storage migration and repository
  - [x] SV-930n Dedicated highlight API and selector validation
  - [x] SV-930o Dedicated highlight frontend service and model
  - [x] SV-930p TXT range highlight UI using the dedicated highlight API
  - [x] SV-930q Selected TXT text read-aloud using browser speech synthesis
  - [x] SV-930r Built-in dictionary data source and license ADR
  - [x] SV-930s Dictionary provider UI shell with web lookup fallback
  - [x] SV-930t Local dictionary provider result plumbing without bundled data
  - [x] SV-930u Dictionary pack JSON import parser without bundled data
  - [x] SV-930v TXT read-aloud speed control
  - [x] SV-930w Session-only dictionary pack import UI
  - [x] SV-930x TXT read-aloud browser voice selection
  - [x] SV-930y Browser-local dictionary pack persistence
  - [x] SV-930z Reading-aids browser-local scope closure and server-sync deferral
- [x] SV-940 Phase 4 Tales bookshelf and collection experience
  - [x] SV-940a Bookshelf Tales-reader readiness badge
  - [x] SV-940b Collection/series continuation surface
  - [x] SV-940c Bookshelf/collection polish review and closure
- [x] SV-950 Phase 5 format, performance and image-quality expansion
  - [x] SV-950a Faded-scan display boost preset
  - [x] SV-950b WebGL/Canvas image-quality spike decision
  - [x] SV-950c Phase 5 scope closure
- [x] SV-951 Owner-approved Canvas sharpen prototype

## Reopened reader unification from `0622.txt`

- [x] SV-961 Route supported fixed-page legacy reader entries into ShelfView
  read-v2 while preserving the explicit existing-reader fallback

## Reopened Honeyview-style reader simplification from `0623.txt`

- [x] SV-970 Immersive reader chrome state, guarded Escape toggle and center
  tap discovery
- [x] SV-975 Shrink-only default fixed-page fit when no saved preference exists
- [x] SV-972 Left/center/right tap-zone navigation with reading-direction rules
- [x] SV-973 Toolbar surface reduction and overflow menu
- [x] SV-974 Primary image-filter simplification
- [x] SV-971 Reader chrome idle auto-hide
- [x] SV-976 Text reflow immersive settings simplification
- [x] SV-977 Shortcut help update for the new input map
- [x] SV-978 Reader comfort follow-up: hidden page strip, show-only center tap
  and global keyboard paging

## Reopened nested image archive support from `0624.txt`

- [x] SV-980 One-level nested ZIP/CBZ image archive support for fixed-page ZIP
  books

## Reopened feature/UIUX investigation from 2026-06-25

Docs-only investigation. Pick one ticket at a time if the owner chooses to
implement any of these candidates.

- [x] SV-990 Remove orphaned account API-key and per-user UI settings frontend
  screens after owner confirmation
- [x] SV-991 Batch or summarize user latest-authentication activity for the
  Users screen instead of one request per listed user
- [x] SV-992 Metrics page polish: reduce per-library metric request fan-out,
  add visible empty/error states and decide whether read-progress metrics belong
  on the page
- [x] SV-993 Browser/device evidence pass for Canvas sharpen and future
  image-quality modes
- [x] SV-994 EPUB bridge rollout planning and first implementation slice
- [x] SV-995 PDF text layer, search and document-link exploration with ADR
- [x] SV-996 Archive expansion triage for nested RAR/7Z and mixed top-level
  TXT/PDF plus nested image chapters

## Deferred after SV-996 archive triage

- [x] SV-997 Mixed ZIP one-level nested ZIP/CBZ image chapters
- [x] SV-998 Nested RAR/CBR support spike and ADR
- [x] SV-999 7Z top-level support spike and ADR
- [x] SV-1000 Mixed folder-book model ADR for TXT/PDF plus image chapter
  archives

## Deferred after SV-930 closure

- [x] SV-1001 Server/account-synced dictionary provider storage ADR
- [x] Owner-approved server/account-synced dictionary provider storage
  implementation

## Deferred after SV-950 closure

- [x] Browser/device performance evidence for Canvas sharpen and future WebGL image-quality modes

## Reader improvement and defect sweep from 2026-07-25

Owner request: review the document/comic reader for feature improvements and
defects. The sweep found five items and the owner approved all of them.

- [x] SV-1010 Lazy page and thumbnail image loading so continuous scroll and the
  thumbnail strip stop requesting every page at once
- [x] SV-1011 Mixed ZIP page HTTP cache headers matching the other page APIs
- [x] SV-1012 Reset the failed-page-image state when paging inside mixed and text
  books so a load failure no longer keeps the error screen
- [x] SV-1013 Prefetch a full double-page spread ahead instead of one page
- [x] SV-1014 Restore a clean `tsc --noEmit` pass so the build type-check is a
  real safety net again

## UI/UX pass from 2026-07-25

Owner request after the reader defect sweep. Scored against the applicable parts
of `Rule_UIUX.txt` (1-4 accessibility, 1-5 Korean text, 6-1 plain wording).

- [x] SV-1020 Restore keyboard focus rings that `outline: none` removed, and stop
  focus from looking identical to hover or to the active row
- [x] SV-1021 Stop showing raw English server/browser/archive error text in the
  reader; local archive failures now carry a code the view translates
- [x] SV-1022 Fill the one missing Korean key (`common.image_directory`)
- [x] SV-1023 Add `aria-label` to every icon-only `v-btn` (142 buttons across 54
  files, including 4 in `ShelfViewLocalReader`)

## Codebase audit from 2026-07-25

Owner request after the UI/UX pass. Tests, lint, type-check, auth coverage,
resource handling and Flyway integrity were clean; two problems were found.

- [x] SV-1030 Raise the dependencies that had a non-breaking fix, most
  importantly `axios` (authentication bypass via `validateStatus` prototype
  pollution)
- [x] SV-1031 Repair the `import` ordering that the `org.komga` → `org.tales`
  debrand broke, so `ktlintCheck` passes again (257 files)

### Audit findings deliberately not fixed

- `vue` / `vuex` / `vuetify` advisories need a Vue 3 / Vuetify 3 migration,
  which this project forbids without explicit owner approval.
- `pdfjs-dist` (arbitrary JS execution from a malicious PDF) is pinned through
  `@d-i-t-a/reader`. ShelfView renders PDFs to images server-side, so the
  exposure is limited to the existing EPUB reader route.
- `brace-expansion` and its dependents (`minimatch`, `file-js`, `filehound`,
  `recursive-readdir`, `r2-utils-js`) have no non-breaking fix available.
- CI does not run ktlint (only `:tales:test` and `:tales:bootJar`), which is why
  SV-1031 stayed invisible. Adding it to CI is a separate decision.

### Known follow-up not implemented

- Mixed ZIP books have no thumbnail endpoint, so the thumbnail strip falls back
  to full-size page images (`shelfViewThumbnailUrl` only receives a thumbnail
  template for plain fixed-page books). SV-1010 lazy loading limits this to the
  visible strip, but a real mixed-item thumbnail endpoint would need a new API
  and an ADR.

## Visual identity and main shell refresh from 2026-07-25

Owner request: finish the existing uncommitted Tales visual identity and main
application shell refresh as one scoped ticket.

- [x] SV-1040 Refresh the Tales logo/install/tray assets, light and dark theme
  palette, login/startup/welcome screens, navigation shell, dashboard, empty
  state and book-card surfaces; refresh the offline cache key and cover the
  shared brand assets and primary read action with tests

## Full UI/UX sweep from 2026-07-26

Owner request: audit the whole interface, unify it, make it feel refined, focus
on the reader, and keep the interaction short. SV-1040 refreshed the application
shell but stopped at the reader, which still carries 66 hardcoded colours and a
Material Blue accent that does not match the Tales palette.

- [x] SV-1050 Unify the ShelfView reader with the application design language:
  token-driven surfaces, a minimal top bar (back, title, paging, fit,
  fullscreen, settings), and the unlabelled 20-icon overflow popover rebuilt as
  a labelled settings panel grouped into view / page / text / tools. No feature
  is removed and every existing `data-testid` is preserved, so the toolbar
  contract asserted by `ShelfViewReaderShell.spec.ts` keeps holding.
- [x] SV-1051 Unify icons across the app on the outline family where filled and
  outline variants of the same meaning are currently mixed, and move the
  remaining fallback readers (`DivinaReader`, `EpubReader`,
  `ShelfViewLocalReader`) onto the same tokens.

## Perceived-usability plan from 2026-07-26

Owner request after SV-1050/SV-1051 shipped: plan the next round of work on how
the app *feels* to use, not on how it looks. Recorded as a plan only; nothing
below is implemented. Each item lists the evidence that motivated it and the
check that would close it.

Ordered by how much each one shortens the path to reading, which is the stated
priority.

- [x] SV-1060 Show content-shaped placeholders while a shelf is loading.
  Evidence: `v-skeleton-loader` appears in zero components, and
  `DashboardView.vue` only renders a section when
  `section.loader.items.length !== 0`, so every dashboard row is invisible
  until its request resolves and the page then jumps. `ItemBrowser.vue` has no
  loading state at all. Close when a cold dashboard load shows card-shaped
  placeholders in the final layout positions and the content no longer shifts
  when it arrives.

- [x] SV-1061 Make "carry on where I left off" the first thing on the home
  screen. Evidence: the `KEEP_READING` section already exists
  (`types/tales-clientsettings.ts`, `DashboardView.vue`), and `ItemCard.vue`
  already renders a continuation chip, but reaching either still costs
  dashboard load, scroll, card hover and then the read action. Close when a
  returning reader can resume the most recent book from the first screen
  without scrolling, and when having nothing in progress degrades cleanly.

- [x] SV-1062 Return the reader to wherever the reader came from.
  Evidence: `closeBook()` in `ShelfViewReaderShell.vue` always pushes
  `browse-book` / `browse-oneshot`, so leaving a book opened from a library
  grid or a search result lands on the book detail page and costs another
  click to get back to the list. Close when leaving the reader returns to the
  originating list with its scroll position, while a direct URL visit still
  falls back to the book page.

- [x] SV-1063 Give the reader a thumb-reachable paging control on phones.
  Evidence: paging lives only in the top toolbar, which auto-hides after
  `CHROME_AUTO_HIDE_DELAY_MS`. Side-tap zones exist, so this is comfort rather
  than a blocker, and it must not cover the page. Close when paging and the
  page counter are reachable one-handed on a phone-sized viewport without
  reaching the top of the screen, and when the control hides with the rest of
  the chrome.

- [x] SV-1064 Add the few keyboard shortcuts that browsing lacks.
  Evidence: shortcut handling exists only in the readers
  (`DivinaReader`, `EpubReader`, `ShelfViewReaderShell`, `PagedReader`) and
  `ShortcutHelpDialog` is only opened from readers. Browsing has no focus-search
  or close-panel key. Close when `/` focuses search and `Esc` closes the open
  panel from any browse screen, the existing help dialog lists them, and no
  shortcut fires while typing in an input.

- [x] SV-1065 Fill the empty sections of `Rule_UIUX.txt` (1-1, 1-2, 1-6, 1-7,
  1-8, 3 and 7). Evidence: those headings have no body, so screen-level
  decisions have no written standard; SV-1050/SV-1051 had to write 1-9 and
  1-10 while working. This is a decision-capture ticket, not a code ticket, and
  it needs owner input rather than implementation.

## Reader chrome recovery, reported 2026-07-27

- [x] SV-1066 Make the auto-hidden reader chrome reachable again on a computer.
  Evidence: owner reported that the toolbar, the settings and the back button
  all disappear in `/read-v2` and nothing brings them back. `chromeVisible`
  starts `false` and `CHROME_AUTO_HIDE_DELAY_MS` was 2500, while the only two
  ways back were the 35–65% centre tap zone (`reader-input.ts`) and `Escape`;
  mouse movement did nothing, because `noteChromeActivity()` only extends the
  timer for chrome that is already visible. The centre click was also unreliable
  on fixed-page books: `onReaderPointerDown` opened a pan candidate even when the
  page already fitted the stage, and `shelfViewShouldStartPanning` treated 3px of
  ordinary click drift as a pan, which made `onReaderPointerUp` drop the tap.
  Owner chose to keep the auto-hide and strengthen recovery rather than pin the
  toolbar on desktop. Close when moving the mouse brings the chrome back and
  keeps it up while the pointer keeps moving, and when a centre click with
  normal hand drift always toggles the chrome on a page that fits.

## Duplicated Keep Reading on the dashboard, reported 2026-07-27

- [x] SV-1067 Show "Keep Reading" once on the dashboard. Evidence: owner
  reported the same book appearing twice on `/dashboard`, above and below each
  other. The SV-1061 resume banner and the `KEEP_READING` shelf are both driven
  by `loaderKeepReadingBooks`, and the banner is just `items[0]` of that shelf,
  so with one book in progress the dashboard showed it twice under the same
  title. Owner chose to keep the banner and drop the shelf, accepting that only
  the most recently read book is reachable from the dashboard. Close when the
  dashboard renders exactly one Keep Reading surface and the section switch in
  the recommended-view dialog still turns it off.

## Perceived slowness, reported 2026-07-27

- [x] SV-1068 Stop revalidating every image on every view. Evidence: owner
  reported the whole site feels slow, equally from inside and outside the
  house. Measured on the production host: container CPU 0.09%, 675MB of a 2GB
  heap, SQLite on the SSD pool reading at 1.2GB/s, a cold 20MB read from the
  book array in 20ms, a ZIP page extracted in 40ms, HTTP `/` answered inside
  the container in 2ms, and JS/CSS already Brotli-compressed and edge-cached by
  Cloudflare. The server is not the bottleneck. What remained is that every
  poster and page image was served `max-age=0, must-revalidate`, so each one
  costs a round trip on every render even when the browser already holds it.
  Two earlier suspicions were checked and dismissed: Vuetify's `v-img` already
  defers off-screen images, and `EtagFilterConfiguration` already gives `/api/*`
  an ETag, so nothing was being re-downloaded in full. Close when posters and
  page images are reused from the browser cache without a revalidation request,
  while the rest of the API still revalidates.

### Deliberately not planned

- Reworking navigation into a bottom bar on mobile. The drawer plus
  `LibraryNavigation`'s existing `v-bottom-navigation` already covers the
  common paths, and a second bottom surface would collide with SV-1063.
- Any Vue 3 / Vuetify 3 dependent behaviour. Still forbidden without explicit
  owner approval.

## Loading-state defect sweep from 2026-07-27

Owner asked for a bug fix and chose a codebase sweep over a reported symptom.
The sweep read the SV-1060..SV-1069 diff and found four defects, all in the
loading states those tickets introduced. The owner approved fixing all four.

- [x] SV-1070 Stop the dashboard from getting stuck in its loading state, and
  stop the resume banner from flickering and from showing a stale poster.
  Evidence, three defects in one file:
  1. `loadAll()` in `DashboardView.vue` runs
     `Promise.all([...]).then(() => this.loading = false)` with no `catch`.
     `PageLoader.loadNext()` rethrows whatever the API service threw, and
     `tales-books.service.ts` turns any failure into `throw new Error`. One
     failing loader out of seven leaves `loading` true forever, which pins the
     SV-1060 skeletons on screen, hides the SV-1061 resume banner permanently
     (`resumeBook` returns undefined while loading) and suppresses the
     `allEmpty && !loading` empty state. It also leaves an unhandled rejection.
     This only became visible when SV-1060/SV-1061 made `loading` drive the
     whole screen; before that it only gated the empty state.
  2. Reading a book and returning to the dashboard fires a read-progress SSE
     event, which calls the throttled `reload()` → `loadAll(true)` →
     `loading = true`. The shelves survive because they are gated on
     `items.length !== 0`, but the banner unmounts and remounts, so the page
     jumps up and back down. SV-1060 exists to remove exactly that shift.
  3. The banner builds its poster with `bookThumbnailUrl(id)` and no
     cache-busting query, unlike `ItemCard.vue`, which appends
     `thumbnailCacheBust` on every thumbnail SSE event. SV-1068 now serves
     posters `max-age=86400, private`, so a replaced cover stays stale in the
     banner for up to a day. The `WebMvcConfiguration` comment that justifies
     the poster cache assumes the web UI always cache-busts; the banner is the
     one place that does not.
  Close when a failing dashboard request still resolves the loading state and
  shows whatever loaded, when reloading an already-loaded dashboard leaves the
  banner in place, and when a thumbnail event refreshes the banner poster.

- [x] SV-1071 Stop the browse screens from getting stuck in their loading
  state. Evidence: `BrowseBooks.vue`, `BrowseSeries.vue` and
  `BrowseLibraries.vue` pass `:loading="totalElements === null"` to
  `ItemBrowser`, and `totalElements` is only ever assigned on the success path,
  so a failed load holds the skeletons on screen with no way out. Lower impact
  than SV-1070 because the pre-SV-1060 behaviour was an empty grid rather than
  a stuck one. Close when a failed load leaves the skeleton state and shows the
  existing empty slot.

## Reader toolbar and page stability, reported 2026-07-29

- [x] SV-1072 Pin the reader toolbar and stop the page from moving under it.
  Evidence: owner reported that the top menu never appears in the reader and
  that the page shifts up and down while reading. Two findings, one cause.
  First, `chromeVisible` started `false` on every `setup()`, the only ways in
  were the 35–65% centre tap, mouse movement and `Escape`, and
  `CHROME_AUTO_HIDE_DELAY_MS` took the toolbar away again after five seconds;
  the `shelfview_reader.chrome_hint` snackbar that taught the centre tap only
  ever showed once per browser (`shelfview.chromeHintSeen.v1`), so a reader who
  missed it had no way to learn the gesture. Second, the toolbar is already a
  `position: fixed` overlay, yet `.shelfview-reader-shell--chrome-visible` also
  pushed `.shelfview-reader-shell__stage` from `padding: 16px` to
  `padding-top: 56px` (and to `104px` with the search bar open, in both the
  desktop rules and the narrow-screen media query), so every auto show/hide
  cycle resized the stage by 40px and re-fitted the page. Owner chose a pinned
  toolbar over the auto-hide, and chose to let it overlay the page rather than
  reserve space for it, accepting that the top ~48px of a page sits under the
  translucent toolbar. Close when the toolbar is up as soon as a book opens and
  stays up until the reader hides it with `Escape` or a centre tap, and when
  showing or hiding it never changes the size or position of the page.

## Remove Kobo Sync and KOReader Sync, requested 2026-08-03

- [x] SV-1076 Delete both external device-sync integrations completely, with no
  leftover traces. Owner statement: neither feature is used, the server has no
  reason to reach anything outside itself, and the removal should leave nothing
  behind. See `docs/ADR/ADR-0017-remove-kobo-and-koreader-sync.md`.
  Scope covered: the `/kobo/**` and `/koreader/**` HTTP surfaces and their DTOs;
  the two extra security filter chains and the anonymous `/koreader/users/create`
  exception; the Kobo store reverse proxy and sync-token generator; sync points
  end to end (domain model, repository, lifecycle, jOOQ DAO, the
  `DELETE /api/v1/syncpoints/me` endpoint, and the frontend service and plugin);
  the `KOBO_SYNC` and `KOREADER_SYNC` roles; the KOReader partial-MD5 hash and
  its library option, book column and task; `koboSpan`, `isKepub`,
  `Media.epubIsKepub`, `KepubConverter` and the `kepubify` path setting together
  with the binary's Docker and Conveyor downloads; the `tales.kobo.*` properties;
  and the matching keys across all 38 locale files.
  One correction worth recording: `koboSpan` looked like shared reader
  infrastructure because it is produced inside `EpubExtractor.computePositions`,
  but position count and progression are always the Readium 1024-byte
  approximation and the span value is read only by the Kobo controller. Removing
  it changes no reader behaviour; keeping it would have meant running a full
  external EPUB conversion on every analysis to populate a field nothing reads.
  Closed when the sync endpoints no longer exist, the schema no longer carries
  the sync tables and columns, and a repository-wide search finds only the
  documented historical mentions.

## Reader feature and design sweep from 2026-08-04

Owner request: analyse the reader for feature and design improvements, then
implement priorities 1 through 4. The analysis ran five of six planned
dimensions (fixed-page, text reading, design system, input/accessibility,
performance); the reading-journey dimension and the automated verification pass
did not run, so twenty of the highest-severity claims were verified by hand
against the code instead. Six items were not implemented and are recorded in
`docs/ADR/ADR-0018-reader-sweep-deferred-decisions.md`.

### Defects hit during ordinary reading

- [x] SV-1080 Stop a touch drag on a zoomed page from turning the page, and
  ignore multi-touch gestures. The mouse path guarded this through
  `readerStageCanPan`; touch had no pan handler because the stage scrolls
  natively, so `shelfViewTouchAction` now takes the stage state.
- [x] SV-1081 Make a failed position save visible in the pinned toolbar instead
  of only inside the settings panel, and save through a keepalive fetch on
  `pagehide`/hidden `visibilitychange` so an unload does not cancel it.
- [x] SV-1082 Let Escape close the innermost open panel before it reaches the
  chrome (`closeTopmostChromePanel`).
- [x] SV-1083 Move wheel zoom onto Ctrl/Cmd so a width-fitted page can be
  scrolled, and decide tap paging from the real horizontal overflow rather than
  a scale threshold. Correction to the analysis: `fixedPageScale` is stored per
  book (`scopeType: 'BOOK'`), not globally, so it was left persistent.
- [x] SV-1084 Subtract the bottom dock and thumbnail strip reservations from the
  fit calculation via `--sv-stage-bottom-chrome`.
- [x] SV-1085 Map HTTP 401 to `UNAUTHENTICATED` and offer sign-in instead of a
  retry that can never succeed.
- [x] SV-1086 Narrow a page image failure to that page. `pageImageFailed` became
  a computed over `failedPageIndexes`, so a spread keeps its other half and
  continuous scroll keeps its place.
- [x] SV-1087 Give a TXT inside a mixed archive the same page budget as a
  standalone TXT (the ADR-0009 revisit trigger).
- [x] SV-1088 Carry read-aloud on to the next paragraph and the next page, and
  add pause/resume.
- [x] SV-1089 Add a settings button to the bottom dock and drop the toolbar
  labels under 600px, so the settings entry cannot scroll out of reach.
- [x] SV-1090 Drop `role="application"` for prose so a screen reader keeps browse
  mode, and translate the five hardcoded English screen-reader strings.

### Getting to the page faster

- [x] SV-1091 Fetch the book and the manifest together and load the series and
  next-book lookups in the background: four serial round trips became two.
- [x] SV-1092 Convert the reading fonts to woff2: 15.6MB of TTF became 981KB.
  The TTF sources are still tracked; removing them is the owner's call.
- [x] SV-1093 Coalesce scroll and resize into one animation frame and skip
  repagination when the budget is unchanged.
- [x] SV-1094 Keep prefetches that stay inside the new window instead of
  cancelling and reissuing them, reach one page backwards, stop cancelling with
  `src = ''` (which refetches the document URL), and match the canvas path's
  `crossOrigin`.
- [x] SV-1095 Reserve a placeholder height for continuous-scroll pages.
- [x] SV-1096 Give the CPU filters their own 4M pixel budget so a large page
  shows untouched rather than freezing the page turn.
- [x] SV-1097 Debounce the TXT search so a 5MB file is not rescanned per
  keystroke.
- [x] SV-1099 Add the book's `contentFingerprint` to page and thumbnail URLs so a
  replaced file is not served from the one-day image cache.
- [x] SV-1100 Show a placeholder while a page image is still arriving.

### Feature gaps

- [x] SV-1101 Keyboard zoom (`+`/`-`/`0`).
- [x] SV-1102 Keyboard access to contents, bookmarks, settings and page jump,
  using the same letters the fallback readers already use.
- [x] SV-1103 Show a reading percentage, which survives a font-size change in a
  way the page number does not.
- [x] SV-1104 Refit the page after a quarter turn.
- [x] SV-1105 Apply the text brightness filter to the reading surface rather than
  the glyphs, and widen its floor to 0.5.
- [x] SV-1106 Show a wide double-spread page on its own instead of pairing it,
  detected from the loaded image.
- [x] SV-1107 Highlights drawer with the five colours, notes and delete, all of
  which the backend already supported and no screen reached.
- [x] SV-1108 Inline selection toolbar so highlight, dictionary and read-aloud
  act on the selection instead of losing it.
- [x] SV-1109 Optional joining of hard-wrapped TXT lines, done at render time
  one character for one character so stored offsets do not move.

### Design consistency

- [x] SV-1110 Panel transitions, `overscroll-behavior`/`touch-action` on the
  stage, one name for bookmark-add and for the image filter, outline icon
  family, `aria-current` and a focus ring on the thumbnail strip, reader tokens
  on the fallback readers' chrome, and reader tokens in place of Vuetify's
  primary/secondary/error/grey inside the reader.

### Not implemented, see ADR-0018

- SV-1098 Local CBZ lazy extraction — blocked on the ADR-0016 object-URL
  lifecycle; enabling zip.js web workers is blocked by the recorded dependency
  review.
- Two-device position conflict, EPUB inside the shell, real offline reading,
  automatic margin trimming, and touch zoom (which collides with the SV-1066 and
  SV-1072 centre tap) each need an owner decision first.

## Mobile usability on a Galaxy S25 Ultra, reported 2026-08-07

Owner report: sign-in, finding a book and the reader are all uncomfortable on a
phone. A six-area audit found the discomfort was not a pile of separate gaps but
three missing foundations: every full-screen height was measured in `vh`, the
only breakpoint in the app was `max-width: 600px`, and touch targets across the
reader sat between 20px and 36px.

### Foundations

- [x] SV-1120 Measure full-screen heights against the small viewport. Chrome for
  Android resolves `vh` against the address-bar-hidden viewport, so the reader
  shell, its four fit-to-screen `calc()`s, the control menu, both fallback
  readers and Vuetify's `.v-application--wrap` were all 40-90px taller than the
  screen. The reader now carries a `--sv-viewport-height` token; the rest use the
  two-declaration `vh`/`svh` fallback `global.css` already used.
- [x] SV-1121 Add height-based breakpoints. A phone held sideways is 915x400, too
  wide for `max-width: 600px`, so it fell back to desktop chrome at half the
  height. `@media (max-height: 500px)` compacts the reader chrome and the
  sign-in card. `.startup-shell` is excluded from the `align-items` change
  because it lays out as a column.
- [x] SV-1122 Bring reader touch targets to 48px: bottom dock buttons (36px,
  4px apart), control-menu rows (42px, touching), contents links and bookmark
  rows (44px), and the highlight swatches (20px, now a 28px dot with an
  invisible 48px pad and a gap wide enough that the pads cannot overlap). The
  toolbar's `gap: 0` on narrow screens goes back to 4px.
- [x] SV-1123 Withhold the double-page layout on an upright narrow screen, where
  each half is about 194px. Only the available list changes, so the saved
  preference is untouched and a wide screen still opens the book as a spread.
  `applyReaderViewportChange` now re-normalises, so rotating corrects it.

### Reader interaction

- [x] SV-1124 Let a zoomed page turn again. Refines SV-1080 and SV-1083 rather
  than reversing them: a drag that actually panned is still never a page turn,
  but a swipe or a side-zone tap pages once the stage has run out of travel in
  that direction. `ShelfViewTouchStageState` gains `atHorizontalStart` and
  `atHorizontalEnd`; the SV-1080 regression test still passes unchanged.
- [x] SV-1125 Put zoom in and zoom out in the bottom dock, reusing
  `stepFixedPageScale`. This is an interim answer to ADR-0018 Decision 6, not a
  choice between its options: it adds no gesture, so it does not touch the
  SV-1066/SV-1072 centre tap, and pinch zoom stays open as the recommendation.
  Double-tap was deliberately not attempted for the same reason. The dock's
  progress percentage steps aside for the two buttons on a fixed-page book,
  where the page counter says the same thing and the toolbar still shows it.
- [x] SV-1126 Make the settings and overflow panels bottom sheets on a narrow
  screen. At full width they covered the page, so line height or brightness had
  to be judged with the text hidden, and the only close button sat at the top of
  a 6.9" screen. Adds `overscroll-behavior: contain` to both panels and the three
  drawers, so reaching the end of a list no longer hands the scroll to the
  document where a further pull triggers pull-to-refresh and drops an unsaved
  reading position.
- [x] SV-1129 Guard the touch path against text selection. `onReaderPointerDown`
  returns early for anything that is not a mouse, so on a phone only the touch
  path runs and it never had the selection check the mouse path has: widening a
  selection by 48px turned the page out from under it. Adds `@touchcancel`, which
  Chrome fires when a long press becomes a selection, and pins the selection
  toolbar across the width on a narrow screen, where only its left edge had been
  clamped and the dictionary and read-aloud buttons fell off the right.

### Getting to a book

- [x] SV-1127 Book, oneshot and series detail: the cover was a fixed 212px inside
  a 129px column, which pushed the page into a sideways scroll (rule 7-3); the
  primary Read button was `small`, 28px; both Read buttons carried the same
  label with only a mouse-only `title` to tell them apart, so the wrong one
  silently stopped saving progress; and a Korean file name with no spaces ran
  out of its column.
- [x] SV-1128 Sign-in: the email field had no `type`/`inputmode`, so Android
  opened a keyboard without an "@" and auto-capitalised the address; the password
  field had no reveal control although the password-change dialog already has
  one; and a failed sign-in showed English developer text on a screen that forces
  Korean. Only the credentials call is now wrapped, so a failure after
  authentication is not reported as a wrong password.

### Deliberately not done in this pass

- Third-priority polish is recorded but unimplemented: `@media (hover: hover)`
  around the card hover styles, a bookmark-delete confirmation, desktop-only
  scrollbar rules, a maskable PWA icon, a `theme-color` meta and 44px pagination.
- SV-1130 edge-to-edge (`viewport-fit=cover`) is not a one-line change and needs
  an ADR. Verification of the audit finding corrected the analysis: without the
  meta tag Chrome insets the layout viewport inside the system bars, so nothing
  is currently drawn under the gesture bar. Adding it turns the whole app
  edge-to-edge and every top bar, drawer and dashboard inset needs review. The
  `env(safe-area-inset-*)` calls already in the reader therefore resolve to their
  fallbacks today rather than being broken in a visible way.
- The body-width slider's 520px floor still does nothing on a 412px screen while
  its label keeps changing. Lowering the floor needs a migration of stored
  preferences.
- `EpubReader.vue` keeps its two inline `height: 100vh` values on the D2Reader
  container; only its `.scrolltab-content` cap moved to `svh`. The third-party
  reader sizes its iframe from those and changing them needs EPUB testing.

## Full application redesign, requested 2026-08-16

Owner request: reduce the application to a folder tree and a reader. Keep the
side-menu-plus-main-area shape, keep the viewer's full feature set, delete
everything else, and restyle what remains with minimal icon and colour use.

Owner decisions taken in the same session:

1. "Folder" means the existing path-backed library. No new virtual folder model.
2. Removal reaches the backend API, not only the frontend screens.
3. Search moves to the top of the side menu; the app bar goes away.
4. This slice is planning only — nothing is implemented until the ticket list
   and `docs/ADR/ADR-0019-reduce-to-folder-and-reader-app.md` are approved.

Follow-up decisions, later the same day:

5. Keep reading stays, as its own side-menu entry — five entries, not four.
   The dashboard's recommendation shelves still go.
6. Library pinning and reordering stay.
7. OPDS is removed entirely, not just its collection and read-list feeds.
8. Losing existing collections and read lists is accepted. No export is built;
   a pre-migration database backup is the only safeguard.

One measurement corrected the earlier plan: removing OPDS does **not** make the
read-list or collection removals cheaper. Only 2 of the 58 read-list files and 2
of the 23 collection files live under `interfaces/api/opds`. The three removals
are independent.

ADR-0019 is **Proposed, not Accepted**. Phase D breaks public API compatibility
and deletes user data, so no SV-123x ticket starts before the owner accepts it.

### Phase A — Shell and screen reduction (frontend only, revertible)

- [x] SV-1200 Rebuilt the side menu around five entries: keep reading, folders,
  users, preferences, sign out. Search moved from the app bar to the top of the
  drawer; `.app-shell__search` lost its bar centring and gained drawer padding.
  Pinned and unpinned library groups and `ReorderLibraries` stayed (owner
  decision 6). Removed: the brand block with its task progress bar, the import
  group, the media-management group, the settings group and the account group,
  together with `taskCount`, `taskCountByType`, the four `expand*` flags they
  drove, and the orphaned `.app-shell__brand` rule. The routes behind the
  removed entries still exist and are unreachable from the menu until SV-1204.
  `libraries` in `computed` was already unused before this ticket and was left
  alone per the surgical-change rule. Files: `views/HomeView.vue`,
  `styles/global.css`.
- [x] SV-1201 Deleted the `v-app-bar` and made the main area start empty. The
  `/` route no longer redirects to `dashboard`: the parent route lost its name
  and redirect, and a new `path: ''` child named `home` renders
  `views/EmptyMainView.vue`. Guards that fall back to `{name: 'home'}` now land
  on the empty area rather than on the dashboard. Removing the bar took the
  drawer toggle with it, so a fixed menu button was added that hides itself
  while the drawer is open — the only icon this phase adds, with
  `navigation.open_menu` as its accessible name. Orphans removed with it:
  `LogoMark` from this view, `toggleDrawer`, the `.app-shell__topbar*` rules and
  their 600px media-query block.
  Left as-is and worth knowing: `noLibraryGuard` / `noLibraryNorPinGuard` still
  guard `dashboard` and the browse routes, so a server with no libraries no
  longer shows `welcome` on arrival — the user sees the empty area until they
  pick a menu entry. That follows the owner's "empty until selected" rule, but
  it does mean first-run guidance now depends on the folder entry.
- [x] SV-1202 Folder create, rename and delete from the side menu. No API was
  added: `dialogAddLibrary`, `LibraryEditDialog` and `LibraryActionsMenu`
  already covered all three, and the delete dialog already demands the library
  name for confirmation. The change is the exposure: the `+` icon button became
  a labelled "Add library" entry under the folder list, per `CLAUDE.md`'s rule
  that admin actions must be recognisable controls rather than bare icons.
  Pinning and reordering stay wired.
- [x] SV-1204a Deleted the five screens with no dependants: metrics,
  announcements, updates, history and self authentication activity. Each was
  referenced only by `router.ts`. `AuthenticationActivityTable` survives because
  `SettingsUsers.vue` uses it too; only the standalone self-activity view went.
  Orphans that fell with them: the `tales-announcements`, `tales-releases` and
  `tales-metrics` plugins/services/types, their `main.ts` registrations, the
  `json-feed` types, and the `announcements`, `actuatorInfo`, `releases` and
  `booksToCheck` store state with their getters and mutations. `$actuator`
  itself stays — `ServerManagement.vue` uses it for shutdown and the log file.
  `tests/unit/views/MetricsView.spec.ts` was deleted because its subject no
  longer exists; no assertion was weakened to make a suite pass.
  Side effect worth recording: `HomeView.created` made four admin requests on
  every sign-in (actuator info, a books-to-check search, announcements,
  releases) and all four fed screens or badges that are now gone. Signing in as
  an admin now issues none of them, which is most of what SV-1221 was for.
- [x] SV-1203 Merged preferences into one screen, **implemented before SV-1200**
  rather than after it. Doing it in backlog order would have meant either
  deleting the drawer's theme and locale selects with nowhere for them to go, or
  writing a throwaway link from a new "preferences" menu entry to whichever of
  the three old screens the user was allowed to see. Moving a control is one
  action; splitting it across two tickets only manufactures an intermediate
  state where the app is worse.
  New `views/PreferencesView.vue` at `/settings` with three tabs — display
  (theme, locale), account, and an admin-only server tab that composes the
  existing `UISettings`, `ServerSettings` and `ServerManagement` components. No
  new locale keys: the tab labels reuse `common.ui`, `account_settings.my_account`
  and `server.tab_title`, so none of the 38 locale files were touched.
  `settings-server`, `settings-ui` and `account-me` became redirects so existing
  bookmarks survive, following the `/libraries/:id/recommended` precedent.
  `views/SettingsServer.vue` was deleted — it was a two-component wrapper that
  this change orphaned. `checkRoute` moved from `includes('/settings/')` to
  `startsWith('/settings')` so the new path still matched while the settings
  group existed.
- [ ] SV-1204 **Split during implementation.** Written as one ticket, it turned
  out to span 40 files referencing collections and 51 referencing read lists —
  well past the 800-line split threshold in `CLAUDE.md`. Now:
  - [x] SV-1204a metrics, announcements, updates, history, self auth activity
  - [x] SV-1204b import. `ImportBooks`, `ImportReadList`, `FileImportRow`, the
        two transient-book dialogs, `FileNameChooserDialog`, and the
        `tales-transientbooks` plugin/service/types. `DropZone` and
        `FileBrowserDialog` stayed — five edit dialogs and `LibraryEditDialog`
        still use them.
  - [x] SV-1204c media management. The five views, `PageHashKnownCard`,
        `PageHashUnknownCard`, `PageHashMatchesTable`, the `tales-pagehashes`
        plugin/service/types, `enum-pagehashes`, and three now-orphaned URL
        builders in `functions/urls.ts` (`transientBookPageUrl` fell here too,
        orphaned by SV-1204b). `ThumbnailExplorerDialog` stayed — `DivinaReader`
        uses it. `components/PagesTable.vue` is referenced by nothing and was
        already dead before this work, so it was left alone per the
        surgical-change rule; it is a candidate for a separate cleanup.
  - [ ] SV-1204d collections. Split again on contact with the code: deleting the
        type first would break every reference at once, so this goes
        entry-points → screens → plumbing, each step compiling on its own.
    - [x] SV-1204d-1 entry points. The two routes; the `COLLECTIONS` case in
          `getLibraryRoute` (the enum value stays so a stored preference still
          parses, and now falls through to the default); the collections tab and
          its count/SSE plumbing in `LibraryNavigation`; "add to collection" in
          `SeriesActionsMenu`, `OneshotActionsMenu` and `MultiSelectBar`; and the
          `@add-to-collection` listeners and handlers in `BrowseLibraries`,
          `BrowseReadList`, `DashboardView` and `SearchView`. Collections are now
          unreachable from the UI while the code still compiles.
    - [x] SV-1204d-2 screens and components. Deleted `BrowseCollections`,
          `BrowseCollection`, `CollectionsExpansionPanels`, both dialogs and
          `CollectionActionsMenu`, and stripped collections out of
          `BrowseSeries`, `BrowseOneshot`, `ItemCard` and `ReusableDialogs`
          (panels, remove-from-collection actions, SSE subscriptions, context
          links, thumbnail-SSE handling and the union types).
          Two dead links surfaced while doing it and were fixed in the same
          step, because SV-1204d-1 had removed their routes: `SearchBox` pushed
          `{name: 'browse-collection'}` when a collection result was clicked,
          and `SearchView` still rendered a whole collections shelf whose cards
          route through `CollectionItem.to()` — the same dead route. Both
          sections are gone. Collections are now absent from the UI entirely,
          not merely unreachable.
    - [x] SV-1204d-3 plumbing. The `tales-collections` plugin/service/types and
          its `main.ts` registration; six store state fields with their six
          mutations and six actions; the three COLLECTION and two
          THUMBNAILCOLLECTION events and their `tales-sse.service` listeners and
          `tales-sse` DTOs; `CollectionItem`, `ItemTypes.COLLECTION` and the
          `createItem` branch; `persisted-state`'s collection filter;
          `tales-series.service.getCollections`; the two `urls.ts` thumbnail
          builders; `ThumbnailCard`'s collection branch; the dead
          `browse-collection(s)` entries in the `document.title` guard; and
          `ContextOrigin.COLLECTION`.
          `LIBRARY_ROUTE.COLLECTIONS` is deliberately kept: unlike the others it
          is a *persisted user preference*, and removing the enum value would
          break parsing for anyone whose stored library route is COLLECTIONS.
          It falls through to the browse default.
    - **Excluded on purpose:** `importComicInfoCollection` in
      `types/tales-libraries.ts` and `LibraryEditDialog`. It is a backend library
      DTO field, not a frontend concern; dropping it from the form would change
      what the client sends on library create/update. It belongs to Phase D with
      the backend, not to a frontend-only ticket.
  - [x] SV-1204e read lists. Complete.
    - [x] Entry points **and** their callers in one step, applying the SV-1204d-2
          lesson: both routes, the `READLISTS` case in `getLibraryRoute`, the
          `document.title` guard, the `LibraryNavigation` tab, "add to read
          list" in three action menus and `MultiSelectBar`, the handlers in
          `BrowseBooks`/`BrowseLibraries`/`BrowseSeries`/`DashboardView`, and —
          in the same pass, so no dead link ever existed — the read-list result
          and routing in `SearchBox`, the read-list shelf in `SearchView`, and
          `ReadListItem` in `types/items.ts`.
    - [x] `BrowseBook`: the read-list branch of sibling navigation collapsed to
          the series branch. Prev/next and the book-list menu still work inside
          a series; only the read-list context is gone.
    - [x] `BrowseOneshot`: its sibling navigation was read-list-only
          (`v-if="context.origin === ContextOrigin.READLIST"` on every control),
          because a oneshot's series holds a single book. That whole cluster —
          prev button, book-list menu, next button, context alerts, and the
          `siblings`/`siblingNext`/`siblingPrevious`/`contextName` state behind
          it — is therefore gone rather than simplified.
    - [x] `ItemCard`, `ReusableDialogs`, and deletion of `BrowseReadLists`,
          `BrowseReadList`, `ReadListsExpansionPanels`, both dialogs,
          `ReadListActionsMenu` and `ReadListMatchRow` (the last already
          orphaned by SV-1204b, which should have taken it).
    - [x] Plumbing: `tales-readlists` plugin/service/types and its `main.ts`
          registration; `tales-books.service.getReadLists`; six store state
          fields with six mutations and six actions; the three `READLIST_*` and
          two `THUMBNAILREADLIST_*` events with their SSE listeners and DTOs;
          `ThumbnailCard`'s read-list branch; three `urls.ts` builders;
          `persisted-state`'s read-list filter; and `ContextOrigin.READLIST`.
          The three readers' sibling navigation (`ShelfViewReaderShell`,
          `DivinaReader`, `EpubReader`) now takes the series path only;
          `DivinaReader` also loses its "set current page as read-list poster"
          menu entry.
    - Keep `LIBRARY_ROUTE.READLISTS` for the same reason `COLLECTIONS` was kept:
      it is a persisted user preference. `ContextOrigin.READLIST` can go with
      the plumbing, like `ContextOrigin.COLLECTION` did.
  Backend endpoints stay reachable throughout, so each sub-ticket is a
  `git revert` away from reversible.
- [ ] SV-1205 Reduce `DashboardView.vue` (774 lines) to the resume block only.
  **Assumption confirmed by the owner on 2026-08-17**: "이어보기는 유지" means the
  resume block; the recommendation shelves go.
  Scope established by reading the file:
  - Keep: the `dashboard__heading`, the `dashboard-resume` section and its seven
    `resumeBook*` computeds, `resumeThumbnailCacheBust`, and the
    `BOOK_*`/`READPROGRESS_*`/`THUMBNAILBOOK_*` subscriptions that refresh them.
  - Keep `loaderKeepReadingBooks` — this is the catch. `resumeBook` is
    `loaderKeepReadingBooks?.items[0]`, so the resume block is a view onto that
    loader, not independent state. Its `hasSection(RecommendedViewSection.KEEP_READING)`
    guard must become unconditional once the view config is gone.
  - Remove: the six other loaders (on-deck, recently added books/series,
    recently updated series, recently released, recently read); the
    `sections`/`SectionConfig`/`SectionType` machinery and `RecommendedViewSection`
    usage; the shelf `v-for` with its skeleton and `horizontal-scroller` blocks;
    the edit-view FAB and `EditRecommendedDialog`; and the two `multi-select-bar`
    instances with `selectedSeries`/`selectedBooks` and every handler they feed
    (mark read/unread, edit, bulk edit, delete) — all of which exist to act on
    shelf cards.
  - Decide while implementing: `empty-state` is currently gated on `allEmpty`,
    which is computed across all seven loaders. With one loader left it should
    mean "nothing in progress".
  - Check afterwards whether `ItemBrowser`, `ItemCardSkeleton` and
    `HorizontalScroller` still have consumers elsewhere before assuming they are
    orphaned; `SearchView` and the browse views also use them.

### Phase B — Visual redesign (revertible)

- [ ] SV-1210 Define the reduced palette and icon set. `Rule_UIUX` 1-3 already
  caps a screen at four colour groups; this ticket makes that explicit as tokens
  and removes decorative colour from the shell. Icons stay only where a label
  cannot replace them.
- [ ] SV-1211 Restyle the folder contents: series and book cards, list density,
  empty and loading states. `Rule_UIUX` 1-1 forbids a blank moment during
  loading, so the empty main area and a loading main area must be visually
  distinct.
- [ ] SV-1212 Align the reader chrome with the new visual language without
  removing any control. Every viewer setting — fit, layout, rotation, image
  filters, PDF handling, page number, bookmarks — must still be reachable; this
  is a restyle, not a feature review.

### Phase C — Speed (revertible)

- [ ] SV-1220 Measure a baseline before claiming any improvement: production
  bundle size per chunk, cold first paint, and time to first page of a book.
  Record the numbers in `docs/AI_PROGRESS.md`. Without this, Phase A's bundle
  reduction cannot be reported honestly.
- [ ] SV-1221 Reduce startup work. `HomeView.created` currently fires four admin
  requests (actuator info, books-to-check search, announcements, releases) on
  every load; three of those belong to features Phase A deletes.
- [ ] SV-1222 List and thumbnail loading policy for large folders, measured
  against SV-1220's baseline.

### Phase D — Backend removal (irreversible, needs ADR-0019 accepted)

- [ ] SV-1230 Dependency survey before any deletion. Map each removal candidate
  to its controller, service, repository, jOOQ tables, scanner hooks, tasks, SSE
  events and tests. Measured coupling today: read lists touch 58 Kotlin files
  (2 of them OPDS), collections 23 (2 OPDS), historical events 12, transient
  books 5, OPDS 11 files of its own plus 11 referencing it. Output is a
  per-feature removal order and a list of shared code that must not be deleted.
  No code changes in this ticket.
- [ ] SV-1231 Remove transient books and the import endpoints (5 files, the
  most self-contained candidate — a rehearsal for the larger removals).
- [ ] SV-1232 Remove metrics, announcements, releases and historical events.
  Historical events are an audit trail other services publish to, so this is a
  removal of publishers as well as of the reader.
- [ ] SV-1233 Remove page hashes and the media-management endpoints (analysis,
  missing posters, duplicate files, duplicate pages).
- [ ] SV-1234 Remove collections (23 files).
- [ ] SV-1235 Remove read lists (58 files). Last, and alone in its ticket:
  `BookController` sibling navigation, OPDS feeds and thumbnail handling all
  reference read lists, so book navigation needs a regression pass.
- [ ] SV-1236 Remove OPDS completely: the `interfaces/api/opds` v1 and v2 feeds,
  `OpdsGenerator`, `OpdsCommonController`, `OpdsLinkRel`, the OPDS entries in
  `Constants`, `OpdsAuthenticationEntryPoint` and its `SecurityConfiguration`
  chain, and the OPDS-specific `EtagFilterConfiguration`, `WebMvcConfiguration`
  and XML message-converter wiring where nothing else needs them. Independent of
  SV-1234/SV-1235; can run before or after either. Verify no `/opds` path stays
  reachable and no XML converter is left registered for a removed content type.
- [ ] SV-1237 Forward-only Flyway migrations dropping the now-unreachable
  schema, one per feature area. Existing migrations are never edited.
- [ ] SV-1238 Backup gate. The owner accepted the loss of existing collections
  and read lists, so no export is built and the pre-migration database backup is
  the only way back. This ticket takes and verifies that backup, and records in
  `AI_PROGRESS.md` where it is and that a restore was actually tested — an
  untested backup is not a safeguard. Blocks every SV-1237 migration deploy.

### Phase E — Reader verification (revertible)

- [ ] SV-1245 Decide the old readers' fate. `EpubReader.vue` cannot be deleted —
  the ShelfView EPUB bridge hands off to it. `DivinaReader.vue` is the
  documented fallback in `ARCHITECTURE.md` and the target of
  `shelfViewReaderGuard` when the flag is off; deleting it means making the
  ShelfView reader unconditional first.
- [ ] SV-1246 Run the viewer regression checklist across ZIP, CBZ, PDF, image
  directory, TXT, mixed ZIP and EPUB, covering fit, layout, rotation, filters,
  page number and bookmarks. This is the ticket that proves requirement 4 —
  "viewer stays feature-complete" — survived the redesign.

### Questions answered 2026-08-16

- Keep reading: **kept**, as its own side-menu entry (SV-1200, SV-1205). The app
  no longer opens onto it.
- Library pinning and reordering: **kept** (SV-1200, SV-1202).
- OPDS: **removed entirely** (SV-1236).
- Collection and read-list data loss: **accepted**, no export built. The backup
  gate in SV-1238 is what stands in its place.

### Still assumed rather than stated

- SV-1205 assumes "이어보기는 유지" means the resume block, not the dashboard's
  recommendation shelves. Confirm before implementing.
- Whether the ShelfView reader becomes unconditional, which is what deleting
  `DivinaReader.vue` would require, is still SV-1245's question.

## Type-check health, found 2026-08-16 during the M9 work

Not part of the redesign the owner asked for. Recorded because the measurements
came out of it and the condition affects every future build.

Measured facts:

- The webpack build takes **19 minutes** with the type check and **56 seconds**
  without, on the same tree. The check is ~98% of build time.
- At `fork-ts-checker`'s 2048 MB default the check runs out of memory partway
  through and aborts — and the build still prints `Build complete`. Several
  "green" builds today had run no type check at all.
- Given enough memory to finish, it reports **176 pre-existing type errors**
  across 42 files on HEAD before any of today's work (155 across 35 files
  after). The project has never had a passing type check.
- Most errors cascade from `TS2589: Type instantiation is excessively deep`
  against `Vue.extend({...})`. Once inference gives up, even `this.$router`
  resolves as a missing property. Same root cause as the OOM: the type graph is
  past what the compiler will carry.
- Plain `tsc --noEmit` does **not** check `.vue` files, and `vue-tsc` is a Vue 3
  tool that does not apply to this Vue 2.6 project. `fork-ts-checker` inside the
  build is the only `.vue` type check available here.

Done now (no dependency added, no default behaviour changed):

- [x] `vue.config.js` accepts `SHELFVIEW_TSCHECK_MEMORY` so the check can be
  given enough memory to complete when someone wants a real answer.

Open, needs an owner decision:

- [ ] SV-1250 Decide what to do about the 176 errors. Either fix them, or accept
  them formally and stop pretending the check is meaningful. Until one or the
  other, "the build passed" carries no type guarantee, and raising the memory
  limit by default would simply turn every build red.
- [ ] SV-1251 Consider splitting the type check out of `npm run build` so the
  normal build stays at ~56 s and the check is an explicit, separate command.
  Blocked on SV-1250: there is no point scheduling a check that always fails.

## Speed pass from 2026-08-20

Owner asked for ways to improve features or speed, then for all of them to be
done. Everything below was measured before it was changed; the numbers are from
this repository and, for compression, from the running server.

Baseline, first-load JavaScript and CSS, measured both locally and against
`[internal-host]:3333`:

| | raw | gzip |
|---|---:|---:|
| `chunk-vendors.js` | 2,017,858 | 431,590 |
| `app.js` | 1,433,841 | 394,337 |
| `chunk-vendors.css` | 612,209 | 83,379 |
| `app.css` | 8,105 | 2,306 |
| **total** | **4,072,013** | **911,614** |

After the five frontend and config tickets: **2,036,844 raw / 397,310 gzip**.
Because SV-1260 also turns compression on, what the browser actually downloads
goes from 4,072,013 bytes to 397,310 — a 90% reduction.

- [x] SV-1260 Enable HTTP response compression. `server.compression` was never
  configured, and Spring Boot defaults it to off. Confirmed against the running
  server: `chunk-vendors.js` came back as `Content-Length: 2017858` with no
  `Content-Encoding`, for a request that sent `Accept-Encoding: gzip, deflate,
  br`. Nothing compresses on the way out either — the app is exposed directly,
  not behind a compressing proxy. The mime types are Spring Boot's own defaults
  plus SVG, written out rather than inherited so it stays visible that page
  images and web fonts are excluded. **Not verified running**: there is no JDK on
  the development machine, so the backend was never compiled here. Verify after
  deploy with `curl -H 'Accept-Encoding: gzip' -I`.
- [x] SV-1261 Remove the dead charting stack. SV-1204a deleted the metrics view;
  `chart.js`, `vue-chartkick` and their two `@types` packages stayed behind, and
  the only remaining references were three lines of `main.ts`. `moment` was never
  imported anywhere in `src/` — it arrived as a transitive dependency of
  chart.js 2.9. Source-map attribution put the three at 462 KB of the 1,936 KB
  minified vendor chunk. Result: `chunk-vendors.js` −525,975 bytes (−26%), and
  none of the three appear anywhere in `dist` afterwards. `moment` stays in the
  lockfile because `r2-lcp-js` and `r2-shared-js` declare it, but nothing in the
  bundle pulls it in.
- [x] SV-1262 Load locales on demand. `i18n.ts` inlined all 38 locale files into
  `app.js` — 1,325 KB minified, of which one locale is ever read. The four the
  preferences picker offers (`ko`, `en`, `ja`, `zh-Hans`) stay eager, because the
  picker labels each entry in its own language with `$t('common.locale_name', x)`
  and needs those messages before the user has chosen. The other 34 became one
  chunk each. `app.js` −83%.
  Two call sites guarded on `i18n.availableLocales`, which is now only the loaded
  locales: `App.vue`'s watcher loads the chunk before switching, and
  `tales-settings.plugin` checks the new `KNOWN_LOCALES` instead.
  `PreferencesView` was deliberately left alone — its existing
  `availableLocales` filter now reads as "offered and eager", which is the
  correct guard.
  **Caught during implementation**: passing `require.context` a regex held in a
  const produces an empty context. Webpack only reads literal arguments. The
  first build emitted no locale chunks at all and `KNOWN_LOCALES` would have been
  empty at runtime, which would have stopped even Korean from applying. The
  regex is now written out at the call site with a comment saying why.
- [x] SV-1263 Subset the Material Design Icons stylesheet.
  `@mdi/font` ships 7,296 icon rules; the application names 130. That was 329 KB
  of the 612 KB vendor stylesheet and 51 KB of its 83 KB gzipped — and a
  stylesheet blocks the first paint. `tales-webui/webpack/mdi-subset-loader.js`
  is a `pre` loader that rebuilds the used-icon list from source on every
  compile. Result: 171 rules kept, 7,125 dropped, `chunk-vendors.css` −53% raw
  and −60% gzipped, with all 147 required icons verified present afterwards.
  Written as a loader rather than a committed generated stylesheet because a
  generated file goes stale the moment someone adds an icon, and the icon then
  renders as an empty box.
  **Two traps found while doing it**: Vuetify's own 33 icons are named in
  `vuetify/lib/services/icons/presets/mdi.js`, not in `src/`, so scanning only
  the application would have deleted the checkbox tick and the pagination
  chevrons. And `ReadMore.vue` assembles `mdi-chevron-{{ open ? 'up' : 'down' }}`
  at runtime, which a whole-name scan sees only as the stem `mdi-chevron-`;
  `mdi-chevron-up` is in neither `src/` nor the Vuetify preset, so it would have
  gone. The loader now treats a stem that runs into an interpolation as a prefix
  and keeps everything under it.
  **Not done**: the webfont itself. `materialdesignicons-webfont.woff2` is still
  396 KB for 171 glyphs, and the `@font-face` also names `.eot`, `.woff` and
  `.ttf`, so 3.5 MB of font files ship in the image for the one file browsers
  fetch. Subsetting a woff2 needs a font tool, which is a new dependency.
- [x] SV-1264 Run the canvas image filters in a worker. The 2D filters are
  per-pixel passes on the main thread, and `canvas-image-processing.ts` already
  said so: above `SHELFVIEW_CANVAS_CPU_MAX_PIXELS` (4 MP) it gave up and showed
  the page unfiltered rather than stall the page turn. The pixel pass now runs in
  a worker, pixels moving both ways as a transferred `ArrayBuffer`. This is a
  feature change as much as a speed one: pages between 4 MP and the reader's
  12 MP budget are filtered now where before they were silently left alone.
  Without workers the runner falls back to the main thread and keeps the old
  4 MP refusal exactly.
  `import.meta.url` — how webpack 5 finds a worker entry — is a syntax error once
  Jest rewrites a module to CommonJS, so `new Worker(...)` lives in its own file
  reached by a dynamic import that only runs when `Worker` exists. Under jsdom
  the file is never loaded, so it is never parsed.
- [x] SV-1265 Cache open PDF documents. `PdfExtractor.getPageContentAsImage`
  re-parsed the whole file on every page request, and `FixedPageAdapter`
  prefetches -1 to +4, so one page turn issued six concurrent full parses of the
  same PDF. [ADR-0020](ADR/ADR-0020-pdf-document-cache.md) has the design and,
  more importantly, why it uses `tryLock` with a load-per-request fallback rather
  than blocking: `PDDocument` cannot render concurrently, and whether "one parse
  plus serialised renders" beats "six parallel parses" depends on whether parsing
  or rendering dominates for a given file — which has not been measured here. The
  fallback removes the need to know: sequential reading hits the cache, a burst
  that finds the lock held behaves exactly as today, so no access pattern gets
  slower.
  **Verified 2026-08-20** with a temporary JDK 21: Kotlin compilation and
  ktlint passed, and the focused PDF extractor suite exercises rendering,
  cache shutdown, and non-`Exception` failure ownership.
- [x] SV-1266 Block non-EPUB media from the legacy D2Reader route. A caller
  could open `/book/{bookId}/read-epub` directly with a PDF book and reach the
  `pdfjs-dist 2.14.305` bundled by `@d-i-t-a/reader`, which is affected by
  [CVE-2024-4367](https://github.com/advisories/GHSA-wgrm-67xf-hhpq).
  `EpubReader.setup` now checks the loaded book before requesting its series,
  progression, manifest, or constructing D2Reader. Non-EPUB media is replaced
  with the normal fixed-page route (`read-book-v2` when ShelfView is enabled,
  otherwise `read-book`), preserving route parameters. EPUB behavior is
  unchanged. The teardown also tolerates the intentionally uninitialized
  reader on this early-return path.
- [x] SV-1267 Restore direction-specific side taps on horizontally overflowing
  fixed pages. The prior boolean enabled both side zones when either horizontal
  edge was reached, so a right tap at the left edge advanced even though the
  page still had content to pan towards. `shelfViewTapAction` now receives
  independent physical left/right edge availability. LTR/RTL only decides the
  resulting previous/next action after the tapped physical edge is eligible.
  Pure input tests cover both directions and both edges; the reader integration
  test now verifies that the right tap is ignored at the left edge and advances
  only after `scrollLeft` reaches the right edge.
- [x] SV-1268 Remove confirmed frontend orphan code. Repository-wide tracked
  reference searches and the explicit router/component registration paths found
  no consumers for `PagesTable.vue`, `BookPickerDialog.vue`,
  `SeriesPickerDialog.vue`, or `series-slim.ts`; their last consumers were
  removed by SV-1200..SV-1204. The four files are deleted. The reader test
  factory also no longer accepts or registers the already removed
  `$talesReadLists` service. Historical progress/backlog mentions remain as
  documentation, and the unused locale namespaces are recorded separately from
  this code-only cleanup rather than expanding the ticket across every locale.
- [x] SV-1269 Preserve OAuth login icons in the MDI subset. `LoginView` built
  `mdi-{{ provider.registrationId }}` at runtime, which the source scanner could
  not turn into concrete glyph names; Google, Facebook, and GitHub were removed
  from the generated CSS. Provider ids now go through a small explicit mapping,
  with `mdi-login-variant` for arbitrary OIDC registrations. All four concrete
  names are statically visible to the subset loader. A loader-level regression
  test proves those rules stay while an unused rule is removed; applying the
  loader to the full upstream CSS keeps 175 of 7,296 glyph rules and retains all
  four OAuth rules.
- [x] SV-1270 Harden canvas filter worker lifecycle. Concurrent first calls now
  share one creation promise. A single dispatcher transfers only the active
  image buffer while later jobs remain cancellable in a queue. Each canvas page
  aborts its prior job when its source/mode changes or it unmounts; aborting
  active synchronous worker work terminates that worker, then resumes valid
  queued work on a fresh one. `error`, `messageerror`, protocol mismatch, and
  `postMessage` failure reject and detach every pending listener/promise instead
  of hanging. Tests cover shared creation, both worker error channels, post
  failure, real active cancellation/restart, worker and synchronous paths.
- [x] SV-1271 Make PDF cache document ownership and shutdown deterministic. A
  locally loaded `PDDocument` now stays under a `finally` guard until Caffeine
  explicitly takes ownership, covering `Error` subclasses and cache insertion
  failures as well as `Exception`. The cache removal listener uses a direct
  executor, so eviction and `@PreDestroy` return only after the handle closes.
  Tests inspect the real cached PDFBox document immediately after shutdown and
  mock an `AssertionError` render path; both closure guarantees pass. ADR-0020
  now also states that mtime+size detects ordinary changes but is not content
  identity when both metadata values are deliberately preserved.

## Security and quality follow-ups from the 2026-08-20 audit

- [x] SV-1272 Bound archive enumeration and extraction across every served
  path. The legacy `ZipExtractor`, `RarExtractor`, and `Rar5Extractor` still
  materialize whole entry lists or entry bodies without a byte budget, and the
  mixed-ZIP path materializes entries before enforcing its count limit. Apply
  entry-count, per-entry uncompressed-byte, cumulative request, nested-content,
  and decoded-image limits before allocation. Add oversized/unknown-size and
  archive-bomb regression tests for both scanning and authenticated page
  delivery. Consider a separate global extraction concurrency budget after the
  per-request boundaries are reliable.
  Completed 2026-08-20: one `shelfview.archive` policy now bounds entry count,
  central-directory and parser-construction metadata, per-entry and cumulative
  uncompressed bytes, compression ratio, nested archives, decoded dimensions,
  PDF pages and rendered output. ZIP/EPUB use an O(1) central-directory
  preflight on the same channel handed to Commons Compress; RAR4 limits the
  exact channel reads performed by junrar; mixed nested ZIPs and PDFs spool to
  owned temp files with deterministic cleanup. Limit failures are stable HTTP
  413 codes without paths or parser messages. Unit tests cover declared,
  unknown and forged metadata limits, and authenticated legacy/mixed API tests
  exercise the real extractors. A global cross-request extraction concurrency
  ceiling remains a separate operational follow-up.
- [x] SV-1273 Confine standalone TXT reads to the authorized media root and
  make the byte cap allocation-safe. Reject symbolic-link targets and files
  whose resolved real path escapes the owning library root, open without
  following links, and stream at most `maxBytes + 1` rather than calling
  `Files.readAllBytes` after a separate size check. Cover link replacement,
  file growth between metadata/read operations, missing files, and exact-limit
  reads.
  Completed 2026-08-20: standalone TXT delivery now resolves the owning library
  from the stored book, verifies the authorized and raw-book library ids still
  agree, confines the real file to the real library root, rejects final links,
  and opens with `NOFOLLOW_LINKS`. The same channel is revalidated and read
  through a size-agnostic bounded view, so a file that grows after its size
  query is stopped after `maxBytes + 1` bytes. Tests cover the exact boundary,
  forged/growing size metadata, root escape, final and intermediate links,
  post-registration link replacement, missing files, and the authenticated API.
- [x] SV-1274 Sanitize production error responses. Change the production
  `server.error.include-message` policy from `always`, separate stable public
  validation codes from exception messages, and add API tests proving server
  filesystem paths, book `toString()` values, SQL details, and parser messages
  cannot appear in JSON error bodies or ordinary logs.
  Completed 2026-08-20: production error attributes now return only HTTP status
  and a stable code even when detail query flags or external error settings ask
  for more. Controller advice preserves framework status and protocol headers
  while discarding exception reasons and validation messages. Application logs
  use opaque ids, counts, and exception types instead of media paths, parser/SQL
  messages, throwable stacks, passwords, or session identifiers; model string
  forms used by logging are similarly restricted. Focused error, security,
  logging, analyzer, archive, PDF, user lifecycle, and style checks pass.
  Malformed JSON is explicitly retained as a sanitized `400 / HTTP_400`
  response instead of falling through the generic handler as a server error.
- [x] SV-1275 Prevent stale lazy-locale requests from overriding a newer user
  choice. Give locale loads an order token (or compare the store's current
  locale before applying the result), and test a slow first load resolving
  after a later eager and lazy selection.
  Completed 2026-08-20: the root locale watcher now gives each load a monotonic
  request number and rechecks the store before applying locale/RTL state. Tests
  deterministically resolve an older lazy request after newer eager and lazy
  choices, plus after a newer failed load; no stale result changes the UI.
- [x] SV-1276 Remove or patch the legacy reader's vulnerable production
  dependency chain. SV-1266 blocks non-EPUB media from the reachable PDF.js
  route, but `@d-i-t-a/reader` still installs `pdfjs-dist 2.14.305`. Inventory
  the 22 current production-tree audit findings by actual browser/server reach,
  upgrade or remove verified vulnerable code without a broad framework
  migration, and keep regression coverage for the EPUB fallback.
  Completed 2026-08-20: replaced the stale Git fork with official reader 2.5.3,
  whose shipped bundle contains PDF.js 5.5.207 instead of 2.14.305, and moved
  builds to Node 22.13+/npm 11. Compatible `qs`, `form-data`, `nanoid`,
  `brace-expansion`, and external sanitizer nodes were refreshed. Clean install,
  EPUB initialization/fallback tests, type/lint checks, and a production build
  pass; the deployed EPUB chunk contains no 2.14.305 code. Audit findings fell
  from 22 to 16. Ten remaining reader findings are Node-only installation-tree
  leaves absent from the static browser/JAR artifact; five are the Vue 2 runtime
  advisory and its dependents with no runtime-template compiler sink; one is
  Vuetify 2, whose vulnerable user-defined date formatter and untrusted preset
  paths are not used. The official reader still prebundles older sanitizer and
  nanoid code, but their affected Search/TTS/custom-size paths are disabled or
  unused; replacing that dormant code requires an upstream slim build rather
  than a misleading root override.
- [x] SV-1277 Bind MIXED Locators to the current Manifest item. Validation
  currently checks only that `itemId` and nested `contentFingerprint` are
  non-empty, not that the item exists or that its derived fingerprint matches.
  Validate the pair against the current book Manifest and bound identifier
  lengths before storing positions/bookmarks/highlights, with stale and forged
  locator tests.
  Completed 2026-08-20: Manifest responses and state writes now share one
  bounded mixed-item resolver. Positions, bookmarks, and highlights accept only
  the current item id/index, server-derived nested fingerprint, matching item
  kind, and in-range nested page; item ids and fingerprints are length-bounded
  before archive work. A weighted, write-expiring cache avoids repeating PDF or
  nested-archive inspection on the two-second position autosave path. Real-ZIP
  tests cover valid saves plus missing ids, forged indexes, stale fingerprints,
  oversized ids, and mismatched highlight selectors.

### Measured but not acted on

- The Korean webfonts are the largest remaining download: Pretendard in three
  weights is 2.3 MB and Gowun in two is 0.98 MB. `font-display: swap` is already
  set, so they do not block the first paint, but they are still the bulk of what
  a phone fetches. Splitting them into unicode-range subsets is the standard fix
  and needs a font tool.
- `ShelfViewReaderShell.vue` is 7,357 lines. Not a speed problem; recorded
  because everything in the reader has to be changed inside it.

## Archive page turns blank for about a second, reported 2026-08-24

Single page and double page both showed an empty stage for roughly a second on
every turn of a ZIP/CBZ book, even though `FixedPageAdapter` already prefetches
four pages ahead. Three separate causes, all in the browser, all of which have to
be fixed together for the prefetch to reach the screen.

- [x] SV-1278 Stop the page turn from cancelling the page it turns to.
  `FixedPageAdapter.prefetchNextPage` built its window from offsets -1 to +4 and
  explicitly skipped offset 0, so arriving at a page dropped that page's own
  prefetch handle - and `defaultShelfViewPagePreloader.cancel` removes the `src`
  attribute, which aborts a download still in flight. Reading faster than the
  server serves therefore threw away the download of the page being turned to,
  microseconds before the `<img>` for it rendered and started over from nothing.
  The window now contains the current page, requested first, then the pages ahead
  in reading order, then the page behind.
- [x] SV-1279 Prefetch pages in the fetch mode they are displayed in. The
  preloader and the canvas filter path both set `crossOrigin = 'use-credentials'`
  while the plain `<img>` that shows almost every page (every filter preset
  except the four canvas ones) sets no `crossorigin` at all. A browser keys a
  cached image by its fetch mode, so the prefetched page was never the image the
  `<img>` displayed and the page was fetched a second time on the turn. A
  same-origin image - which is every deployed one - cannot taint a canvas, so
  `shelfViewPageImageCrossOrigin` now asks for the CORS mode only when the page
  really is cross-origin, which is the `VUE_APP_TALES_API_URL` development setup.
- [x] SV-1280 Turn a page by updating the page element, not replacing it. The
  page `:key` carried the page index, so every turn destroyed the `<img>` and
  built a new one, which starts empty. Browsers keep the current image painted
  until the next one has decoded, so keying by the slot on the stage removes the
  blank gap even when the next page still has to be fetched. The reload nonce
  stays in the key: retrying a broken page reuses the same URL and needs a
  genuinely new element to request it again.

### Not done, and why

- Nothing on the server changed. Every page request still re-opens the archive,
  re-scans its central directory, inflates the entry, and runs Tika detection
  plus an ImageIO dimension read on the bytes (`ZipExtractor.getEntryStream` ->
  `withPreflightedZip`), with no equivalent of the PDF document cache from
  SV-1265. That per-request cost is what the prefetch hides, and the three fixes
  above are what let it hide it. Whether it still needs its own cache is a
  measurement question, not a code-reading one, and it has not been measured on
  the deployed server.
## Fullscreen keeps its own toolbar on screen, reported 2026-08-24

- [x] SV-1281 Hide the reader chrome while fullscreen, and reveal it on a tap.
  Owner report: "전체화면 보기시 상단에 메뉴 또는 헤더가 보여. 터치나 클릭 하면
  나오게 해줘." Entering fullscreen left `chromeVisible` alone, so the pinned
  toolbar stayed over the page. `onFullscreenChange` now hides the chrome on the
  way in and restores it on the way out, and closes the settings panel with it so
  a later tap does not bring the whole panel back. `setup()` also starts a book
  with the chrome down while fullscreen, because it runs again for every book
  opened inside the reader and would otherwise pop the toolbar back on each book
  change.
  **This narrows SV-1072 rather than undoing it.** That ticket removed the
  timed auto-hide because the owner reported the toolbar, settings and back
  button vanishing with no way back. Outside fullscreen nothing changes: the
  toolbar is up from the moment a book opens and only goes away when the reader
  puts it away with `Escape` or a centre tap. Fullscreen is the one mode the
  reader explicitly asks for, and the same centre tap is what brings the chrome
  back there, so nothing becomes unreachable. The reveal gesture already existed
  and is unchanged (`shelfViewTapAction`, the 35-65% centre zone).
## Books leave keep reading on their own, reported 2026-08-24

- [x] SV-1282 Finish a book only when the reader says so.
  Owner: "이어읽기가 종결 누르기 전까진 어떤 도서도 안사라지게 해줘." Keep reading
  lists `IN_PROGRESS` books, and `BookLifecycle.markReadProgress` completed a
  book whenever the saved page equalled the page count. The ShelfView reader
  mirrors its position on a two-second autosave, so turning to the last page
  finished the book and dropped it from the list on the spot. The same rule
  existed twice more in the `R2Progression` overload, for page-based and EPUB
  progressions.
  All three now store `completed = false`; `markReadProgressCompleted` is the
  only thing that finishes a book. The reader's end-of-book prompt gains a
  labelled 종결 button that sends it, and "read next volume" and "exit" no longer
  complete the book as a side effect. After a finish the reader stops writing
  positions for that book, because a position save mirrors as unfinished and
  `closeBook`, `pagehide` and `visibilitychange` all run one.
  Owner decisions taken before implementing: turn the automatic completion off
  everywhere rather than only in the ShelfView reader, and put the button in the
  reader's end-of-book prompt rather than on the keep-reading cards. A book
  abandoned before the end is still closed out from the card menu's "mark as
  read", which calls the same endpoint.
  [ADR-0021](ADR/ADR-0021-explicit-book-completion.md) has the reasoning and the
  two rejected alternatives.

### Known consequences, accepted

- Read status is a statement rather than a measurement now. "Recently read", on
  deck and a series' read/unread counts follow explicit finishes, so they look
  emptier until books are finished.
- `PATCH /api/v1/books/{id}/read-progress` with a page no longer completes a book
  at the last page. The API shape is unchanged; its behaviour is not. This will
  conflict on an upstream merge of `BookLifecycle`.
- Books completed before this change stay completed and stay out of keep reading.
  Reopening one and turning a page brings it back.

### Verified

- Verified 2026-08-24 after a JDK was installed on this machine: `:tales:compileKotlin`
  succeeded, `:tales:ktlintCheck` passed, and the full `:tales:test` ran 1,101
  tests with **0 failures** and the 7 existing conditional skips. That covers the
  inverted `ShelfViewPositionControllerTest` assertion and everything that reads
  read status — series read/unread counts, book search by `ReadStatus`, import and
  re-analysis. This entry originally recorded that nothing backend had been
  compiled; it has been.
## Ordering the folder list in the side menu, requested 2026-08-24

- [x] SV-1283 Let the side menu's folder list be ordered by name or by creation
  date. Owner: "사이드 메뉴에 폴더 만들면 이름순 또는 생성일순으로 정렬될 수
  있도록 필터 옵션 넣어줘." The list only had the hand-made order from the
  reorder panel: `getLibraries` merged the per-user `webui.libraries` settings and
  sorted on their `order`.
  A new per-user setting `webui.libraries_sort` holds `MANUAL`, `NAME` or
  `CREATED`, chosen from the folder list's existing actions menu — the one that
  already carries "Reorder" — under a labelled **Order** heading with a tick on
  the one in use. `MANUAL` is the default and is byte-for-byte the old
  comparator, so nothing moves for anyone who does not pick an order.
  `NAME` and `CREATED` are derived from the folders and never write `order`, so
  the hand-made order survives underneath and comes back on switching to
  `MANUAL`. Opening the reorder panel switches back to `MANUAL` by itself,
  because dragging is invisible under a derived order; its existing
  `immediate: true` watcher then stamps the order from what is already on screen,
  so the switch moves nothing.
  Creation date needed a field: `LibraryDto` gained `createdDate`, which
  `Library` already had from `Auditable`. Additive only — no existing field
  changed, and the API shape is otherwise untouched. `CREATED` is oldest first,
  which is the order the folders were added in, and ties break by name. A server
  that does not send the date falls back to name order rather than shuffling.
  Name order uses `localeCompare` with `numeric: true`, so "Folder 2" precedes
  "Folder 10" and Korean names sort as Korean rather than by code point.

### Deliberately not done

- The label says "Order" rather than "Folder order" because the shipped Korean
  strings still call these 서재, while `CLAUDE.md` and ADR-0019 call them
  folders. Settling that vocabulary is its own ticket; a neutral label reads
  correctly either way.
- No sort control was added to the browse screens. The request was about the
  side menu, and `getLibraries` is shared, so those screens follow the same order
  without a second control.

## The sticky header covers the page numbers, reported 2026-08-24

- [x] SV-1284 Keep the top pagination row clear of the browse toolbar. Owner:
  "상단에 헤더가 숫자버튼을 가려." The browse screens print the page numbers both
  above and below the grid, and the row above sits directly beneath
  `ToolbarSticky`. That bar is `position: sticky`, so a few pixels of scroll were
  enough for the numbers to slide underneath it: on a folder whose page is barely
  taller than the window, the top row was permanently half-hidden and unclickable.
  The top row (`BrowseLibraries`, `BrowseSeries`, `BrowseBooks`) now carries
  `browse-pagination--sticky` from `styles/global.css`, which sticks it to the
  bottom edge of the toolbar — the toolbar's own offset plus its height, 128px on
  `mdAndUp` and 112px below, matching where `ToolbarSticky` switches — and paints
  it in the toolbar's `contrast-1`, so header and numbers read as one bar. Its
  `z-index` stays below the toolbar's, and the bottom pagination is untouched.

### Deliberately not done

- `ToolbarSticky`'s 64px/56px top offset was left alone. It looks like a leftover
  from the app bar SV-1201 removed, but the fixed menu button that reopens the
  side drawer sits in exactly that band; dropping the offset to zero would park
  that button on top of the toolbar's own actions menu on any screen where the
  drawer is closed. Reclaiming that strip means moving the button first, which is
  its own ticket.

## The browse header leaves an empty strip above itself, 2026-08-25

- [x] SV-1285 Stick the browse toolbar to the top of the viewport. Recorded in
  `Rule_ToDo_Done.txt` by the session that wrote it; entered here so the backlog
  carries it too.
  `ToolbarSticky` set an inline `top` of 56px (`xs`/`sm`) or 64px through a
  `barStyle` computed. That offset was the height of the `v-app-bar` the bar used
  to sit under, and SV-1201 removed that app bar, so all it left was an empty
  strip that page content scrolled through above the toolbar.
  `barStyle` is gone and the scoped `.sticky-bar` rule carries `top: 0`.
  `.browse-pagination--sticky` follows it down: 128px becomes 64px and the
  sub-960px override 112px becomes 56px — SV-1284's arithmetic with the toolbar's
  own offset now zero.
  At `top: 0` the toolbar's first control lands under the fixed menu button that
  `HomeView` floats in the top-left corner while the drawer is closed, so
  `HomeView` now marks its root `app-shell--menu-visible` in exactly that state
  and `global.css` pads `.sticky-bar .v-toolbar__content` by 56px under it.

### Deliberately not done

- Nothing was done about the menu button itself. Reclaiming the top-left strip by
  moving it is the ticket SV-1284 already deferred; this change works around the
  button rather than relocating it.

## Keep Reading fills the first screen with one book, reported 2026-08-25

- [x] SV-1286 Turn the Keep Reading banner into a compact row of cards, one per
  book still in progress, each with a control that takes it out of the row.
  Owner: "이어보기가 너무 큰 공간을 차지해. 또한 여러 책을 읽고 있는데 딱 1개만
  이어보기가 나와. 추가적으로 이어보기 카드에 삭제 버튼이 있어서 내가 정리할 수
  있는 기능이 있었으면 좋겠어."
  The banner added in SV-1060 read `loaderKeepReadingBooks.items[0]` and drew it
  as a bordered block with a 96px cover and a full "Resume reading" button, so
  the first screenful was one book and every other book in progress was
  invisible — the loader had already fetched them.
  `DashboardView` now draws the same loader as a `horizontal-scroller` row of
  `resume-card` articles inside the shared `.dashboard-section` surface, so the
  row reads as one more shelf. The cards are sized below `fixedCardWidth` (96/104/112/120px by
  breakpoint) because the row is a reminder of what is open, not a shelf to
  browse. The cover opens the reader (what the banner's button did), the title
  opens the book page (what the banner's title did), progress is a 4px bar
  across the bottom of the cover plus the existing `dashboard.resume_progress`
  line, and `scroll-changed` pages the loader like every other shelf.
  The cross on each cover deletes that book's read progress through the existing
  `deleteReadProgress` API, behind `ConfirmationDialog` — `CLAUDE.md` names
  "기록 삭제" as an action that must be confirmed. The dialog body is bound to
  `:body`, not `:body-html`, because the book title is metadata. Removal reloads
  the Keep Reading loader directly rather than waiting for the SSE reload, which
  shares a 5s throttle with every other section.
  The poster cache-bust kept for `THUMBNAILBOOK_ADDED` became a `Record<string,
  string>` keyed by book id, since the row holds several covers.

### Deliberately not done

- No "hide from the list but keep my page" state. The owner chose read-progress
  deletion; a hide list would need a new per-user setting and a new server
  concept, and is its own ticket if it is ever wanted.
- `ItemCard` was left alone. A cross on every card everywhere is a different
  decision from a cross on the Keep Reading row, and the row's cards carry
  progress and a reader link that the shelf cards do not.
- The remove button is positioned `right: 4px` rather than through the RTL
  helpers the shelves use. The banner it replaces was not RTL-aware either;
  making the whole dashboard RTL-correct is its own ticket.

## Turning a page waits on the server, reported 2026-08-29

- [x] SV-1287 Serve PDF pages from a rendered-page cache instead of re-rendering
  per request, wait for the shared document instead of re-parsing it, and make
  the render resolution a property. Owner: "도서나 만화를 볼 때 다음페이지를
  불러오는게 너무 느린것 같아 … 집 또는 외부 모두 비슷하게 느려."
  Every page request rendered the PDF page again at min-edge 3200px (upstream's
  value) and JPEG-encoded it — seconds of CPU per page on the server. Worse, the
  reader prefetches six pages at once and `PDDocument` cannot render
  concurrently, so `renderFromCache`'s `tryLock` sent every concurrent request
  down the miss path: each one re-parsed the whole file with `Loader.loadPDF`
  and then threw its document away when `putIfAbsent` lost. The page thumbnail
  endpoint renders the same full page before resizing to 300px, so opening the
  thumbnail strip multiplied all of it.
  `PdfExtractor` now keeps a `pageImageCache` (Caffeine, 64MB by weight, 30min
  idle) keyed by file identity and page number; Caffeine computes one entry at
  a time, so the prefetch burst and the thumbnail endpoint share single renders.
  `renderFromCache` waits on the document lock — with renders deduplicated, a
  queue is at most one render per distinct page, and the old non-waiting
  re-parse cost far more than the wait. `evictCachedDocument` drops that
  document's rendered pages along with the document. The resolution moved to
  `TalesProperties.pdfResolution` (`tales.pdf-resolution`), default 2400 —
  roughly half the render time and transfer size of 3200; set 3200 to restore
  the upstream look. Stored page dimensions from earlier analyses still carry
  the 3200-scale numbers until a book is re-analyzed; only metadata display
  reads them.
- [x] SV-1288 Extract a nested image archive once and serve its pages from the
  cached extraction. Owner: "가끔 ZIP파일 안에 다시 압축파일이 있는것도 있어."
  Both nested-archive paths — `ZipExtractor.getNestedEntryBytes` for a ZIP the
  scanner expanded into pages, and `ShelfViewZipMixedContentProvider`'s
  `withNestedImageArchive` for a mixed book — copied the entire inner archive to
  a temp file, read one page and deleted the file, for every page and every
  prefetch. The mixed PDF path already cached its extracted original
  (`pdfCache`); the image-archive paths did not.
  `ShelfViewNestedArchiveCache` now holds extracted inner archives (Caffeine, 8
  entries, 30min idle, temp files under a process-scoped session directory via
  the generalized `ShelfViewPdfCacheFiles`). The mixed provider keys entries by
  `itemContentFingerprint`, the Divina path by outer file identity plus entry
  name, with a fall-through to the old one-shot copy when file attributes are
  unreadable. Analysis keeps the uncached path: it runs once per scan.

### Deliberately not done

- No cache for regular (non-nested) CBZ page serving. Opening the archive and
  inflating one entry is tens of milliseconds; the observed slowness lives in
  PDF rendering and nested extraction.
- No resize/downscale option on the page endpoint for remote readers. Transfer
  size of original scans is a real cost on mobile, but it is a new API surface
  and its own ticket if wanted.
- `readPage` in the mixed provider still enumerates every outer entry to find
  the item; that walk is in-memory central-directory work, cheap next to the
  extraction it used to sit beside.

## Keep Reading shows one sideways row, reported 2026-08-30

- [x] SV-1289 Lay Keep Reading out as a wrapping grid on the page instead of a
  boxed horizontal row. Owner: "지금 이어보기가 하나의 칸반 안에 여러 책들이
  보이고 있어. 칸반을 없애고 이어보기 페이지에 책들이 오와 열을 맞춰서 보일 수
  있도록 조정해줘."
  The SV-1286 row drew the `resume-card` articles inside a `horizontal-scroller`
  wrapped in the `.dashboard-section` surface, so everything past the first
  screenful hid behind a sideways scroll inside one bordered box.
  `DashboardView` now drops the `.dashboard-section` box and the scroller for
  this section and renders the same cards in a `.resume-grid` flex-wrap
  container under the same `dashboard-section__title`; the cards keep their
  fixed per-breakpoint width (96/104/112/120px), which is what lines them up in
  columns as well as rows. The scroller's `scroll-changed` paging went with it,
  so `loadAll` now drains the Keep Reading loader's remaining pages right after
  the initial load — bounded by the number of books actually in progress, and
  `PageLoader.reload()` keeps every drained page across SSE reloads.

### Deliberately not done

- The other recommended shelves keep their boxed `horizontal-scroller` rows; the
  owner asked about the Keep Reading page only.
- Card size, the remove control, and the confirmation flow from SV-1286 are
  unchanged; only the layout moved.

## Libraries need a password, reported 2026-08-30

- [x] SV-1290 PIN-locked libraries, enforced server-side per session
  (ADR-0022). Owner: "서재에 비밀번호 옵션을 둬서 특정 서재는 비밀번호 입력후
  승인되면 들어갈 수 있게 하고 싶어." Chosen through explicit questions: real
  server enforcement (not a UI-only gate), the library's name stays visible
  with a lock mark but its contents must be unreadable, and an unlock holds
  until logout. Applies to every account including admins, since the owner is
  the admin.
  Storage is a new `SHELFVIEW_LIBRARY_ACCESS` table (BCrypt hash per library,
  FK cascade); the upstream `LIBRARY` table, model, and DTO are untouched.
  Enforcement is one choke point: `ShelfViewLibraryLockFilter` runs after
  Spring Security and swaps the request's `TalesUser` for a copy whose
  authorized libraries exclude `pinned − unlocked(session)`, which the 80+
  existing authorization call sites (browse, search, dashboard, referential,
  OPDS, thumbnails, page streaming) then enforce unchanged. `TalesUser` gains
  one never-persisted field, `lockedLibraryIds`, and `canAccessAllLibraries()`
  gains `&& lockedLibraryIds.isEmpty()` — the line that suspends the admin
  bypass. Sessions are Spring Session entries (TALES-SESSION cookie), so
  logout or expiry relocks, and cookie-less clients (OPDS, API keys) simply
  never see a locked library.
  API under `/api/shelfview/v1/library-locks`: list lock states (id, name,
  unlocked — the only place a locked library's name may appear), `POST
  {id}/unlock` (404 for a library the sharing rules already hide, 403 on
  mismatch, 429 after 5 straight failures for 30s on top of BCrypt's cost),
  `DELETE {id}/unlock` to relock the session, and admin `PUT`/`DELETE {id}` to
  set or remove the PIN — setting one auto-unlocks the setter's session.
  Web UI: locked libraries render as sidebar entries with an `mdi-lock` icon
  fed by the lock list (the server hides them from `/api/v1/libraries`);
  clicking one opens `LibraryPinDialog`, which stays open with the error on a
  wrong PIN and, on success, refreshes the store and navigates into the
  library. `LibraryActionsMenu` gains labelled admin entries — set/change
  password, remove password (confirmed), and "lock now" for the current
  session — with lock state fetched when the menu opens and every change
  broadcast over `$eventHub` as `shelfview-library-locks-changed`.

### Deliberately not done

- No client-side lock screen for a direct URL into a locked library; the
  server already refuses, and the sidebar is the entry point. A friendlier
  in-place unlock prompt is its own ticket if wanted.
- No PIN field in the add-library dialog; the library actions menu sets one
  after creation.
- Manual relock is an admin menu entry only; a non-admin relocks by logging
  out, which is the lifetime the owner chose.
- SSE keeps broadcasting opaque ids to locked sessions, matching what
  upstream already does for share-restricted users; titles never leak.
- The in-memory failure throttle is per-process. A distributed rate limiter
  is pointless on a single-container deployment.

## Users entry clutters the sidebar, reported 2026-08-30

- [x] SV-1291 Move the sidebar users entry into the settings screen. Owner:
  "사이드메뉴의 사용자 항목을 설정 안으로 넣어줘."
  `PreferencesView` gains a fourth, admin-only tab labelled with the existing
  `users.users` key, embedding the unchanged `SettingsUsers` view (users list
  plus authentication activity). The sidebar entry in `HomeView` is removed.
  `/settings/users` stays a working address as a redirect to
  `/settings?tab=users`, and `created` maps that query to the tab. The
  add-user flow keeps its route: `settings-users-add` moved under the
  `preferences` route as a child, rendering through the `router-view` that
  already sits inside `UsersList` — so the dialog opens on top of the users
  tab, and `created` also selects the tab for a direct link to the add route,
  since the router-view only exists while that tab is active. The admin guard
  moved onto the add route; the redirect target itself is harmless and the
  tab is hidden for non-admins, with the server enforcing the actual APIs.

### Deliberately not done

- Tab changes do not rewrite the URL; none of the existing tabs do that, and
  the query only needs to work inbound.
- `SettingsUsers` keeps its own "사용자" heading inside the tab. Slightly
  redundant under the tab label, but the server tab's embedded views carry
  their own headings the same way.

## No way to clear the authentication activity, reported 2026-08-30

- [x] SV-1292 Clear-all button for the users screen's authentication activity.
  Owner: "사용자 메뉴에서 접근 내역을 지울수 있는 기능을 추가해줘."
  Backend: `DELETE /api/shelfview/v1/authentication-activity` (admin only,
  204) in a small ShelfView controller. It reuses the retention cleanup's
  `deleteOlderThan` with a bound one day ahead rather than adding a
  `deleteAll` to the upstream repository — and deliberately not "now":
  `LoginListener` stamps records with local server time while the daily
  cleanup compares in UTC, so a plain now() in either zone could leave the
  newest records (the very ones being cleared) behind.
  Frontend: a labelled outlined-error button beside the 접근 내역 heading in
  `SettingsUsers`, reusing the unused upstream key
  `authentication_activity.clear_history` (translated in every locale) for
  its label, behind the standard `ConfirmationDialog` (기록 삭제 is a
  confirm-first action per `CLAUDE.md`), with new
  `dialog.delete_authentication_activity` texts in `en`/`ko`. On success the
  table reloads through its existing `loadData`.

### Deliberately not done

- No per-row or per-user deletion; the owner asked to clear the history, and
  the month-long retention cleanup already bounds what accumulates.
- The account tab's own-activity table gets no button. The existing
  `DELETE me/authentication-activity` endpoint is there if that is ever
  wanted, but it was not asked for.

## The aggregate libraries page duplicates the sidebar, reported 2026-08-30

- [x] SV-1293 Remove the 서재 sidebar link and the pinned-libraries aggregate
  page it opened. Owner: "사이드메뉴에서는 '서재'라는 항목이고 메인페이지에는
  '고정된 라이브러리'라고 나와. 이 메뉴와 페이지를 삭제해줘."
  The link (`{name:'libraries', libraryId: all}`) is gone from `HomeView`, but
  the row survives as a non-navigating header (`inactive`, caption style):
  it is the only home of `LibrariesActionsMenu` - sidebar sort, reorder,
  scan-all, empty-trash-all - and those must stay reachable.
  Routing: `/libraries` and `/libraries/all` now redirect to the dashboard,
  and a `noAllAggregateGuard` on `browse-libraries`/`browse-books` sends a
  direct `/libraries/all/series|books` bookmark there too (falling through to
  the existing `noLibraryGuard` for real library ids). Individual library
  pages are untouched.

### Deliberately not done

- The `LIBRARIES_ALL` branches inside `BrowseLibraries`/`BrowseBooks` stay:
  they are interwoven with the per-library logic and the guard already makes
  them unreachable; ripping them out is risk without user-visible gain.
  `DashboardView` keeps aggregating pinned libraries by design - that is what
  이어보기 shows.
- No unit test for the route redirects: instantiating the router in Jest
  drags in the store side effects; the redirect expressions are covered by
  type-checking and the owner's click-through.

## The 서재 row is still in the sidebar, reported 2026-08-30

- [x] SV-1294 Remove the 서재 sidebar row entirely and relocate its menu.
  Owner: "사이드 메뉴에서 '서재'라는 항목이 안사라지고 남아있어." SV-1293 had
  kept the row as a non-navigating header because it was the only home of
  `LibrariesActionsMenu`; the owner wants the row gone, so the menu's four
  functions moved into settings and the row, the menu component, and the
  sidebar's inline `ReorderLibraries` slide-over were all removed:
  - Sort (서재 정렬) becomes a `v-select` on the 유저 인터페이스 tab, and
    reorder becomes a button there that mounts `ReorderLibraries` on demand -
    on demand because mounting that panel switches the sort to MANUAL, which
    must not happen just by visiting settings. The panel's own close button
    (`@dismiss`) hides it again.
  - Scan-all, deep scan-all, and empty-trash-all (admin) become labelled
    buttons in 서버 관리 on the 서버 tab, the deep scan and trash in warning
    color and the trash behind the existing `dialog.empty_trash` confirmation,
    exactly as the menu had them.
  `LibrariesActionsMenu.vue` and its spec are deleted; the spec's coverage
  (three sort options, save-on-select, no write for the unchanged order, and
  now the on-demand reorder mount) moved into `PreferencesView.spec.ts`, so
  no behavior lost its test.

### Deliberately not done

- `ReorderLibraries` itself is unchanged; it was already self-contained and
  its close button works the same embedded in settings.
- No i18n changes: every label reuses the keys the menu and the server
  management screen already had.

## Library browse header redesign, reported 2026-08-30

- [x] SV-1295 Strip the library browse header down to the single toolbar row.
  Owner: "각 서재의 메인페이지 상단 헤더 전면 재디자인" - remove the
  alphabetical filter bar (`ALL # A ... Z`) and the top page shortcuts
  (`< 1 2 3 4 5 >`), keeping only the toolbar row with the library name and
  the 시리즈/책 navigation. Done on both tabs (`BrowseLibraries.vue` had both
  elements, `BrowseBooks.vue` only the top pagination). The bottom pagination
  stays as the way to reach other pages. `AlphabeticalNavigation.vue` and the
  `getSeriesListByAlphabeticalGroups` service wrapper became unused and were
  deleted; the backend `/api/v1/series/list/alphabetical-groups` endpoint is
  untouched.

### Deliberately not done

- `BrowseBooks.vue` still declares an unused `seriesGroups` data field; it was
  dead before this ticket (no alphabetical bar ever rendered there), so it was
  left alone per the surgical-change rule.
- No replacement navigation (infinite scroll, jump-to-letter in the filter
  drawer): not requested; the bottom pagination covers page access.

## Error and improvement audit, 2026-09-06

Owner asked for a sweep of errors and improvable spots, then to fix all six
findings in order. Frontend type-check, unit tests and locale parity were
clean before the sweep; every shelfview endpoint had its authorization check.

- [x] SV-1299 A removed book or series came back on the next scan
  (`Library.scanInterval` defaults to `EVERY_6H`): the scanner restored any
  soft-deleted row whose file was still on disk. Removal now records the URL in
  `SHELFVIEW_REMOVED_ENTRY` and the scanner drops matching entries before
  adding or restoring anything; the library menu gets `제거한 항목 복원`,
  which clears the records for that library and queues a scan. ADR-0023.
- [x] SV-1300 The PIN throttle was one counter per library: a single guesser
  locked every user out for 30 seconds, and the counter reset after the window,
  handing out five fresh tries every 30 seconds (about 14,000 a day against a
  4-digit PIN). It is now keyed per user and library with a wait that doubles
  after each failure past the fifth, capped at one hour, reset only by a
  correct PIN or a PIN change. ADR-0022 amended.
- [x] SV-1301 The runtime image was `eclipse-temurin:23-jre`, out of support.
  Now `25-jre` (LTS). Not 21: the NightMonkeys JXL/HEIF/WebP decoders need the
  FFM API, final only since 22, and would silently drop those formats. The jar
  was started under Temurin 25.0.4.1 locally (health UP, `/` 200). A new
  `.dockerignore` keeps build output, `node_modules` and `Rule_PW.txt` out of
  the build context. `.git` must stay in: the first deploy attempt excluded it
  and `:tales:generateGitProperties` failed the image build (the old container
  kept running; `set -e` stopped the script before `compose up`).
- [x] SV-1302 이어보기 bulk removal used `Promise.all` without a catch, so one
  failed request skipped the reload and left the already-removed cards on
  screen. Each request now swallows its own failure and the reload always runs.
- [x] SV-1303 `ShelfViewPositionController` mirrored a page position into Tales
  read progress against `media.pageCount` while everything else uses
  `shelfViewPageCount(media)`. Unified. No behavior change today because the
  analyzer always fills `pageCount`.

### Deliberately not done

- Per-item restore of removed entries: the all-at-once form per library is
  enough until asked for; a list UI and a second endpoint would be needed.
- `ShelfViewReaderShell.vue` is 7,406 lines. Splitting it is a real
  improvement but not a defect; it needs its own ticket and a plan.
- `relock` and `removePin` answer 204 for an unknown library id. Harmless.

## Error, comment and performance audit, 2026-10-23

Owner asked for a sweep of errors, needless comments and wasted work, then to
fix groups 1, 2 and 3 of the findings in order. Before any change `tsc`, the
shelfview ESLint run and a grep for leftover `console.log`/`TODO`/commented-out
code were clean. Seven parallel reviews covered the fork's own code (shelfview
backend and frontend, and the fork's changes inside upstream files); the
findings below were re-read against the code before being fixed.

Group 1 - defects users hit directly:

- [x] SV-1304 A PDF whose outline links an item back into a list already
  walked (A -> B -> C -> B) spun the manifest request forever: PDFBox's outline
  iterator only stops on returning to the first sibling, and the 500-item cap
  never stopped the top-level loop. Every outline item is now visited once.
- [x] SV-1305 The Keep Reading drain (`while (hasNextPage) await loadNext()`)
  froze the tab when two dashboard loads overlapped: `loadNext()` answers
  false at once while the other load fetches the page, and retrying it starved
  that response. The drain stops when `loadNext()` declines or the loader is
  replaced.
- [x] SV-1306 Incognito reading still saved positions, and the server mirrors a
  page position into read progress, so the book showed up in Keep Reading. All
  three position-save paths now skip incognito.
- [x] SV-1307 Double-page next/previous paired pages by parity while the
  visible spread honoured wide pages, so the page beside a wide page was
  skipped (or repeated further on). Spreads are now laid out from the first
  page, and visible, next, previous and spread start all use that layout.
- [x] SV-1308 Authentication activity was stored in local server time but read
  as UTC, so with `TZ=Asia/Seoul` every login showed nine hours late. It is
  stored in UTC. Rows written before the fix keep the old offset until the
  30-day retention cleanup or a clear-all removes them.

Group 2 - mixed ZIP, reader and server correctness:

- [x] SV-1309 A ZIP holding only TXT and/or PDF entries was analyzed as
  ERR_1006 ("no pages") and could never open. It is now READY with zero image
  pages and the ShelfView mixed manifest reads it; the poster lookup returns
  "no thumbnail" instead of failing on `pages.first()`. Books already marked
  ERR_1006 need a re-analysis.
- [x] SV-1310 ZIP analysis applied the 50 MB image ceiling to TXT, PDF and
  nested archive entries, so one 60 MB PDF failed the whole book (ERR_1008)
  even though the mixed path accepts PDFs up to 100 MB. Those entries are now
  exempt at analysis (only their header is read) and keep their own limits
  when served. Affected books need a re-analysis.
- [x] SV-1311 The "WebGL sharpen" filter drew pages upside down: the texture
  coordinates already map the image's first row to the top, and
  `UNPACK_FLIP_Y_WEBGL` flipped it again.
- [x] SV-1312 `MixedContentAdapter` destroyed the current item before the next
  one loaded, so a second page turn during a TXT download skipped an item and
  a failed load left a dead adapter. The next item now opens first, and a
  superseded or failed open leaves the current item in place.
- [x] SV-1313 The PIN throttle checked "is this user waiting" and recorded the
  failure in separate steps around a ~100 ms BCrypt comparison, so parallel
  requests all passed the check (20 of 20 in a probe). The attempt is now
  counted atomically with the check before the comparison. ADR-0022 amended.
- [x] SV-1314 The day-long image Cache-Control was set before the handler ran
  and stayed on error responses, so a passing 404 on a page or thumbnail stuck
  in the browser for a day. Every exception-resolved response now gets
  `no-store`; served images keep the day-long policy. The BookController 304
  test had asserted the image policy on what was in fact a 404 and now asserts
  `no-store`.

Group 3 - wasted work:

- [x] SV-1315 Every mixed-ZIP PDF page request parsed the whole PDF again just
  to count its pages, undoing the SV-1287 document cache. The count is taken
  once when the PDF is extracted and cached with it.
- [x] SV-1316 Continuous TXT measured every paragraph and re-rendered the whole
  book on almost every scroll frame, because the character offset changes per
  frame. Text now takes its scroll position once scrolling pauses (150 ms);
  fixed pages still follow frame by frame.

### Found and not fixed in this pass

- `ShelfViewLibraryLockFilter` matches `requestURI`, which includes the
  servlet context path; with `server.servlet.context-path` set, PIN locks
  stop applying. Production runs at `/`. Use `servletPath`.
- Bookmark and highlight locators are stored as the client sent them (unknown
  fields included) and bookmark label/note have no length cap.
- `EpubExtractor.readEntryBytes` reads EPUB resources with an unbounded
  `readBytes()`; the SV-1272 byte and ratio limits do not cover it.
- Reader: a portrait phone's forced single page is saved as the book's layout
  (contradicting the `doublePageFitsScreen` comment); canvas filters skip wide
  page detection and reuse a canvas across WebGL/2D modes; the selection
  toolbar overflows the right edge above phone width; continuous scroll puts
  pages past the twelfth back into the pending style; ArrowRight on the end
  prompt means "next book" even in RTL; position and preference flushes send
  requests when nothing changed (four PUTs on close); dictionary lookups are
  not debounced; overlapping `setup` calls can apply an older book's state.
- Server: `ErrorHandlingControllerAdvice` turns type-mismatch 400s into 500s;
  image-directory book names are cut at the last dot (`Ch 1.1` -> `Ch 1`);
  `BookAnalyzer` and `Hasher` follow symlinks where the scanner does not; the
  service worker cache never drops old hashed chunks and can store an OPDS or
  redirect response as the offline shell.
- Performance: the mixed-ZIP manifest decompresses every nested CBZ image to
  count pages and churns the 8-slot nested cache; `PdfExtractor` parses the
  same PDF once per concurrent cold request; RAR5 pages walk the archive
  twice; the lock filter queries locked libraries on every API request; a
  continuous TXT re-render still scans all highlights and bookmarks per
  paragraph (now once per pause rather than per frame).
- Comments that narrate history or no longer match the code, and unused code
  (`talesHistory` plugin, `ZipFileUtils.getZipEntryBytes`, six repository
  delete methods), are listed in the audit report rather than removed.

## ZIP books that fail analysis, 2026-10-23

Owner report after the SV-1304..SV-1316 deploy: archives holding pictures and
videos seem to fail. A read-only census of the 136 live ZIP books in ERROR on
production (entry extensions and sizes from the central directory, no paths
printed) and probes of three copied samples against the current analyzer
found these groups:

- [x] SV-1317 Pictures beside videos (5 books, ERR_1008; videos of
  24 MB-1.7 GB). Analysis held every entry to the 50 MB image ceiling, so one
  video failed the whole book; the nested-archive path did the same and read
  each inner entry fully before checking it was an image. Both now detect the
  type from the header first and apply the image limits only to images. A real
  95-entry sample went from `SHELFVIEW_ARCHIVE_ENTRY_TOO_LARGE` to 84 pages.
  This replaces SV-1310's extension list (TXT/PDF/nested archives are simply
  not images).
- ZIPs of ZIPs (115 books, ERR_1006, analyzed 2026-08-24). The current
  analyzer reads a real sample fine (158 pages), so these need a re-analysis
  only.
- TXT/PDF combinations (5 books, ERR_1006): SV-1309 covers them once
  re-analyzed.
- [ ] One book fails the 100x compression-ratio guard on a single 62 KB
  picture that compresses to 611 bytes (a blank page). The guard has no
  minimum size, so a harmless tiny entry fails the book. Candidate: skip the
  ratio check below a grace size (Apache POI uses 100 KB). Needs an owner
  decision because it loosens an archive-bomb control.
- [ ] One book is high-resolution scans of about 134 megapixels per page
  (10019 x 13360), over `maxImagePixels` (100 M). Raising it costs roughly
  0.5 GB of heap per decoded page; an owner decision, not a defect.
- Three files begin with a ZIP local header but have no end-of-central-
  directory record: truncated copies or downloads. Not fixable in code;
  re-copy the files.
- Unsupported formats: 7z inside ZIP (4 books), EGG (1 book).

## Audit and usability fix pass, 2026-12-19

Owner request: fix everything from the two read-only reports of this session
(defects and room for improvement; design, features and ease of use). Items
that need an owner decision or are forbidden without approval are listed at
the end instead of changed. Nothing here touches the database schema.

Group 1 - access and server hardening:

- [x] SV-1318 The PIN lock filter decided by request path whether to run, and
  the path can be rewritten (`X-Forwarded-Prefix`) or percent-encoded
  (`/%61pi/...`), so a disguised request listed a locked library. The path
  shortcut is gone; requests without a principal still pass through. This also
  closes the earlier note that a servlet context path switched the lock off.
- [x] SV-1319 Page and resource responses carried no content policy, so an
  HTML or SVG entry inside an archive could run script on the Tales origin.
  They now send `default-src 'none'; style-src 'unsafe-inline'; sandbox`.
  Non-API responses also get `X-Content-Type-Options: nosniff`,
  `X-Frame-Options: SAMEORIGIN` and `Referrer-Policy: same-origin`.
  Consequence: Tales can no longer be framed by another origin (a homelab
  dashboard on a different host name, for example).
- [x] SV-1320 Thumbnail-by-id endpoints looked the thumbnail up by its own id
  only, so a thumbnail of a book the user may not see could be fetched through
  the URL of one they may. The owner id is now checked.
- [x] SV-1321 ShelfView text, mixed text, mixed page and image-folder page
  endpoints only required a login. They now require `PAGE_STREAMING`, like the
  upstream page endpoint. There is no role hierarchy: an account with only
  `ADMIN` is refused, exactly as it already was for upstream pages.
- [x] SV-1322 A transient scan (import) of a folder that contains a PIN-locked
  library root is refused (`ERR_1017`); the path is normalized first. Symlinks
  into a locked root are not resolved.
- [x] SV-1323 TXT: `euc-kr` is decoded as `x-windows-949`, the superset
  Windows Notepad actually writes, and every decoding failure answers 400
  `SHELFVIEW_TEXT_ENCODING_UNREADABLE` rather than 500. The server hides
  error messages (`include-message: never`), so the web client treats a bare
  400 from the text endpoint as that code and offers the encoding choices.
- [x] SV-1324 RAR analysis read whole oversized entries to learn their type.
  RAR4 now reads a 64 KiB prefix, RAR5 decides from the header and inspects
  only the selected entry. RAR5 is untested on the development PC (its three
  tests skip without the native library).
- [x] SV-1325 `__MACOSX/` folders and `._*` twins that macOS adds to archives
  are skipped, as are non-image entries of a nested CBZ, in the mixed ZIP
  provider and in the browser-side local archive reader.
- [x] SV-1326 When a scan recognises a moved file as an existing book, the
  ShelfView reader state (position, bookmarks, highlights, preferences) now
  moves to the surviving book before the old row is deleted. The previous/next
  lookup ignores soft-deleted books. Not moved: series-scoped preferences; a
  stored fingerprint keeps the old book id until it is rewritten.

Group 2 - reader:

- [x] SV-1327 Phone: the top bar needed 486 px on a 360 px screen. Previous,
  next and the counter are no longer repeated there when the bottom dock
  shows them; every button now fits.
- [x] SV-1328 Continuous scroll: the saved position is restored after a
  reload, a jump (thumbnail, slider, bookmark) scrolls to its target,
  PageDown/Space/arrow keys scroll, the end prompt opens at the bottom, and
  the counter reaches the last page. A failed load of the saved state no
  longer lets the first page overwrite it.
- [x] SV-1329 Paged TXT sized pages from the window, not from the area text
  really gets, and ignored the gap between paragraphs, so a 1440x900 page
  overflowed by 14 px. The budget now comes from the stage's content box and
  adds a per-paragraph allowance. Measured: no overflow on 12 sampled pages
  at 1440x900 and at 360x740. ADR-0009 is unchanged (whole paragraphs only),
  so a phone page that holds one long paragraph is 40-70% full.
- [x] SV-1330 Mixed ZIP: the counter read `1 / 1` for every picture. It now
  reads `item / items · page / pages`, and a picture item in double-page
  layout turns a whole spread.
- [x] SV-1331 Reader chrome: on wide screens the settings panel moves the
  page aside and no longer covers it; a page slider sits in the panel; the
  thumbnail strip remembers that it was open and numbers its thumbnails; the
  frame around the page appears only after Tab is pressed; the end prompt
  says what each button does (`다 읽음으로 표시`, `목록으로 나가기`,
  `이 쪽에 머물기`).
- [x] SV-1332 Local reader: an archive that finished opening after the user
  had picked another file, or left, stayed open. It is closed now.

Group 3 - browsing:

- [x] SV-1333 Removed or unavailable entries (ADR-0023 soft delete) are left
  out of lists, keep-reading, the search box and search results by default.
  The `사용할 수 없음` filter still shows them. The API default is unchanged.
- [x] SV-1334 The series page has a labelled read button: continue the book
  in progress, else the first unread, else the first. The book page's read
  button uses the same colour on desktop and phone, and the incognito button
  says so.
- [x] SV-1335 A book, series or one-shot that does not exist showed an empty
  page. It now shows the not-found page, also when reached from another book.
- [x] SV-1336 Add-library dialog: `추가` is available on the first tab (the
  forced walk through every tab is gone); a new library scans TXT and image
  folders by default; the two options that rewrite original files are shown
  only on a library that already has them on.
- [x] SV-1337 The empty home screen asks the reader to pick a library and
  lists them (SV-1201 still holds: nothing opens by itself). The settings
  tab is kept in the address. The search box says when nothing was found.
- [x] SV-1338 Dark theme: drawers, cards, lists, tables and dialogs use the
  navy surface tokens, not Vuetify grey; filled primary/accent buttons use
  dark text (white on them measured 1.9:1 and 2.4:1). A third title line no
  longer peeks under a card. The format badge is an icon with a label for
  screen readers. On a phone the menu button no longer covers the
  `이어보기` title or the back button.
- [x] SV-1339 Accessibility and wording: `<html lang>` follows the chosen
  language; Vuetify's built-in strings are translated; rows that act as
  buttons say so; a card opens with Enter and shows a focus ring; progress
  bars and the unread count have names; several Korean labels reworded.

Group 4 - public documents:

- [x] SV-1340 The issue templates linked to a discussion board of a repository
  that does not exist and to `tales.org`, a domain that is not this
  project's (FAQ, log location, a download site); `CONTRIBUTING.md` linked to
  a `CHANGELOG.md` that is not in the repository. Those links, the FAQ
  checkbox and the download option are removed.

### Verified

- Web UI: lint clean, `tsc --noEmit` clean, 49 suites / 376 tests pass,
  production build (`SHELFVIEW_SKIP_TSCHECK=true`, as CI and the Docker image
  build it) completes.
- Server: `:tales:test --rerun` 226 suites / 1141 tests, 0 failures, 3 skipped
  (RAR5, no native library here); ktlint clean.
- Live on a local server with sample media, Chrome at 1440x900 and 360x740,
  dark and light themes, admin and plain user: every item above except
  SV-1322, SV-1324, SV-1326 and the encoding retry buttons of SV-1323, which
  rest on their tests.

### Left for an owner decision

- Splitting a paragraph across TXT pages (ADR-0009) - the only way to fill
  phone pages.
- Trimming upstream leftovers still on screen (creator-role filters, the
  `연재` chip, the metadata tab of the library dialog, collection/read-list
  options): Phase D, SV-1230 onward, together with the server side.
- One word for 책 / 도서 / 권; `KiB` (the size string comes from the API).
- The keep-reading card's checkbox and X (SV-1289/SV-1297 design) and a
  finished book staying in keep-reading (ADR-0021) were left as designed.
- Dependency upgrades (`npm audit` lists 26 advisories), upstream merges.
- The two open items of the 2026-10-23 section (ratio guard grace size,
  134-megapixel scans).
- The web UI build with its type checker on fails with 123 errors at
  `c53f97cd` (126 with this pass; same kinds, same files) - `.vue` script
  blocks are not type-checked anywhere, because CI and the Docker image skip
  the checker and `tsc` reads `.ts` only. Clearing them is its own ticket.
- Unused text: `dialog.edit_library.button_next` in 38 locale files and
  `SHELFVIEW_NESTED_IMAGE_CHAPTER_UNSUPPORTED_ENTRY` in three.
- Wrong upstream addresses that can only be corrected by writing the upstream
  project's real name, which the branding rule removes everywhere else:
  `docs/UPSTREAM_SYNC.md:8` and `SHELFVIEW_MASTER_DEVELOPMENT_PLAN.md:98`,
  `:1560-1564`. `README.md:42` already names it for the licence notice.
- `.github/copilot-instructions.md` and `.github/prompts/` still point to the
  untracked `AGENTS.md`.
- CI builds `tales/docker/Dockerfile.tpl`; production runs
  `Dockerfile.web-tales`. The deployed image is not what CI verifies.
- Production: whether any library has `CBZ 자동 변환` or `확장자 복구` on
  (both rewrite original files), and how the server checkout follows the
  rewritten history at the next deploy.

## Upstream 1.30.3, dependency advisories, UI trimming, upstream links, 2026-12-19

Owner request: fix the 26 dependency advisories, merge upstream 1.30.3, trim
the upstream leftovers still on screen, and correct the wrong upstream
addresses. All four were approved together; the merge brings Gradle 9.8.2,
Kotlin 2.4.10 and Spring Boot 3.5.16 with it. A move to Vue 3 was not asked
for and was not made.

- [x] SV-1341 Upstream 1.24.4 -> 1.30.3 merged file by file
  ([ADR-0024](ADR/ADR-0024-upstream-sync-by-file-merge.md),
  `docs/UPSTREAM_SYNC.md`). Left out: the second web UI (`next-ui`) and
  everything that wires it in, upstream icon artwork, Kobo/KOReader changes
  (removed here by ADR-0017), upstream's repository housekeeping.
  - Database: upstream migrations `20260929165528` (notable entities) and
    `20261002174155` (missing indices) are taken as they are; the tasks
    database gets `20261002175358`. Upstream `V20260225161438__tags_view.sql`
    is older than migrations already applied, so its statement is carried by
    `V20261219120000__series_and_book_tag_view.sql`. `BOOK_PROJECTION` and the
    KOReader hash reset are not added.
  - HTTP sessions are stored in a third SQLite file, `sessions.sqlite`, in the
    configuration directory (upstream's new default). A login survives a
    restart; the first start after this change signs everyone out once.
  - RAR5 and solid RAR are read by the same extractor as RAR4 (junrar 8). The
    native `libarchive` dependency is gone, from `Dockerfile.web-tales` too.
    The archive limits stay in front of it; a solid archive has its
    compression ratio checked over the whole archive, because its entries
    share one stream. `Rar5Extractor` and its test were removed; its three
    tests now run against `RarExtractor` without the "native library present"
    condition, with new tests over every sample archive.
  - The sample RAR files had been renamed by patching bytes, which left their
    header checksums wrong. junrar 7 never checked; junrar 8 does. The
    checksums of four samples were recomputed (checked first against
    upstream's untouched files).
  - `GET /api/v1/settings` answers any signed-in user with the upload size
    limit only; an administrator still gets everything (upstream change).
  - Taken with the range although nothing here uses it yet: v2 referential
    endpoints (the web UI's filter lookups now call them), notable entities
    from ComicInfo, a problem-details error advice for a future v3 API.
  - Removed after the merge because they only serve excluded features:
    KOReader hash handling in the scanner and its tests, the tray menu label
    and locale keys for the second UI.
  - `tales/docs/openapi.json` regenerated: version 1.30.3, 164 paths.
- [x] SV-1342 `npm audit --omit=dev`: 26 -> 14 (critical 2 -> 0, high 9 -> 2,
  moderate 10 -> 7, low 5 -> 5); whole tree 125 -> 94. Done with
  `npm audit fix` (no `--force`), upstream's `axios` and `qs` versions, and an
  override that gives `request` a patched `form-data` and `qs`. No new
  dependency, no major version jump. What remains cannot be fixed on Vue 2:
  `vue-i18n` 8 and `vuetify` 2 (high; the affected functions are not called
  with outside input here - the locale guard in `i18n.ts` is the reason for
  the first), the `request` chain under the EPUB reader (installed, not in the
  bundle) and the Vue 2 template-compiler advisories (templates are compiled
  at build time).
- [x] SV-1343 Upstream leftovers taken off the screen, web UI only; no API,
  DTO or database change, so it can be put back by reverting the files.
  - Creator-role filters are no longer offered in the three filter panels. A
    role filter that an author chip switched on is still listed while active,
    so it can be seen and switched off.
  - Publication status: the filter and the `연재` chip on the series page are
    gone. Old `?status=` links are ignored.
  - Library dialog: the metadata tab is gone; the values are still sent back
    unchanged. A new library starts with name and folder only; `고급 설정`
    shows the scanner and options tabs.
  - Server settings: the two "delete empty collections / read lists after a
    scan" checkboxes are gone; the stored values are not touched.
- [x] SV-1344 Upstream addresses corrected in `docs/UPSTREAM_SYNC.md` and
  `SHELFVIEW_MASTER_DEVELOPMENT_PLAN.md` (repository, developer guide, Docker,
  libraries and API documentation; each address was requested and answered
  200). The development profile no longer allows a stranger's site as a
  cross-origin caller, and API examples no longer point at that site or name
  the upstream author.

### Verified

- Server, on the final tree: `ktlintCheck` passes; `:tales:test` 226 classes,
  1245 tests, 0 failures, 0 skipped (1141 with 3 skipped before the merge);
  `generateOpenApiDocs` boots the application and writes the API description.
- Web UI: lint clean, `tsc --noEmit` exit 0, 50 suites / 379 tests, build
  complete (type checker skipped, as in CI and the Docker image).
- JAR built the way the Docker image builds it: 201 static web files and
  `index.html` inside, the five new migrations inside, no native archive
  library.
- Rehearsal on a copy of the production database (schema `20260906120000`,
  11 libraries, 427 series, 5661 books): the three migrations applied, the
  counts were unchanged, `/` 200, `/actuator/health` UP, and with a throwaway
  account that existed only in the copy: libraries, series, books, the v2
  lookups, settings, thumbnails and a reader manifest all answered 200. In a
  browser: sign-in, a library's series list, and the add-library dialog with
  its `고급 설정` switch. The copy was deleted afterwards.

### Not verified

- Page images and text on real books (the rehearsal machine has no media
  folders), EPUB, real phones.
- RAR5 and solid RAR on real books; only the sample archives were read.
- The desktop packaging (`conveyor.conf`, tray) was merged but not built.

### Left for an owner decision

- Phase D (SV-1230 onward): removing the server side of the trimmed features.
  It is irreversible, needs ADR-0019 accepted and the SV-1238 backup gate.
- Author chips on detail pages still filter by creator. Removing that too
  means removing the three chip links and their query handling.
- Text left without a user: `filter.status`, the two delete-empty labels, the
  metadata-tab labels of the library dialog; `getAuthors` and
  `SearchConditionSeriesStatus` in the web client.
- The remaining advisories need Vue 3 / Vuetify 3 and a move off vue-cli 5 and
  jest 27 (80 of the 94 are development tooling that is never shipped).
- The cover shown for a book without one, `tales-webui/src/assets/cover.svg`,
  is still the upstream logo.
- Closing a browser tab breaks its event stream; the catch-all error handler
  then logs a 500 and fails to write a JSON body into an event stream. Log
  noise only; it predates this work.
- `CLAUDE.md`, `AGENTS.md` and `.github/copilot-instructions.md` still name
  1.24.4 as the base.
- Reading one page of a solid RAR unpacks every entry before it (upstream's
  behaviour). A large solid archive will be slow to page through.
