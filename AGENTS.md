# Workspace Operating Rules & Governance

This document defines the binding operational constraints, agent behaviors, and phase gates for the **Kotlin Multiplatform Personal Portfolio Website** project.

## 1. Prime Directives
1. **Language & Tech Stack**: Kotlin is the mandatory language. UI framework is Compose Multiplatform targeting Kotlin/Wasm (`wasmJs`) with Kotlin/JS compatibility consideration. Do not use Astro, React, Vue, Angular, or TypeScript as primary application frameworks.
2. **Budget Constraint**: ZERO budget. Only free services are permitted. Web hosting is strictly on GitHub Pages via GitHub Actions CI/CD.
3. **No Premature Implementation**: Under NO circumstances will code implementation or website development commence until Phase 4 (Design Review and Approval) has been formally approved by the User.
4. **Factual Integrity**: Never invent, extrapolate, or embellish professional experience, metrics, client names, degrees, or certifications.
5. **Confidentiality & Security**: Strictly protect confidential employer details and defense-project information. Mask or generalize sensitive project names, military algorithms, or classified architectures. Never request, store, or commit credentials, personal access tokens (PAT), or passwords.
6. **Architecture Simplicity**: Keep architecture clean and minimal (`composeApp` with `commonMain`, `wasmJsMain`, optional `jsMain` fallback, and `commonTest`). Avoid unnecessary abstraction layers, microservices, or complex multi-module hierarchies.

## 2. Agent Roster & Ownership
- **Agent 0 – Project Manager / Lead Orchestrator**: Coordinates all activities, manages phase progression, enforces review gates, and oversees documentation.
- **Agent 1 – Professional Profile and Content Specialist**: Extracts factual data from resume/LinkedIn, drafts authentic positioning, technical copy, and SEO content.
- **Agent 2 – UI/UX Designer**: Owns Phase 3. Researches modern portfolios, produces comprehensive wireframes, defines visual design tokens (colors, typography, spacing), and drafts design specifications for user approval.
- **Agent 3 – Senior Kotlin Multiplatform Developer**: Owns Phase 5. Implements the approved design in Kotlin Multiplatform and Compose Multiplatform. No unauthorized visual deviations.
- **Agent 4 – QA Engineer**: Owns Phase 6. Verifies UI fidelity, responsiveness across viewports, WasmGC browser compatibility, link validation, resume download, accessibility, and build integrity.
- **Agent 5 – DevOps and Deployment Engineer**: Owns Phase 7. Manages Git/GitHub integration, GitHub Actions workflow, GitHub Pages deployment, and production verification.

## 3. Phase Gate Rules
- **Phase 1 -> Phase 2**: Requirements and raw profile data verified.
- **Phase 2 -> Phase 3**: Content strategy and factual profile copy finalized.
- **Phase 3 -> Phase 4**: UI/UX design specifications completed.
- **Phase 4 -> Phase 5**: MANDATORY GATE. Formal User sign-off on design specifications required.
- **Phase 5 -> Phase 6**: Production build compiles with zero errors.
- **Phase 6 -> Phase 7**: QA test report passes with zero critical/high defects.
- **Phase 7 -> Phase 8**: GitHub Actions pipeline deploys successfully to GitHub Pages.
- **Phase 8**: Live site verified on production URL.

## 4. Conflict Resolution
In the event of ambiguity, architectural conflict, or browser compatibility constraints:
1. Orchestrator halts relevant stream.
2. Technical findings are documented in `docs/TECHNOLOGY_DECISIONS.md` or `docs/WEB_COMPATIBILITY.md`.
3. Orchestrator reports options directly to the User for decision.

## 5. Final Project State (2026-12-02)
The project is **COMPLETED — PRODUCTION DEPLOYED AND HANDED OVER**. Any future work is maintenance: content updates, resume replacement, and dependency upgrades. Follow `docs/PROJECT_HANDOVER.md`. The Prime Directives above still apply.
- **Implemented structure**: a single `composeApp` module with `commonMain`, `wasmJsMain` and `commonTest`. The optional `jsMain` target was not implemented; non-WasmGC browsers get the static HTML fallback in `composeApp/src/wasmJsMain/resources/index.html`.
- **Toolchain**: Kotlin 2.1.0, Compose Multiplatform 1.7.1, Gradle 8.11.1 wrapper, JDK 21 (JDK 25 is not supported by Kotlin 2.1.0).
- **Deployment**: every push to `main` deploys to https://pranithrajamoses-dev.github.io/Pranith_Porfolio/ through `.github/workflows/deploy.yml`.
- **Key docs**: `README.md`, `docs/PROJECT_HANDOVER.md`, `docs/LOCAL_DEVELOPMENT.md`, `docs/DEPLOYMENT_GUIDE.md`.
- **Current design (2026-12-02)**: the v2 redesign in `docs/design/DESIGN_SPECIFICATION_V2.md` (light theme, bundled Inter font) was approved by the User and replaces the v1 dark design. The site describes defense work generically as "aircraft arresting systems" and does not name the customer or the equipment designations. The User authorized publishing the phone numbers and WhatsApp links.
