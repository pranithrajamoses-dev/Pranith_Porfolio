---
name: github-actions-ci
description: >-
  Author and maintain GitHub Actions workflows for building, testing, and generating artifacts for Kotlin Multiplatform web applications. Use when creating or updating CI/CD pipelines.
---

# GitHub Actions CI Skill

## Overview
This skill details how to configure high-efficiency GitHub Actions automation for building and verifying Kotlin Multiplatform web distributions.

## Pipeline Architecture
1. **Runner Environment**:
   - `runs-on: ubuntu-latest`
2. **JDK Setup**:
   - `actions/setup-java@v4` with `distribution: 'temurin'` and `java-version: '21'` or `'25'`.
3. **Gradle Cache**:
   - `gradle/actions/setup-gradle@v4` to cache Gradle dependencies, wrapper, and configuration cache.
4. **Build Step**:
   - Run: `./gradlew wasmJsBrowserDistribution --no-daemon --stacktrace`
   - Output path: `composeApp/build/dist/wasmJs/productionExecutable/`
5. **Artifact Upload**:
   - `actions/upload-pages-artifact@v3` with `path: composeApp/build/dist/wasmJs/productionExecutable/`
