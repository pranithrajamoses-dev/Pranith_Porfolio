# Deployment Guide

This is the operational guide for publishing the portfolio. For the background design rationale (MIME types, base paths, SPA fallback), see [GITHUB_PAGES_DEPLOYMENT.md](GITHUB_PAGES_DEPLOYMENT.md).

- **Repository:** https://github.com/pranithrajamoses-dev/Pranith_Porfolio
- **Live URL:** https://pranithrajamoses-dev.github.io/Pranith_Porfolio/
- **Cost:** $0 (GitHub Pages + GitHub Actions on a public repository)

## 1. GitHub Pages configuration (one-time, already done)

In the repository go to **Settings → Pages → Build and deployment → Source** and select **GitHub Actions**.

No branch-based publishing, `gh-pages` branch, personal access token, or repository secret is used. The workflow authenticates with GitHub's built-in OIDC token.

## 2. The workflow

File: [`.github/workflows/deploy.yml`](../.github/workflows/deploy.yml)

| Setting | Value |
| :--- | :--- |
| Triggers | `push` to `main`, and manual `workflow_dispatch` |
| Permissions | `contents: read`, `pages: write`, `id-token: write` |
| Concurrency | group `pages`, no cancel-in-progress |
| Runner | `ubuntu-latest` |

Steps:
1. Checkout (`actions/checkout@v4`)
2. JDK 21 Temurin (`actions/setup-java@v4`)
3. Gradle setup with caching (`gradle/actions/setup-gradle@v4`)
4. `chmod +x gradlew`
5. `./gradlew wasmJsBrowserDistribution --no-daemon --stacktrace`
6. Copy `index.html` → `404.html` (SPA fallback)
7. Upload `composeApp/build/dist/wasmJs/productionExecutable/` (`actions/upload-pages-artifact@v3`)
8. Deploy (`actions/deploy-pages@v4`)

Note: the workflow does not run the unit tests. Run `./gradlew wasmJsTest` locally before pushing.

## 3. Deployment process

1. Make and commit changes on `main` (or merge a branch into `main`).
2. Run `./gradlew wasmJsTest wasmJsBrowserDistribution` locally and confirm it succeeds.
3. `git push origin main`
4. Watch the run under **Actions → Deploy Kotlin/Wasm Portfolio to GitHub Pages**. It usually takes a few minutes.

To redeploy without a code change, open the workflow in **Actions**, click **Run workflow**, and choose `main`.

Every push to `main` deploys, including documentation-only changes.

## 4. Verify a deployment

1. The workflow run shows a green check. The `deploy` step prints the page URL.
2. Open https://pranithrajamoses-dev.github.io/Pranith_Porfolio/ in a private window. The loading screen should give way to the portfolio.
3. Check the key resources (Git Bash):

   ```bash
   B=https://pranithrajamoses-dev.github.io/Pranith_Porfolio
   for p in "" composeApp.js Pranith-Android-Engineer-Resume.pdf robots.txt sitemap.xml favicon.svg; do
     curl -s -o /dev/null -w "%{http_code} %{content_type}  /$p\n" "$B/$p"
   done
   ```

   Expect `200` for each, with `application/pdf` for the resume.
4. The `.wasm` files have content-hashed names that change with each build. Find them with `ls composeApp/build/dist/wasmJs/productionExecutable/*.wasm` after a local build, or in DevTools → Network. Each should return `200 application/wasm`.
5. In DevTools → Console, confirm there are no errors. Click *Download Resume* and the navbar links.
6. GitHub Pages' CDN can serve cached files for a few minutes. Hard-refresh (`Ctrl+F5`) if you still see the old version.

## 5. Troubleshooting failed deployments

| Failure | Fix |
| :--- | :--- |
| Build step fails | Open the step log. Reproduce locally with `./gradlew wasmJsBrowserDistribution --stacktrace` on JDK 21, then fix and push. |
| `deploy-pages` fails with "Pages not enabled" / 404 | Set **Settings → Pages → Source** to **GitHub Actions**. |
| Permission / OIDC error | Make sure the workflow still has `pages: write` and `id-token: write`, and that the `github-pages` environment (Settings → Environments) allows the `main` branch. |
| Run is queued for a long time | Another `pages` deployment is running (concurrency group). Wait for it to finish. |
| Site deploys but shows a blank page | Check the Console. Make sure asset paths in `index.html` are relative (`./`), not absolute (`/`). |
| Old content still shown | CDN cache. Wait a few minutes, then hard-refresh. |
| Gradle cache problems | Re-run the job. If it keeps failing, delete the caches under **Actions → Caches**. |

## 6. Rollback

Revert the bad commit and push. That triggers a fresh deployment of the previous state:

```bash
git revert <bad-commit-sha>
git push origin main
```

Never force-push `main`.
