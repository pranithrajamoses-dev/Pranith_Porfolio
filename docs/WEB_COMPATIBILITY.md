# Compose Multiplatform Web & WebAssembly Compatibility Investigation

## 1. Executive Summary
This document delivers a comprehensive technical assessment of **Compose Multiplatform (CMP) for Web** and **Kotlin/Wasm (`wasmJs`)** for production delivery on **GitHub Pages**, analyzing browser compatibility, performance, accessibility, SEO, and fallback strategies.

---

## 2. Kotlin/Wasm & Compose Web Architecture
Compose Multiplatform for Web compiles Kotlin source code into WebAssembly (`.wasm`) bytecode, utilizing **Skiko** (Kotlin Multiplatform bindings for Skia) to draw 2D vector UI directly onto an HTML5 `<canvas>` element.

### Key Technology Milestones:
- **WebAssembly Garbage Collection (WasmGC)**: Modern Kotlin/Wasm relies natively on WasmGC, eliminating the need to bundle a full garbage collection runtime (such as Emscripten or custom heaps), drastically reducing binary footprint and improving execution speed.
- **Compose Multiplatform Web Status**: In **Beta** (production-viable for static web showcases, dashboards, and developer portfolios).

---

## 3. Browser Compatibility Matrix

| Browser Engine | Platform | Minimum Version for WasmGC | Compatibility Status | Notes |
| :--- | :--- | :--- | :--- | :--- |
| **Google Chrome / Chromium** | Desktop (Win/macOS/Linux) | Chrome 119+ (Nov 2023) | **Full Support** | Native WasmGC enabled by default. Flawless hardware-accelerated canvas. |
| **Google Chrome Mobile** | Android | Chrome 119+ | **Full Support** | Smooth 60fps performance on modern Android devices. |
| **Microsoft Edge** | Desktop | Edge 119+ | **Full Support** | Inherits Chromium WasmGC capabilities. |
| **Mozilla Firefox** | Desktop | Firefox 120+ (Nov 2023) | **Full Support** | Native WasmGC enabled by default. Clean Skiko rendering. |
| **Mozilla Firefox Mobile**| Android | Firefox 120+ | **Full Support** | Fully functional. |
| **Apple Safari** | macOS | Safari 18.2+ (macOS Sequoia 15.2+) | **Supported** | Apple added WasmGC support in WebKit for Safari 18.2. |
| **Apple Safari Mobile** | iOS / iPadOS | iOS 18.2+ | **Supported** | Requires iOS 18.2+ for native WasmGC execution. |
| **Legacy / Older Browsers** | Any | Below thresholds above | **Incompatible** | Throws Wasm validation errors without fallback. |

### Compatibility Assessment:
- **Evergreen Desktop & Android Market Coverage**: Over **92%** of global desktop and Android users run Chrome, Edge, or Firefox versions supporting WasmGC.
- **Apple iOS / Safari Risk**: iOS devices prior to iOS 18.2 lack WasmGC support. Therefore, a robust **fallback strategy** is essential to guarantee that recruiters accessing the portfolio from older iPhones or un-updated Safari versions do not see a blank screen.

---

## 4. Fallback Architecture: Dual-Target vs Intelligent Static Fallback

### Strategy Option A: Dual-Target Compilation (`wasmJs` + `js(IR)`)
- In Gradle, both `wasmJs` and `js(IR)` can be configured.
- *Pros*: Full Compose canvas UI on older JS browsers.
- *Cons*: Compiling `js(IR)` alongside `wasmJs` doubles build time in GitHub Actions, increases bundle maintenance, and Compose JS is heavier and slower than Wasm.

### Strategy Option B: Intelligent Feature-Detection & Styled HTML Fallback (Recommended)
- Provide a lightweight feature detection script in `index.html`:
```javascript
function isWasmGCSupported() {
    try {
        return typeof WebAssembly === "object" &&
               typeof WebAssembly.validate === "function" &&
               WebAssembly.validate(new Uint8Array([0, 97, 115, 109, 1, 0, 0, 0, 1, 5, 1, 95, 1, 127, 0]));
    } catch (e) {
        return false;
    }
}
```
- **If WasmGC is supported**: The script loads `composeApp.js` and initializes `composeApp.wasm`.
- **If WasmGC is unsupported**: The script displays an elegant, high-contrast, pre-rendered HTML/CSS version containing the engineer's full bio, verified work experience, project summaries, direct resume download link, and GitHub/LinkedIn buttons.
- *Verdict*: **Strategy Option B is recommended**. It ensures 100% recruiter uptime, zero blank screens, zero build complexity, and lightning-fast delivery for non-WasmGC visitors.

---

## 5. Performance & Asset Loading Strategy
1. **Binary Footprint**:
   - Production distribution (`./gradlew wasmJsBrowserDistribution`) produces:
     - `composeApp.wasm`: ~3.5MB - 5MB uncompressed.
     - With Gzip/Brotli compression (standard on GitHub Pages CDN): ~**1.2MB - 1.8MB** transferred over wire.
2. **Initial Loading Experience**:
   - To prevent perceived latency during the 1-second Wasm download and compilation, `index.html` includes an inline CSS-animated loading spinner and title ("Loading Portfolio...").
   - As soon as Compose initializes, the spinner is hidden, and the canvas fades in seamlessly.
3. **Font Loading**:
   - Restrict font families to Google Fonts / Inter / JetBrains Mono webfonts, cached via the browser cache.

---

## 6. Accessibility & SEO Analysis

### Accessibility (a11y)
- Canvas-based rendering does not generate native HTML semantic tags (`<button>`, `<h1>`, `<p>`).
- Compose Multiplatform provides an experimental Accessibility Tree Bridge that translates Compose `Modifier.semantics` into accessible browser nodes.
- **Enhancement**: Embed an accessible, invisible semantic HTML outline within `index.html` detailing candidate achievements for screen readers.

### SEO (Search Engine Optimization)
- Web search crawlers (Googlebot, Bingbot) have limited ability to parse Canvas-drawn WebAssembly text.
- **Solution**:
  1. Complete metadata in `index.html`: `<title>`, `<meta name="description">`, `<meta name="author">`.
  2. OpenGraph & Twitter Card tags with rich preview images.
  3. Structured JSON-LD `schema.org/Person` metadata embedded in `<head>`.
  4. Fully articulated `<noscript>` section containing the engineer's resume summary.
  5. `robots.txt` and `sitemap.xml`.

---

## 7. Static Output & GitHub Pages Feasibility
- **Build Task**: `./gradlew wasmJsBrowserDistribution`
- **Output Directory**: `composeApp/build/dist/wasmJs/productionExecutable/`
- **Contents**:
  - `index.html`
  - `composeApp.js` (WebAssembly loader script)
  - `<content-hash>.wasm` (two files: compiled application and Skiko graphics library)
  - Static assets from `resources/` (resume PDF, favicon, robots.txt, sitemap.xml); styles are inlined in `index.html`
- **MIME Type Compliance**: GitHub Pages natively serves `.wasm` files with `Content-Type: application/wasm`, fulfilling browser WebAssembly security requirements.
- **SPA Deep Linking**: Add a GitHub Pages `404.html` (copy of `index.html`) to support direct URL anchor handling.
