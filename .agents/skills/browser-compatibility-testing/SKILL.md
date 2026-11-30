---
name: browser-compatibility-testing
description: >-
  Verify cross-browser behavior, WebAssembly GC compliance, Canvas rendering fidelity, and mobile responsiveness. Use during QA testing.
---

# Browser Compatibility Testing Skill

## Overview
Because Kotlin/Wasm relies on the recent WebAssembly Garbage Collection (WasmGC) proposal, systematic testing across diverse browser engines and operating systems is mandatory.

## Testing Matrix
1. **Desktop Browsers**:
   - Google Chrome / Chromium (Version 119+): Verify full WasmGC support and hardware-accelerated canvas.
   - Mozilla Firefox (Version 120+): Verify WasmGC flags, canvas rendering, and font kerning.
   - Apple Safari (Version 18.2+): Verify macOS Sequoia / Safari WasmGC support.
   - Microsoft Edge (Version 119+): Verify Chromium-based compatibility.
2. **Mobile Browsers**:
   - Chrome Mobile (Android): Verify touch gestures, viewport scaling, and orientation changes.
   - Safari Mobile (iOS 18.2+): Verify WasmGC execution, touch scroll behavior, and safe area insets.
3. **Fallback & Legacy Testing**:
   - Browsers without WasmGC: Verify that the browser detects incompatibility gracefully and displays the fallback content without throwing an unhandled runtime crash.
4. **Interactive Verification**:
   - Mouse hover states and cursor pointer transitions.
   - Keyboard Tab traversal and Enter/Space activation.
   - External links opening in new tabs (`target="_blank"`).
   - Resume download trigger.
