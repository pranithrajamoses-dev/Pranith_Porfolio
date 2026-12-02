# Pranith Raja Moses — Personal Portfolio

A single-page personal portfolio for an Android Software Engineer, written entirely in **Kotlin** with **Compose Multiplatform**, compiled to **Kotlin/Wasm**, and hosted for free on **GitHub Pages**.

**Live website:** https://pranithrajamoses-dev.github.io/Pranith_Porfolio/

## Features

- Sections: Hero, Experience, Projects, Skills, Resume & Contact, Footer, with a navbar that scrolls to each section.
- Responsive layout for desktop, tablet, and mobile widths.
- Downloadable resume PDF (`Pranith-Android-Engineer-Resume.pdf`).
- Branded loading screen that hides when the first Compose frame renders.
- WasmGC feature detection: browsers without WasmGC (or without JavaScript) get a static HTML fallback with the profile summary, resume link, and contact links.
- SEO: title, meta description, canonical URL, OpenGraph tags, JSON-LD, `robots.txt`, `sitemap.xml`, and a hidden semantic HTML outline for crawlers and screen readers.
- Automatic build and deployment on every push to `main`.

## Technology stack

| Area | Choice |
| :--- | :--- |
| Language | Kotlin 2.1.0 |
| UI | Compose Multiplatform 1.7.1 (Material 3) |
| Web target | Kotlin/Wasm (`wasmJs`), rendered on a canvas |
| Build | Gradle 8.11.1 (wrapper), Kotlin DSL, version catalog |
| JDK | 21 |
| CI/CD | GitHub Actions (`.github/workflows/deploy.yml`) |
| Hosting | GitHub Pages (zero cost) |

## Repository structure

```text
.
├── .github/workflows/deploy.yml     # Build + deploy to GitHub Pages
├── composeApp/
│   ├── build.gradle.kts             # wasmJs target configuration
│   └── src/
│       ├── commonMain/composeResources/  # Inter font files (Latin subset) and OFL licence
│       ├── commonMain/kotlin/
│       │   ├── App.kt               # Root composable and page layout
│       │   ├── components/          # Navbar, buttons, icons, tags, section scaffolding
│       │   ├── model/               # Portfolio content and data models
│       │   ├── sections/            # Hero, About, Skills, Experience, Projects, Education, Resume, Contact, Footer
│       │   ├── theme/               # Colours, Inter type scale, spacing, breakpoints
│       │   └── util/Platform.kt     # expect declarations (links, download, clipboard, year, reduced motion, first frame)
│       ├── commonTest/kotlin/       # Unit tests for portfolio data
│       └── wasmJsMain/
│           ├── kotlin/              # main() entry point and browser actuals
│           └── resources/           # index.html, resume PDF, favicon, robots.txt, sitemap.xml
├── assets/                          # Master copy of the resume PDF
├── docs/                            # Project, design, content, and operations documentation
├── gradle/libs.versions.toml        # Dependency versions
├── build.gradle.kts / settings.gradle.kts / gradle.properties
└── AGENTS.md                        # Workspace rules for AI agents
```

## Prerequisites

- **JDK 21** (Temurin, or the JetBrains Runtime 21 bundled with IntelliJ IDEA). Newer JDKs such as 25 are not supported by Kotlin 2.1.0.
- Git.
- A WasmGC-capable browser (recent Chrome, Edge, Firefox, or Safari 18.2+).
- Internet access on first build. Gradle downloads itself, the dependencies, Node.js, and the test browser tooling.

## Local setup

```bash
git clone https://github.com/pranithrajamoses-dev/Pranith_Porfolio.git
cd Pranith_Porfolio
```

Set `JAVA_HOME` to a JDK 21 installation. Windows-specific steps are in [docs/LOCAL_DEVELOPMENT.md](docs/LOCAL_DEVELOPMENT.md).

## Run locally

```bash
./gradlew wasmJsBrowserDevelopmentRun     # Windows: gradlew.bat wasmJsBrowserDevelopmentRun
```

A development server starts (normally at http://localhost:8080) and opens the site in your browser.

## Run tests

```bash
./gradlew wasmJsTest
```

## Build the production distribution

```bash
./gradlew wasmJsBrowserDistribution
```

The output is written to `composeApp/build/dist/wasmJs/productionExecutable/`. That folder is exactly what gets published to GitHub Pages.

## Deploy

Deployment is automatic: push to `main` and the **Deploy Kotlin/Wasm Portfolio to GitHub Pages** workflow builds and publishes the site. You can also trigger it manually from the repository's **Actions** tab (*Run workflow*). See [docs/DEPLOYMENT_GUIDE.md](docs/DEPLOYMENT_GUIDE.md).

## Documentation

- [docs/PROJECT_HANDOVER.md](docs/PROJECT_HANDOVER.md): completion summary, architecture, maintenance
- [docs/LOCAL_DEVELOPMENT.md](docs/LOCAL_DEVELOPMENT.md): environment setup, tests, builds, troubleshooting
- [docs/DEPLOYMENT_GUIDE.md](docs/DEPLOYMENT_GUIDE.md): GitHub Pages and Actions operations
- [docs/TECHNOLOGY_DECISIONS.md](docs/TECHNOLOGY_DECISIONS.md): architecture decision records
- [docs/design/DESIGN_SPECIFICATION.md](docs/design/DESIGN_SPECIFICATION.md): approved visual design
- [docs/content/COPYWRITING_SPECS.md](docs/content/COPYWRITING_SPECS.md): approved site copy
