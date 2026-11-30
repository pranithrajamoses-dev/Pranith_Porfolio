---
name: kotlin-js-compatibility
description: >-
  Configure dual-target or fallback compatibility between Kotlin/Wasm and Kotlin/JS for browsers lacking WasmGC support. Use when implementing cross-browser fallbacks.
---

# Kotlin/JS Compatibility Skill

## Overview
While Kotlin/Wasm offers superior runtime performance, older browsers or legacy environments lack WasmGC support. This skill details the dual-target architecture and graceful fallback strategies.

## Dual-Target Architecture
1. **Gradle Configuration**:
   ```kotlin
   kotlin {
       wasmJs {
           browser {
               commonWebpackConfig {
                   outputFileName = "composeApp.js"
               }
           }
           binaries.executable()
       }
       js(IR) {
           browser()
           binaries.executable()
       }
   }
   ```
2. **Shared UI Layer**:
   - 100% of Compose UI code resides in `commonMain`.
   - `wasmJsMain` and `jsMain` share identical composable invocations, binding to the same canvas element ID in their respective entry points.
3. **Client-Side Feature Detection & Redirect**:
   - Host `index.html` detects WasmGC availability via JavaScript before bootstrapping:
     ```javascript
     function hasWasmGC() {
         return typeof WebAssembly === "object" && typeof WebAssembly.validate === "function" &&
                WebAssembly.validate(new Uint8Array([0, 97, 115, 109, 1, 0, 0, 0, 1, 5, 1, 95, 0, 1, 123]));
     }
     ```
   - If WasmGC is supported: load `composeApp.wasm`.
   - If WasmGC is unsupported: load JS distribution or render a lightweight, static accessible HTML fallback.
