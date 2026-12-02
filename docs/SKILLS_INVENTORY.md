# Skills Inventory & Competency Matrix

This document provides a comprehensive catalog of all 18 configured Antigravity skills, their operational scope, triggers, and assigned agent ownership.

---

## Skills Catalog

| ID | Skill Name | Path | Primary Owner | Supporting Agents | Trigger Condition / Purpose |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **01** | `kmp-development` | `.agents/skills/kmp-development/SKILL.md` | Agent 3 (KMP Dev) | Agent 0 | Architecting multiplatform source sets (`commonMain`, `wasmJsMain`), expect/actual definitions. |
| **02** | `compose-multiplatform` | `.agents/skills/compose-multiplatform/SKILL.md` | Agent 3 (KMP Dev) | Agent 2 | Declarative UI, theme providers, atomic composables, and Skiko canvas rendering. |
| **03** | `kotlin-wasm` | `.agents/skills/kotlin-wasm/SKILL.md` | Agent 3 (KMP Dev) | Agent 5 | Configuring Kotlin/Wasm target, WasmGC bytecode compilation, and `CanvasBasedWindow`. |
| **04** | `kotlin-js-compatibility` | `.agents/skills/kotlin-js-compatibility/SKILL.md` | Agent 3 (KMP Dev) | Agent 4 | Dual-target configuration and JS/HTML graceful fallback for non-WasmGC browsers. (Final build uses the static HTML fallback only; no `jsMain` target.) |
| **05** | `gradle-kotlin-dsl` | `.agents/skills/gradle-kotlin-dsl/SKILL.md` | Agent 3 (KMP Dev) | Agent 5 | Managing `build.gradle.kts`, `settings.gradle.kts`, and `libs.versions.toml`. |
| **06** | `portfolio-ui-ux-design` | `.agents/skills/portfolio-ui-ux-design/SKILL.md` | Agent 2 (Designer) | Agent 0, Agent 1 | Establishing visual identity, dark-mode themes, wireframes, and design specs. |
| **07** | `personal-branding` | `.agents/skills/personal-branding/SKILL.md` | Agent 1 (Content) | Agent 0 | Crafting executive summary, positioning statements, and Android engineer narrative. |
| **08** | `resume-analysis` | `.agents/skills/resume-analysis/SKILL.md` | Agent 1 (Content) | Agent 0 | Ingesting resume/LinkedIn, extracting verified metrics, masking defense details. |
| **09** | `responsive-ui-compose` | `.agents/skills/responsive-ui-compose/SKILL.md` | Agent 3 (KMP Dev) | Agent 2, Agent 4 | Multi-breakpoint layouts (`BoxWithConstraints`, `WindowSizeClass`) for mobile/tablet/desktop. |
| **10** | `web-accessibility-compose` | `.agents/skills/web-accessibility-compose/SKILL.md` | Agent 3 (KMP Dev) | Agent 2, Agent 4 | WCAG 2.1 AA compliance, Compose semantics, focus rings, and screen-reader accessibility. |
| **11** | `seo-web-metadata` | `.agents/skills/seo-web-metadata/SKILL.md` | Agent 1 (Content) | Agent 5 | OpenGraph cards, Twitter preview tags, JSON-LD Schema.org, sitemap, and robots.txt. |
| **12** | `kmp-web-performance` | `.agents/skills/kmp-web-performance/SKILL.md` | Agent 3 (KMP Dev) | Agent 4, Agent 5 | Wasm binary dead-code elimination, initial loading splash screen, 60fps frame rate. |
| **13** | `kotlin-testing` | `.agents/skills/kotlin-testing/SKILL.md` | Agent 3 (KMP Dev) | Agent 4 | Unit testing shared logic, StateFlows, and view models in `commonTest`. |
| **14** | `browser-compatibility-testing`| `.agents/skills/browser-compatibility-testing/SKILL.md` | Agent 4 (QA) | Agent 3 | Cross-browser validation across Chrome, Firefox, Safari (macOS & iOS), and Edge. |
| **15** | `git-github-workflows` | `.agents/skills/git-github-workflows/SKILL.md` | Agent 5 (DevOps) | All Agents | Git branching conventions, atomic commits, conventional commit syntax, clean history. |
| **16** | `github-actions-ci` | `.agents/skills/github-actions-ci/SKILL.md` | Agent 5 (DevOps) | Agent 3 | Authoring `.github/workflows/deploy.yml` with JDK 21 setup and Gradle caching. |
| **17** | `github-pages-deployment` | `.agents/skills/github-pages-deployment/SKILL.md` | Agent 5 (DevOps) | Agent 0, Agent 4 | GitHub Pages artifact upload, `.wasm` MIME type verification, and SPA `404.html` routing. |
| **18** | `security-confidentiality` | `.agents/skills/security-confidentiality/SKILL.md` | All Agents | Agent 0 (Enforcer)| Enforcing defense/confidential project masking, zero credential leaks, and privacy. |

---

## Skill Architecture & Progressive Loading
All 18 skills are saved within `.agents/skills/<skill-name>/SKILL.md` conforming to Antigravity's progressive disclosure architecture. Skills are indexed by name and description in the agent's index and loaded on-demand when relevant tasks are triggered.
