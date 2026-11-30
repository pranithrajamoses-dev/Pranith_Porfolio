---
name: kotlin-wasm
description: >-
  Configure and optimize Kotlin/Wasm (wasmJs) compilation, WebAssembly Garbage Collection (WasmGC), canvas rendering, and browser deployment. Use when working on the wasmJs target.
---

# Kotlin/Wasm Development Skill

## Overview
Kotlin/Wasm (`wasmJs`) leverages modern WebAssembly with native Garbage Collection (WasmGC), producing high-performance, compact binaries compiled from Kotlin.

## Key Requirements & Capabilities
1. **Target Specification**:
   - Target name: `wasmJs` in Gradle Kotlin DSL.
   - Entry point: `composeApp/src/wasmJsMain/kotlin/main.kt`.
   - Canvas binding: `CanvasBasedWindow(title = "Pranith - Android Software Engineer", canvasElementId = "ComposeTarget") { App() }`.
2. **WasmGC Browser Prerequisites**:
   - Requires modern browsers supporting WasmGC:
     - Google Chrome / Chromium >= 119
     - Mozilla Firefox >= 120
     - Safari >= 18.2 (macOS Sequoia / iOS 18.2)
     - Microsoft Edge >= 119
3. **Binary Optimization**:
   - Production build command: `./gradlew wasmJsBrowserDistribution`.
   - Output directory: `composeApp/build/dist/wasmJs/productionExecutable/`.
   - Binary size minimization: Enable compiler optimizations, dead-code elimination (DCE), and gzip/brotli compression on static hosting.
4. **Host HTML Wrapper**:
   - Canvas container configured with `width: 100%; height: 100%; overflow: hidden;`.
   - Initial loading spinner / splash screen in HTML to display while the WebAssembly binary and Skiko runtime are downloading.
