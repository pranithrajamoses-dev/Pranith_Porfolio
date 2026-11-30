# Quality Assurance Standards & Testing Protocol

This document establishes the comprehensive QA framework, testing matrices, benchmark criteria, and pass/fail gates enforced by Agent 4 (QA Engineer).

---

## 1. QA Governance & Objectives
Every deliverable in the portfolio project must undergo systematic verification to guarantee:
- **Visual Fidelity**: 100% alignment with the approved Phase 3 Design Specification.
- **Cross-Platform Compatibility**: Robust rendering across all target desktop and mobile browsers.
- **Zero Broken Links**: All navigation anchors, social profiles, and resume downloads must be fully functional.
- **Zero Console Errors**: Build and runtime console must be free of unhandled exceptions.
- **Accessibility & SEO Compliance**: Adherence to WCAG 2.1 AA and modern metadata indexing standards.

---

## 2. Test Verification Matrix

### A. Functional & Link Testing
| Test ID | Test Target | Verification Criteria | Pass / Fail Rule |
| :--- | :--- | :--- | :--- |
| `FN-01` | Navigation Bar Anchors | Clicking Hero, About, Projects, Experience, Skills, Contact smoothly scrolls to respective section. | Zero broken anchors. |
| `FN-02` | Resume PDF Download | Clicking "Download Resume" initiates valid download of actual candidate PDF. | PDF opens cleanly; zero 404s. |
| `FN-03` | GitHub Social Link | External link opens candidate's verified GitHub profile in new tab (`target="_blank"`). | Correct URL and attributes. |
| `FN-04` | LinkedIn Social Link | External link opens candidate's verified LinkedIn profile in new tab. | Correct URL and attributes. |
| `FN-05` | Email Contact Action | Clicking Email button triggers `mailto:` action with pre-populated subject line. | Valid email format. |
| `FN-06` | Project External Links | Project repo and demo links navigate to valid destinations. | Zero dead links. |

### B. Responsive Viewport Testing
| Viewport | Dimensions | Target Devices | Layout Expectations |
| :--- | :--- | :--- | :--- |
| **Desktop (Wide)** | >= 1440px x 900px | 4K / Ultrawide Monitors | Centered container max-width 1200dp; margins balanced; 3-column project cards. |
| **Desktop (Standard)** | 1024px - 1439px | Laptops / MacBooks | 2 or 3-column project grid; full horizontal navbar; sticky header. |
| **Tablet** | 768px - 1023px | iPad / Galaxy Tab | 2-column project cards; adaptive navbar; fluid spacing. |
| **Mobile (Large)** | 414px - 767px | iPhone Plus / Pro Max | Single-column cards; mobile navigation drawer; touch targets >= 48dp. |
| **Mobile (Compact)** | 375px - 413px | iPhone 13/14/15/SE | Clean single-column stack; zero horizontal overflow or clipping. |

### C. Browser Compatibility Testing (WasmGC)
| Browser | Platform | Expected Outcome |
| :--- | :--- | :--- |
| **Google Chrome (v119+)** | Windows / macOS | Flawless Skiko canvas rendering; smooth 60fps animations; splash screen hides upon load. |
| **Mozilla Firefox (v120+)** | Windows / Linux / macOS | Identical rendering; fonts crisp; zero canvas artifacts. |
| **Microsoft Edge (v119+)** | Windows | Full Chromium parity. |
| **Apple Safari (v18.2+)** | macOS / iOS | WasmGC executes smoothly; touch drag and scroll responsive. |
| **Non-WasmGC Browser** | Legacy / Older iOS | Feature detection triggers; displays elegant accessible HTML fallback; no uncaught JS error. |

### D. Performance Benchmarks
- **Initial Perceived Load**: Splash screen displays within **200ms**.
- **Wasm Load & Render Time**: Canvas initialized within **2.5s** on standard broadband.
- **Scroll & Frame Rate**: Sustained **60 fps** during vertical scrolling and card hover transitions.
- **Lighthouse Performance Score**: Minimum **85+** on desktop; minimum **80+** on mobile.

### E. Accessibility & SEO Audit
- **Color Contrast**: Minimum 4.5:1 for body copy; minimum 3.0:1 for headings and UI components.
- **Keyboard Navigation**: Full Tab traversal across interactive buttons and cards; visible focus outline.
- **SEO Validation**: Valid `<title>`, `<meta name="description">`, OpenGraph image card, JSON-LD schema, `sitemap.xml`, and `robots.txt`.

---

## 3. Defect Classification & Severity Gates
- **Severity 1 (Blocker)**: Wasm runtime crash; blank page; broken resume download; production build failure. -> **Phase cannot pass.**
- **Severity 2 (Critical)**: Major visual misalignment; dead external link; mobile horizontal scroll overflow. -> **Phase cannot pass.**
- **Severity 3 (Major)**: Sub-optimal font sizing on tablet; delayed hover state; contrast warning. -> **Must be fixed before Phase 7.**
- **Severity 4 (Minor)**: Minor spacing discrepancy (< 4px); non-blocking suggestion. -> **Can be addressed in maintenance.**

---

## 4. Phase 6 Completion Deliverable
Agent 4 must publish `docs/testing/QA_TEST_REPORT.md` documenting test run results, device logs, screenshot references, and final sign-off before deployment to GitHub Pages.
