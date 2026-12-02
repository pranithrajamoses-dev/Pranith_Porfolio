# GitHub Pages Deployment Architecture & CI/CD Pipeline

This document defines the automated deployment architecture, GitHub Actions configuration, MIME type handling, and hosting configurations for publishing the Kotlin Multiplatform portfolio on GitHub Pages.

---

## 1. Hosting Architecture
- **Platform**: GitHub Pages
- **Cost**: **$0.00 (Zero budget)**
- **Distribution Type**: Static WebAssembly & JavaScript Single Page Application (SPA)
- **Source Build Artifact**: `composeApp/build/dist/wasmJs/productionExecutable/`
- **Output Files**:
  - `index.html` (Application host and Wasm loader)
  - `composeApp.js` (WebAssembly glue and runtime bootstrapper)
  - `<content-hash>.wasm` (two files: compiled Kotlin/Wasm application and Skiko graphics library; names change per build)
  - Static assets (resume PDF, `favicon.svg`, `robots.txt`, `sitemap.xml`); styles are inlined in `index.html`
  - `404.html` (SPA fallback copy of `index.html` for deep links)

---

## 2. Key Technical Constraints & Solutions

### A. WebAssembly MIME Type Serving
- Modern browsers enforce strict MIME type checking before compiling WebAssembly.
- GitHub Pages natively serves `.wasm` files with the header `Content-Type: application/wasm`.
- Verification command:
  ```bash
  curl -I https://pranithrajamoses-dev.github.io/Pranith_Porfolio/<content-hash>.wasm
  ```

### B. Base Path and Subpath Resolution
- Default GitHub Pages repositories are hosted under `https://<username>.github.io/<repo-name>/`.
- Relative asset paths in `index.html` and `composeApp.js` must be relative (`./`) rather than absolute (`/`), ensuring seamless asset loading under any repository subpath.

### C. SPA Deep Linking & 404 Fallback
- In single-page applications, reloading a route (e.g., `/projects`) on GitHub Pages triggers a standard GitHub 404.
- **Solution**: The CI/CD pipeline copies `index.html` to `404.html`. Any non-root request loads `404.html`, triggering the client-side router/canvas navigation.

### D. Zero-Credential Security Standard
- The workflow utilizes GitHub's native `GITHUB_TOKEN` with explicit OpenID Connect (OIDC) permissions:
  ```yaml
  permissions:
    contents: read
    pages: write
    id-token: write
  ```
- **Absolute Rule**: Never create, request, or commit personal access tokens (PATs), passwords, or deployment secrets.

---

## 3. GitHub Actions CI/CD Pipeline
The live workflow is [`.github/workflows/deploy.yml`](../.github/workflows/deploy.yml), which is the single source of truth. It checks out the code, sets up Temurin JDK 21 and Gradle, makes `gradlew` executable, runs `./gradlew wasmJsBrowserDistribution`, copies `index.html` to `404.html`, uploads the `productionExecutable/` folder, and deploys it with `actions/deploy-pages@v4`.

Operating procedures (deploying, verifying, troubleshooting, rollback) are in [DEPLOYMENT_GUIDE.md](DEPLOYMENT_GUIDE.md).

---

## 4. Post-Deployment Verification Checklist
1. [ ] Deployment completes with green checkmark in GitHub Actions.
2. [ ] Visit live GitHub Pages URL.
3. [ ] Confirm HTTP 200 (`application/wasm`) for both `.wasm` files.
4. [ ] Confirm CSS loader displays and fades out upon canvas initialization.
5. [ ] Confirm all assets (resume PDF, images, fonts) load with HTTP 200.
6. [ ] Confirm zero console errors.
