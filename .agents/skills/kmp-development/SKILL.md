---
name: kmp-development
description: >-
  Architect and implement Kotlin Multiplatform projects with shared business logic, clean source sets, and multi-target compilation for web applications. Use when structuring KMP projects, organizing source sets, or sharing code.
---

# Kotlin Multiplatform Development Skill

## Overview
This skill guides the design, structuring, and implementation of Kotlin Multiplatform (KMP) codebases specifically optimized for web delivery while maintaining platform-agnostic shared architecture.

## Core Principles
1. **Source Set Hierarchy**:
   - `commonMain`: Contains all domain models, business logic, view models/state holders, and shared Compose UI components.
   - `wasmJsMain`: Contains WebAssembly browser entry points (`main()`), canvas binding (`CanvasBasedWindow`), and browser-specific interop.
   - `jsMain` (Optional Fallback): Contains JavaScript browser entry points and legacy JS interop.
   - `commonTest`: Unit tests for shared state, view models, and formatting logic.
2. **Expect/Actual Separation**:
   - Keep `expect` declarations minimal. Use dependency injection or interface abstraction over scattered `expect/actual` functions.
   - Common use cases for `expect/actual` in web targets: platform clipboard access, URL launching (`window.open`), window dimensions observation, and browser history/location.
3. **Clean Code & Idiomatic Kotlin**:
   - Immutable data classes for state.
   - Kotlin Coroutines & StateFlow for asynchronous reactivity.
   - Kotlinx Serialization for structured JSON parsing.
