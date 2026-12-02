# Project Overview: Kotlin Multiplatform Personal Portfolio

## 1. Executive Summary
This project establishes a premium, professional personal portfolio website for an **Android Software Engineer** with deep expertise in **real-time systems, networking, and Kotlin Multiplatform**.

The portfolio will be built with **Kotlin** and **Compose Multiplatform** targeting **Kotlin/Wasm (`wasmJs`)**, delivering a high-performance, reactive, and visually refined web experience. It will be hosted entirely on **GitHub Pages** with a **ZERO financial budget**, automated by **GitHub Actions**.

## 2. Core Objectives
- **Professional Branding**: Position the engineer as a senior Android & Kotlin Multiplatform specialist capable of architecting complex real-time applications.
- **Recruiter & Hiring Engagement**: Optimize content for technical recruiters, engineering managers, and executive leadership at international tech firms, MNCs, and product companies.
- **Showcase Technical Depth**: Highlight real-time systems, low-latency networking, memory optimization, and modern reactive architecture.
- **Dogfooding Technology**: Demonstrate cutting-edge Kotlin skills by building the web portfolio itself in Kotlin Multiplatform and Compose Multiplatform rather than traditional JavaScript/TypeScript frameworks.
- **Accessible Resume Delivery**: Provide direct, reliable resume access and verified contact channels.

## 3. Technology Stack & Constraints

| Layer | Selection | Justification |
| :--- | :--- | :--- |
| **Language** | Kotlin | Primary engineering language of candidate; ensures seamless code sharing and idioms |
| **UI Framework** | Compose Multiplatform (CMP) | Declarative, reactive UI shared across platforms |
| **Web Compilation** | Kotlin/Wasm (`wasmJs`) | High-performance WebAssembly with native Garbage Collection (WasmGC) |
| **Compatibility Layer** | Kotlin/JS or Static HTML Fallback | Ensures graceful user experience on browsers lacking WasmGC support |
| **Build Tooling** | Gradle Kotlin DSL (`build.gradle.kts`) | Standard modern Kotlin build system with Version Catalogs |
| **CI/CD** | GitHub Actions | Automated build, test, and static distribution artifact generation |
| **Hosting** | GitHub Pages | Free, reliable, globally distributed static hosting |
| **Budget** | $0.00 (Zero) | No paid hosting, no backend servers, no paid APIs |

### Explicit Exclusions
- **No Traditional Web Frameworks**: Astro, React, Vue, Angular, Next.js, and TypeScript are excluded as primary application frameworks.
- **No Backend Infrastructure**: No Node.js servers, Spring Boot backends, or cloud serverless functions.
- **No Databases**: 100% static client-side distribution.
- **No Paid Services**: Zero ongoing operational costs.

## 4. Application Architecture
```text
composeApp/
├── src/
│   ├── commonMain/         # Shared domain models, portfolio content, Theme, Composable UI
│   │   └── kotlin/
│   │       ├── model/      # Portfolio content and data models (PortfolioModels.kt)
│   │       ├── theme/      # Color.kt, Type.kt, Spacing.kt, Theme.kt, Fonts.kt
│   │       ├── components/ # Navbar, Buttons, Icons, Content (tags, headers), Interaction
│   │       ├── sections/   # Hero, About, Skills, Experience, Projects, Education, Resume, Contact, Footer
│   │       ├── util/       # expect declarations (openUrl, downloadFile, copyToClipboard, currentYear, ...)
│   │       └── App.kt      # Main portfolio Composable layout
│   ├── wasmJsMain/         # Kotlin/Wasm entry point and Skiko Canvas binding
│   │   ├── kotlin/         # main.kt (CanvasBasedWindow "ComposeTarget"), util/Platform.wasmJs.kt
│   │   └── resources/      # index.html, favicon.svg, resume PDF, robots.txt, sitemap.xml
│   └── commonTest/         # Unit tests for portfolio data
└── build.gradle.kts
```

> Final implementation note: the optional `jsMain` fallback target was not needed. Browsers without WasmGC get a static HTML fallback embedded in `index.html`. Current status and maintenance information are in [PROJECT_HANDOVER.md](PROJECT_HANDOVER.md).

## 5. Development Lifecycle (Phases 1 - 8)
1. **Phase 1 – Profile Research and Requirements**: Dissect resume, extract verified data, identify defense/confidential boundaries.
2. **Phase 2 – Personal Branding and Content Strategy**: Craft executive positioning, quantified case studies, and SEO copy.
3. **Phase 3 – UI/UX Design**: Wireframing, typography, color palettes, responsive layouts, and interaction specifications.
4. **Phase 4 – Design Review and Approval**: **MANDATORY GATE**. Formal sign-off by User before code starts.
5. **Phase 5 – Kotlin Multiplatform Development**: Gradle setup, Compose UI implementation in `commonMain`, Wasm integration.
6. **Phase 6 – QA and Browser Compatibility**: Multi-browser WasmGC testing, responsiveness, accessibility, link validation.
7. **Phase 7 – GitHub Integration and Deployment**: GitHub Actions workflow, GitHub Pages deployment, MIME verification.
8. **Phase 8 – Final Production Verification**: Live domain check, resume download validation, handover.
