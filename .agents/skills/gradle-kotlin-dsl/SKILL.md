---
name: gradle-kotlin-dsl
description: >-
  Manage multiplatform build configurations, dependencies, version catalogs, and tasks using Gradle Kotlin DSL. Use when writing or editing build.gradle.kts and settings.gradle.kts.
---

# Gradle Kotlin DSL Skill

## Overview
This skill provides best practices for configuring Gradle builds for Kotlin Multiplatform using Kotlin DSL (`.gradle.kts`) and Gradle Version Catalogs (`libs.versions.toml`).

## Standard Project Structure
```text
├── gradle/
│   ├── wrapper/
│   │   ├── gradle-wrapper.jar
│   │   └── gradle-wrapper.properties
│   └── libs.versions.toml
├── settings.gradle.kts
├── build.gradle.kts (Root)
└── composeApp/
    └── build.gradle.kts
```

## Guidelines
1. **Version Catalog (`libs.versions.toml`)**:
   - Centralize all dependency versions: Kotlin (e.g., 2.1.0+), Compose Multiplatform (1.7.0+), Coroutines, Serialization.
   - Clean alias references in `build.gradle.kts`: `implementation(libs.compose.ui)`, `implementation(libs.kotlinx.coroutines.core)`.
2. **Root `build.gradle.kts`**:
   - Apply plugins with `apply false` at root level.
   - Keep root script clean and free of subproject build logic.
3. **Subproject `composeApp/build.gradle.kts`**:
   - Configure `plugins { alias(libs.plugins.kotlinMultiplatform); alias(libs.plugins.composeMultiplatform); alias(libs.plugins.composeCompiler) }`.
   - Configure source sets hierarchy using `applyDefaultHierarchyTemplate()`.
   - Exclude unnecessary dependencies to keep binary sizes lean.
