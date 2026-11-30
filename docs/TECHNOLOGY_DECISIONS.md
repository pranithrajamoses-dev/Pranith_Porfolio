# Architecture Decision Records (ADRs)

This document formalizes the key architectural, technological, and infrastructural decisions governing the Kotlin Multiplatform Personal Portfolio project.

---

## ADR 001: Framework Selection – Kotlin Multiplatform & Compose Multiplatform
- **Status**: Accepted
- **Context**: The portfolio belongs to a Senior Android Software Engineer specializing in native development, real-time networking, and system-level architecture. While traditional web stacks (Astro, Next.js, React) are widely used, building the portfolio in Kotlin directly showcases the engineer's core domain competence ("dogfooding").
- **Decision**: Adopt Kotlin Multiplatform (KMP) and JetBrains Compose Multiplatform (CMP) for the entire application UI and logic. Do not use Astro, React, Vue, or TypeScript as the primary application framework.
- **Consequences**:
  - *Positive*: Directly demonstrates advanced Kotlin proficiency to mobile and systems hiring teams; single shared codebase in `commonMain`; identical UI mental model to Jetpack Compose on Android.
  - *Negative*: Web target relies on canvas rendering and WebAssembly, which has larger initial binary footprints and unique accessibility/SEO requirements compared to pre-rendered HTML.

---

## ADR 002: Web Target Strategy – Kotlin/Wasm (`wasmJs`) with Graceful Compatibility
- **Status**: Accepted
- **Context**: Compose Multiplatform Web compiles to WebAssembly (`wasmJs`) using modern WebAssembly Garbage Collection (WasmGC). WasmGC is supported in modern Evergreen browsers (Chrome 119+, Firefox 120+, Safari 18.2+, Edge 119+), but older browsers or restricted enterprise corporate environments lack support.
- **Decision**: 
  1. Primary target is **Kotlin/Wasm (`wasmJs`)** for maximum rendering performance, low memory overhead, and smooth 60fps animations.
  2. Implement an intelligent HTML wrapper detection script in `index.html` to probe for WasmGC support before executing bytecode.
  3. For browsers lacking WasmGC: provide an accessible, styled static HTML fallback containing full candidate profile data, resume download link, and GitHub/LinkedIn buttons, with the option to compile an auxiliary `js(IR)` target if cross-browser testing demonstrates necessity.
- **Consequences**:
  - *Positive*: Optimal performance on 90%+ of modern recruiter devices; zero crash on older engines.

---

## ADR 003: Rendering Model – Skiko Canvas Rendering
- **Status**: Accepted
- **Context**: Compose Multiplatform for Web renders by drawing pixels onto an HTML5 `<canvas>` via Skiko (Kotlin bindings for Skia), rather than emitting HTML DOM nodes.
- **Decision**: Accept Skiko Canvas rendering for the visual UI layer. Compensate for canvas limitations by:
  1. Injecting rich, semantic HTML elements, OpenGraph metadata, and JSON-LD schema into the host `index.html` for SEO and web crawlers.
  2. Providing an HTML `<noscript>` and accessible text outline for screen readers.
  3. Configuring pointer hover modifiers and cursor styles explicitly within Compose.
- **Consequences**:
  - *Positive*: Pixel-perfect visual fidelity across all browsers; exact reproduction of Android Jetpack Compose designs.
  - *Negative*: Traditional web inspector cannot inspect individual DOM elements; accessibility requires Compose semantic tree configuration.

---

## ADR 004: Build & Dependency Management – Gradle Kotlin DSL with Version Catalog
- **Status**: Accepted
- **Context**: Consistent, reproducible builds across developer machines and CI/CD pipelines require standardized build scripts and centralized dependency management.
- **Decision**: Use Gradle Kotlin DSL (`build.gradle.kts`, `settings.gradle.kts`) along with Gradle Version Catalogs (`gradle/libs.versions.toml`).
- **Consequences**:
  - *Positive*: Type-safe build configurations; centralized version bumping; native compatibility with JetBrains and Android Studio toolchains.

---

## ADR 005: Hosting & CI/CD – GitHub Pages with GitHub Actions
- **Status**: Accepted
- **Context**: The project has a strict **ZERO budget ($0.00)** constraint and must be permanently maintained without recurring operational costs.
- **Decision**: Deploy static distribution artifacts (`composeApp/build/dist/wasmJs/productionExecutable/`) to GitHub Pages via an automated GitHub Actions pipeline.
- **Consequences**:
  - *Positive*: Zero hosting fees; native Git-driven deployments; global CDN caching; high reliability.
  - *Negative*: Requires repository subpath handling and custom 404 SPA fallback handling.
