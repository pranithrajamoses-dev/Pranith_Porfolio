---
name: seo-web-metadata
description: >-
  Implement search engine optimization and social preview metadata for client-rendered WebAssembly and single-page applications. Use when configuring index.html, OpenGraph, Twitter Cards, and schema markup.
---

# SEO and Web Metadata Skill

## Overview
Because Compose Multiplatform web compiles into a single WebAssembly canvas application, search engine web spiders (especially those with minimal JavaScript/Wasm execution) rely heavily on static HTML metadata in `index.html`.

## Required SEO Implementations
1. **Host `index.html` Metadata**:
   - Primary tags: `<title>`, `<meta name="description">`, `<meta name="author">`, `<meta name="keywords">`.
   - Canonical URL: `<link rel="canonical" href="https://<username>.github.io/<repo>/">`.
2. **Social Preview Tags (OpenGraph & Twitter Cards)**:
   - `<meta property="og:title" content="...">`
   - `<meta property="og:description" content="...">`
   - `<meta property="og:type" content="website">`
   - `<meta property="og:image" content="assets/preview-card.png">`
   - `<meta name="twitter:card" content="summary_large_image">`
3. **Structured Data (JSON-LD)**:
   - Embed a `schema.org/Person` script tag in `index.html`:
     ```html
     <script type="application/ld+json">
     {
       "@context": "https://schema.org",
       "@type": "Person",
       "name": "Pranith",
       "jobTitle": "Android Software Engineer",
       "knowsAbout": ["Android", "Kotlin Multiplatform", "Compose", "Real-Time Systems", "Networking"],
       "sameAs": ["https://github.com/...", "https://linkedin.com/in/..."]
     }
     </script>
     ```
4. **Crawlability Assets**:
   - `robots.txt`: Allowing all compliant search engine crawlers.
   - `sitemap.xml`: Providing canonical URLs and change frequencies.
   - `<noscript>` block in `index.html`: Full factual text summary for crawlers and accessibility tools.
