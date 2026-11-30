---
name: github-pages-deployment
description: >-
  Deploy static WebAssembly sites to GitHub Pages with proper MIME types, base paths, and single-page application fallback routing. Use when deploying or troubleshooting GitHub Pages.
---

# GitHub Pages Deployment Skill

## Overview
GitHub Pages provides free static web hosting, but WebAssembly and single-page applications require specific configurations to function properly.

## Key Considerations & Configurations
1. **Permissions**:
   - Set GitHub Actions workflow permissions:
     ```yaml
     permissions:
       contents: read
       pages: write
       id-token: write
     ```
2. **Deployment Action**:
   - `actions/deploy-pages@v4`
3. **WASM MIME Type**:
   - GitHub Pages natively serves `.wasm` files with the correct `application/wasm` MIME type.
4. **Base Path & Repository Subpath**:
   - If hosted at `https://<username>.github.io/<repo>/`, relative asset paths (wasm, js, fonts) must use relative URLs (`./`) or the repository subpath.
5. **SPA Routing Workaround**:
   - Copy `index.html` to `404.html` in the distribution folder to prevent 404 errors when users refresh deep URLs.
