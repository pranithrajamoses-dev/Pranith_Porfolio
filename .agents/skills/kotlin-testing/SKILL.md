---
name: kotlin-testing
description: >-
  Execute unit tests, state verification, and business logic tests in Kotlin Multiplatform using kotlin.test and coroutines-test. Use when authoring or running tests in commonTest.
---

# Kotlin Testing Skill

## Overview
This skill guides the construction and execution of automated tests in `commonTest` for shared business logic, view models, and state manipulation in Kotlin Multiplatform.

## Testing Standards
1. **Framework**:
   - Use `kotlin.test` for assertions (`assertEquals`, `assertTrue`, `assertNotNull`).
   - Use `kotlinx-coroutines-test` (`runTest`) for coroutine and StateFlow verification.
2. **Scope**:
   - Test data formatting functions (date formatters, metric strings, URL sanitization).
   - Test ViewModel / StateHolder state transitions (e.g., tab selection, filter states, project expansion).
   - Test data models and JSON deserialization.
3. **Execution**:
   - Run tests across targets: `./gradlew wasmJsTest` or `./gradlew allTests`.
