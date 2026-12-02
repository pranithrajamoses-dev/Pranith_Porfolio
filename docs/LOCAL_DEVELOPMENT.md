# Local Development Guide

## 1. Required tools

| Tool | Version | Notes |
| :--- | :--- | :--- |
| JDK | **21** | Must be 21. JDK 25 fails with Kotlin 2.1.0 (see Troubleshooting). |
| Gradle | 8.11.1 | Provided by the wrapper (`gradlew` / `gradlew.bat`). No separate install needed. |
| Node.js / Yarn | managed | Downloaded automatically by the Kotlin Gradle plugin. No separate install needed. |
| Browser | WasmGC-capable | Chrome/Edge 119+, Firefox 120+, Safari 18.2+. |

CI uses Temurin JDK 21 (see `.github/workflows/deploy.yml`). Use the same major version locally.

## 2. Windows setup

1. Install a JDK 21. Either option works:
   - Eclipse Temurin 21 from https://adoptium.net/, or
   - the JetBrains Runtime 21 that IntelliJ IDEA downloads to `%USERPROFILE%\.jdks\jbr-21.x.x`.

   **Do not** rely on the JBR bundled with Android Studio. Recent releases ship JDK 25.
2. Point `JAVA_HOME` at it for the current PowerShell session:

   ```powershell
   $env:JAVA_HOME = "$env:USERPROFILE\.jdks\jbr-21.0.11"   # adjust to your JDK 21 path
   & "$env:JAVA_HOME\bin\java" -version                    # should print 21.x
   ```

   To make it permanent, set `JAVA_HOME` under *System Properties → Environment Variables*.
3. Run Gradle with the batch wrapper from the repository root:

   ```powershell
   .\gradlew.bat wasmJsBrowserDevelopmentRun
   ```

   In Git Bash, use `./gradlew` and `export JAVA_HOME="/c/Users/<you>/.jdks/jbr-21.0.11"`.

## 3. Run the site locally

```bash
./gradlew wasmJsBrowserDevelopmentRun
```

This starts a webpack dev server, normally at http://localhost:8080, and serves `composeApp/src/wasmJsMain/resources/`. Stop it with `Ctrl+C`.

To try the optimized production bundle locally, run `./gradlew wasmJsBrowserProductionRun`.

## 4. Run tests

```bash
./gradlew wasmJsTest
```

- The tests live in `composeApp/src/commonTest/kotlin/` and run in a headless browser through Karma.
- Results go to `composeApp/build/test-results/wasmJsBrowserTest/` and the HTML report to `composeApp/build/reports/tests/wasmJsTest/index.html`.
- Current suite: 3 tests in `PortfolioDataTest`, covering nav targets, populated content, and a guard against unsupported claims and sensitive identifiers.

## 5. Production build

```bash
./gradlew wasmJsBrowserDistribution
```

Output: `composeApp/build/dist/wasmJs/productionExecutable/`

| File | Purpose |
| :--- | :--- |
| `index.html` | Host page: loader, WasmGC detection, SEO metadata, fallback |
| `composeApp.js` | Kotlin/Wasm loader and JS glue |
| `<hash>.wasm` (2 files) | Compiled application and Skiko graphics library |
| `composeResources/` | Compose resources |
| `Pranith-Android-Engineer-Resume.pdf`, `favicon.svg`, `robots.txt`, `sitemap.xml` | Static assets copied from `resources/` |

A full clean build including tests takes several minutes. The first build is the slowest because it downloads the toolchains.

## 6. Troubleshooting

| Symptom | Cause / Fix |
| :--- | :--- |
| `FAILURE: Build failed with an exception. What went wrong: 25.0.3` (or another bare version number) | Gradle is running on JDK 25, which Kotlin 2.1.0 cannot parse. Set `JAVA_HOME` to a JDK 21. |
| `JAVA_HOME is set to an invalid directory` | The path is wrong. It must point to the JDK root (the folder that contains `bin\java.exe`). |
| `java: command not found` | No JDK is on `PATH`. Set `JAVA_HOME`. The wrapper uses it. |
| Page shows the "WasmGC not supported" fallback | The browser is too old, or WasmGC is disabled. Update the browser. |
| Blank page in the browser | Open DevTools → Console. Make sure you opened the dev server URL and not `index.html` from disk (`file://` cannot load Wasm). |
| Tests fail to start the browser | Karma needs a headless Chrome. Make sure Chrome is installed, or run tests in CI. |
| Strange or stale build errors | Run `./gradlew clean` and rebuild. If that doesn't help, also delete `.gradle/`, `.kotlin/` and `build/` (all git-ignored). |
| Dependency download errors | Check network/proxy. Run once with `--refresh-dependencies`. |
