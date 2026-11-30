---
name: kmp-web-performance
description: >-
  Optimize Kotlin/Wasm and Compose Multiplatform web loading times, binary size, font delivery, and frame rates. Use when analyzing and improving web performance.
---

# KMP Web Performance Optimization Skill

## Overview
WebAssembly applications require downloading the Wasm runtime, compiled bytecode, and Skiko rendering engine. This skill outlines strategies to achieve sub-second perceived load times and smooth 60fps rendering.

## Optimization Strategies
1. **Perceived Performance & Splash Screen**:
   - Display an immediate lightweight CSS animated loading indicator in `index.html` before the Wasm bundle downloads and initializes.
   - Transition smoothly into the Compose canvas once `CanvasBasedWindow` renders its first frame.
2. **Binary Optimization**:
   - Run production compilation with compiler dead-code elimination (DCE): `./gradlew wasmJsBrowserDistribution`.
   - Ensure the static web server (GitHub Pages) serves assets with gzip/brotli compression.
3. **Asset & Font Optimization**:
   - Embed only the needed font weights (e.g., Inter Regular 400, SemiBold 600, Bold 700).
   - Use SVG vectors or Compose native `ImageVector` paths rather than heavy raster bitmaps.
   - Compress project preview images (WebP format with responsive sizing).
4. **Runtime Performance**:
   - Minimize unnecessary recompositions using `remember`, `@Stable`, and immutable data models.
   - Use `LazyColumn` for scrollable lists to ensure off-screen composables are not measured and drawn needlessly.
