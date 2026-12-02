# Project Handover

**Project:** Pranith Personal Portfolio
**Status:** COMPLETED — PRODUCTION DEPLOYED AND HANDED OVER
**Handover date:** 2026-12-02
**Live URL:** https://pranithrajamoses-dev.github.io/Pranith_Porfolio/
**Repository:** https://github.com/pranithrajamoses-dev/Pranith_Porfolio (branch `main`)

## 1. Completion summary

The portfolio is a single-page site written in Kotlin with Compose Multiplatform and compiled to Kotlin/Wasm. It is built and deployed to GitHub Pages by GitHub Actions on every push to `main`. The project runs at zero cost and has no backend, database, or paid services.

Final verification (2026-12-02):
- Clean production build (`wasmJsBrowserDistribution`) succeeded on JDK 21.
- Unit tests: 3/3 passed (`wasmJsTest`).
- The latest GitHub Actions deployment succeeded, and the live `index.html` is byte-identical to the local production build.
- Live resources return HTTP 200 with correct content types: page, `composeApp.js`, both `.wasm` files (`application/wasm`), resume PDF (`application/pdf`), `robots.txt`, `sitemap.xml`, `favicon.svg`, and `404.html`.
- The owner manually verified the live site.

## 2. Final architecture

```text
Browser
  └─ index.html  (loader, WasmGC detection, SEO metadata, semantic outline, static fallback)
       ├─ WasmGC supported   → composeApp.js → <hash>.wasm → Compose UI drawn on <canvas id="ComposeTarget">
       └─ WasmGC unsupported → static HTML fallback (summary, resume, GitHub, email)
```

- **Single Gradle module** `composeApp` with one target, `wasmJs`.
- **`commonMain`**: all UI and content. `App.kt` composes the navbar and sections. Content lives as Kotlin data in `model/PortfolioModels.kt`. Theme tokens are in `theme/`.
- **`wasmJsMain`**: `main()` mounts `CanvasBasedWindow` on `ComposeTarget`. `Platform.wasmJs.kt` implements `openUrl` and tells the HTML loader to hide once the first frame renders.
- **`commonTest`**: data and content-guard tests.
- **Not implemented:** a Kotlin/JS (`jsMain`) target. The static HTML fallback in `index.html` was sufficient (see ADR 002 in [TECHNOLOGY_DECISIONS.md](TECHNOLOGY_DECISIONS.md)).

Versions: Kotlin 2.1.0, Compose Multiplatform 1.7.1, kotlinx-coroutines 1.9.0, Gradle 8.11.1, JDK 21.

## 3. Implemented features

- Navbar with smooth scrolling to the Hero, Experience, Projects, Skills, and Resume & Contact sections, plus a footer.
- Responsive layouts for desktop, tablet, and mobile.
- Resume PDF download, email (`mailto:`), and GitHub links.
- Loading screen with a timeout safety fallback.
- WasmGC detection with an accessible static fallback. A `<noscript>` fallback is also included.
- SEO and accessibility support: meta description, canonical URL, OpenGraph, JSON-LD, `robots.txt`, `sitemap.xml`, and a screen-reader semantic outline.
- `404.html` SPA fallback generated during deployment.

## 4. Completed phases

| Phase | Outcome |
| :--- | :--- |
| 0. Environment & team setup | Agents, skills, governance docs |
| 1. Profile research | `docs/content/FACTUAL_PROFILE.md` |
| 2. Content strategy | `docs/content/COPYWRITING_SPECS.md` |
| 3. UI/UX design | `docs/design/DESIGN_SPECIFICATION.md` |
| 4. Design approval | Approved by the owner on 2026-11-30 |
| 5. KMP development | Commit `f44d876` |
| 6. QA | Fixes in `7a89bca` and `3084ee1`; live site verified by the owner |
| 7–8. Deployment & production verification | GitHub Actions → GitHub Pages; verified 2026-12-02 |

