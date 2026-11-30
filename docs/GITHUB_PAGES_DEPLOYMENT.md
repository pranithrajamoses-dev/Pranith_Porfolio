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
  - `composeApp.wasm` (Compiled Kotlin/Wasm bytecode)
  - `styles.css` & Assets (resume PDF, project screenshots, favicons)
  - `404.html` (SPA fallback copy of `index.html` for deep links)

---

## 2. Key Technical Constraints & Solutions

### A. WebAssembly MIME Type Serving
- Modern browsers enforce strict MIME type checking before compiling WebAssembly.
- GitHub Pages natively serves `.wasm` files with the header `Content-Type: application/wasm`.
- Verification command:
  ```bash
  curl -I https://<username>.github.io/<repo>/composeApp.wasm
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

## 3. GitHub Actions CI/CD Pipeline Blueprint
File path: `.github/workflows/deploy.yml`

```yaml
name: Deploy Kotlin/Wasm Portfolio to GitHub Pages

on:
  push:
    branches:
      - main
  workflow_dispatch:

# Ensure only one deployment runs at a time
concurrency:
  group: "pages"
  cancel-in-progress: false

permissions:
  contents: read
  pages: write
  id-token: write

jobs:
  build-and-deploy:
    environment:
      name: github-pages
      url: ${{ steps.deployment.outputs.page_url }}
    runs-on: ubuntu-latest
    steps:
      - name: Checkout Code
        uses: actions/checkout@v4

      - name: Set up JDK 21
        uses: actions/setup-java@v4
        with:
          distribution: 'temurin'
          java-version: '21'

      - name: Setup Gradle
        uses: gradle/actions/setup-gradle@v4
        with:
          cache-read-only: false

      - name: Build Kotlin/Wasm Distribution
        run: ./gradlew wasmJsBrowserDistribution --no-daemon --stacktrace

      - name: Prepare SPA 404 Fallback
        run: |
          cp composeApp/build/dist/wasmJs/productionExecutable/index.html composeApp/build/dist/wasmJs/productionExecutable/404.html

      - name: Upload GitHub Pages Artifact
        uses: actions/upload-pages-artifact@v3
        with:
          path: composeApp/build/dist/wasmJs/productionExecutable/

      - name: Deploy to GitHub Pages
        id: deployment
        uses: actions/deploy-pages@v4
```

---

## 4. Post-Deployment Verification Checklist
1. [ ] Deployment completes with green checkmark in GitHub Actions.
2. [ ] Visit live GitHub Pages URL.
3. [ ] Confirm HTTP 200 response for `composeApp.wasm`.
4. [ ] Confirm CSS loader displays and fades out upon canvas initialization.
5. [ ] Confirm all assets (resume PDF, images, fonts) load with HTTP 200.
6. [ ] Confirm zero console errors.