## 5. Deployment configuration

- Workflow: `.github/workflows/deploy.yml`. It triggers on a push to `main` or a manual run.
- Pages source: **GitHub Actions**. No secrets or PATs are used; authentication is OIDC (`id-token: write`).
- Published folder: `composeApp/build/dist/wasmJs/productionExecutable/`

Details: [DEPLOYMENT_GUIDE.md](DEPLOYMENT_GUIDE.md).

## 6. Important file locations

| What | Where |
| :--- | :--- |
| Site text, experience, projects, skills, links | `composeApp/src/commonMain/kotlin/model/PortfolioModels.kt` |
| Section layouts | `composeApp/src/commonMain/kotlin/sections/` |
| Colors / spacing / theme | `composeApp/src/commonMain/kotlin/theme/` |
| HTML host, SEO tags, fallback, loader | `composeApp/src/wasmJsMain/resources/index.html` |
| Deployed resume PDF | `composeApp/src/wasmJsMain/resources/Pranith-Android-Engineer-Resume.pdf` |
| Master resume PDF / resume HTML source | `assets/Pranith-Android-Engineer-Resume.pdf`, `docs/assets/resume-source.html` |
| `robots.txt`, `sitemap.xml`, favicon | `composeApp/src/wasmJsMain/resources/` |
| Dependency versions | `gradle/libs.versions.toml` |
| Tests | `composeApp/src/commonTest/kotlin/model/PortfolioDataTest.kt` |
| CI/CD | `.github/workflows/deploy.yml` |

## 7. Maintenance instructions

**Update content (job, project, skill):**
1. Edit `model/PortfolioModels.kt`. Keep every claim factual, and keep defense or employer-confidential details generalized (see `AGENTS.md`).
2. If the change affects the summary, title, or description, also update the matching text in `index.html` (meta tags, JSON-LD, semantic outline, and fallback).
3. Run `./gradlew wasmJsTest`. `PortfolioDataTest` blocks certain unsupported claims and sensitive identifiers.
4. Commit and push to `main`. The site deploys automatically.

**Replace the resume:**
1. Overwrite **both** `assets/Pranith-Android-Engineer-Resume.pdf` and `composeApp/src/wasmJsMain/resources/Pranith-Android-Engineer-Resume.pdf`. They are currently identical. Keep the same filename so existing links keep working.
2. Push, then confirm the live PDF downloads.

**Upgrade dependencies (optional, occasional):**
- Bump versions in `gradle/libs.versions.toml` together, because Kotlin and Compose Multiplatform versions must be compatible. Then run a full build and tests, and check the site in Chrome, Firefox, and Safari.
- Kotlin 2.1.0 requires JDK 21 or lower for Gradle. Upgrading Kotlin is the way to support newer JDKs.

**Annually:** check that the GitHub Actions versions still work, and update `sitemap.xml` if pages are added.

## 8. Known limitations

- **WasmGC required** for the interactive site. Older browsers (for example Safari before 18.2) get the static fallback page instead.
- **Canvas rendering:** text is drawn on a `<canvas>`, so browser text selection, find-in-page, and the DOM inspector don't work on the main UI. SEO depends on the HTML metadata and hidden outline in `index.html`.
- **Bundle size:** about 10 MB of Wasm uncompressed (GitHub Pages serves it compressed). First load on slow connections takes several seconds, which is why the loading screen exists.
- **CI does not run tests.** Run them locally before pushing.
- **Content is duplicated** between `PortfolioModels.kt` and `index.html` (SEO, outline, fallback). Update both together.
- **Two copies of the resume PDF** (see Maintenance).
- **No formal QA test report file** was produced. Phase 6 QA was done interactively, recorded in commit history, and confirmed by the owner on the live site.
- **Local JDK:** Android Studio's bundled JBR (JDK 25) cannot build this project. Use JDK 21.
