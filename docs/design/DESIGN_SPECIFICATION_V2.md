# Design Specification v2 — Professional Redesign

**Status:** APPROVED by the User on 2026-12-02 and implemented. Decisions are recorded in §7.
**Supersedes:** [DESIGN_SPECIFICATION.md](DESIGN_SPECIFICATION.md) (v1, dark theme)
**Visual mockup:** https://claude.ai/artifact/LiGyUNKRNojzZyAfDtCRFe (desktop 1440 px, mobile 390 px, design-system board)

---

## 1. Review of the current site

| # | Weakness | Effect |
| :--- | :--- | :--- |
| 1 | Dark "terminal" look: near-black canvas, cyan + emerald accents, monospace tags and badges | Reads as a developer template rather than a senior engineer's profile |
| 2 | Hero "metric" badges mix unlike things (`<100ms Latency`, a customer-telemetry badge, `Fiber & RF Links`, `79.50% (B.E. ECE)`) | Only one is a metric. The academic score as a hero headline weakens the message |
| 3 | No About or Education section. "About" scrolls to the hero, and education is tucked inside the resume card | Missing a recruiter-friendly summary |
| 4 | Experience and Projects repeat almost the same bullet text | Feels padded, and the projects don't show what the role was |
| 5 | Inter is specified in v1 but not bundled, so the canvas falls back to a default font. Body text is 13–14 sp in many places | Weak typographic quality, and small text |
| 6 | Emoji used as icons (📍 📄 🎓 ☰) | Emoji depend on font coverage in canvas rendering and look inconsistent |
| 7 | Every block sits in a bordered card | Visual noise. No hierarchy between panels |
| 8 | The navbar has no active-section indicator and only a single 768 dp breakpoint | Weak orientation. Tablet layout is cramped |
| 9 | Resume "download" opens a new tab (`window.open`) | Not a real download |
| 10 | Contact is email and GitHub only. The footer year is hard-coded, and the footer talks about the CI/CD pipeline | Recruiters can't phone. Footer copy is aimed at developers |

Kept unchanged: the single-module KMP/Wasm architecture, the loading screen, WasmGC detection with the static HTML fallback, SEO metadata, the hidden semantic outline, the GitHub Pages workflow, and the resume PDF.

---

## 2. Design direction

Light, neutral and quiet. Charcoal type on white with alternating slate-50 bands, one restrained sky-blue accent, and Inter throughout. Hierarchy comes from type and spacing, not from containers. Panels appear only where they group something: the hero summary, the education row, the resume block and the contact list. Bullets, timelines and hairline dividers carry the rest.

### 2.1 Colour tokens (all text pairs ≥ 4.5:1)

| Token | Hex | Use |
| :--- | :--- | :--- |
| `bg` | `#FFFFFF` | Page, panels |
| `bgBand` | `#F8FAFC` | Alternate section background |
| `tagFill` | `#F3F4F6` | Tags, nav hover |
| `border` | `#E5E7EB` | Dividers, panel outlines |
| `borderStrong` | `#D1D5DB` | Secondary buttons |
| `accentTint` | `#E0F2FE` / `#F0F9FF` | Status pill / icon tiles |
| `text` | `#111827` | Headings, values (17.7:1) |
| `text2` | `#4B5563` | Body copy (7.6:1) |
| `text3` | `#6B7280` | Meta, labels (4.8:1 on white, 4.6:1 on band) |
| `tagText` | `#374151` | Tag labels (9.4:1 on tag fill) |
| `accent` | `#0369A1` | Links, primary buttons, active nav (5.9:1, and white on it 5.9:1) |
| `accentHover` | `#075985` | Hover, pill text (7.6:1) |

No gradients, glows, or secondary accent colour. WhatsApp actions use neutral buttons, not WhatsApp green.

### 2.2 Typography — Inter (SIL Open Font License)

| Style | Size (desktop / mobile) | Weight | Line height | Use |
| :--- | :--- | :--- | :--- | :--- |
| Display | 64 / 38 | 700, −3% tracking | 1.05 | Name |
| H2 | 36 / 28 | 600, −2% | 1.2 | Section titles |
| H3 | 21–22 | 600 | 1.35 | Role, project title |
| Lead | 18 | 400 | 1.7 | Hero intro, About |
| Body | 16–17 | 400 | 1.65 | Bullets, descriptions |
| Small | 14 | 400 / 500 | 1.5 | Dates, locations, meta |
| Eyebrow | 13 | 600, caps, +8% | — | Section labels |
| Tag | 13–14 | 500 | 1.3 | Skill / tech tags |

Implementation bundles Inter Regular, Medium, SemiBold and Bold as Compose resources, subset to Latin to keep them small (target ≤ 120 KB per weight). No monospace font is used.

### 2.3 Spacing, shape, layout, motion

- **Spacing scale (dp):** 4, 8, 12, 16, 24, 32, 48, 64, 96. Section vertical padding is 96 on desktop and 64 on mobile.
- **Container:** 1120 dp max, with gutters of 32 (expanded), 24 (medium) and 20 (compact).
- **Breakpoints:** compact < 600, medium 600–1023 (nav collapses to a menu), expanded ≥ 1024.
- **Radius:** 6 for tags, 8 for buttons and icon tiles, 12 for panels.
- **Shadow:** one level, `0 1 2 rgba(17,24,39,0.05)`, on raised panels only (contact list).
- **Motion:**
  - 150 ms colour and border transitions on hover and focus.
  - About 450 ms eased scroll when navigating between sections.
  - No entrance or parallax effects.
  - If the browser reports `prefers-reduced-motion`, scrolling jumps instantly.

---

## 3. Page structure and section specifications

Order: Navigation → Home (hero) → About → Skills → Experience → Projects → Education → Resume → Contact → Footer.

### A. Navigation (sticky)
- **Left:** a `PRM` monogram (a charcoal tile with white letters) and **Pranith Raja Moses**. Clicking it scrolls to the top.
- **Expanded layout:** Home, About, Skills, Experience, Projects and Resume as text links, plus a filled **Contact** button.
- **Active section:** accent text and a 2 dp accent underline. Hover state: tag-fill background.
- **Medium and compact layouts:** a 44 dp menu button (icon, with an `Open/Close navigation menu` label) opens a full-width list with 48 dp rows and the Contact button last. Choosing an item closes the menu.
- **Active-section tracking:** the active item updates from the scroll position. A section is active once its top passes about 120 dp below the navbar.
- **Overlap:** the bar is fixed above the scroll area, so it never overlaps content. Section targets account for its height.

### B. Hero (Home)
- **Two-column layout:** text on the left, an "At a glance" panel on the right. The panel stacks below the text when narrower than 1024 dp.
- **Text:** the name (Display), then the title line *Android Software Engineer | Kotlin & Java | Real-Time Systems* with the pipes drawn as thin dividers. Next is your intro paragraph, verbatim, and a pin icon with **Riyadh, Saudi Arabia**.
- **Actions:**
  - **View my projects** (primary)
  - **Download resume** (secondary, download icon)
  - **Get in touch →** (text link to Contact)
- **At a glance:** current role, previous role, focus areas and education, each sourced from the factual profile. This replaces the metric badges.

### C. About (new)
- Eyebrow, then the H2 *Reliable Android software for real-time and enterprise systems*.
- **Left:** three short first-person paragraphs, built only from facts in FACTUAL_PROFILE.md and the resume (see the mockup for the exact copy).
- **Right:** a "Focus areas" list, with small accent squares as markers:
  - Android development
  - Kotlin and Java
  - Real-time networking (UDP, TCP/IP)
  - Application architecture
  - System and hardware integration
  - Enterprise applications
  - Cross-functional engineering

### D. Technical skills
- **Layout:** one row per category, with the category name on the left and compact tags on the right, separated by hairlines. There are no cards, percentage scores or bars.
- **Categories (8):** Programming languages, Android development, Architecture and design, Networking and communication, Backend and APIs, Databases, Testing, Development tools.
- **Source:** every tag comes from FACTUAL_PROFILE.md §3. The current 9 categories are merged into these 8, and nothing is added from outside the profile.

### E. Professional experience (timeline)
- **Left column:** dates, with a **Current** pill on the present role.
- **Right column:** a vertical rail with an accent ring at each entry. Each entry shows the role (H3), then company and location, then a domain line, 4 bullets and tech tags.
- **AVC Defense:** Software Engineer, December 2024 – Present.
- **Ascending Software:** Android Developer, April 2022 – November 2024.
- **Bullets:** the existing verified bullets, lightly tightened.

### F. Selected projects
- **Layout:** one row per project, separated by hairlines. Below 1024 dp the meta column stacks above the content.
  - **Left meta column:** number (`01`), category, organisation, period (where the resume gives one) and platform.
  - **Right column:**
    - title (H3) and a one-sentence description
    - **My role**: responsibilities
    - **Highlights**: verified outcomes, shown only where they exist
    - tech tags
- **Intro line:** states plainly that descriptions are public-safe and that screenshots and source are not published. No screenshots, links or new metrics are added.
- **Order:**
  1. Aircraft Arresting System – Tower Control
  2. Aircraft Arresting System – Workshop Monitoring
  3. Herdex
  4. Enterprise HRMS
  5. RAST-Cougar

### G. Education
- A single compact panel:
  - graduation-cap icon
  - **Bachelor of Engineering — Electronics and Communication Engineering**
  - Anna University – SCAD College of Engineering and Technology
  - Years 2018 – 2022 and Score 79.50% on the right
- Not in the navbar, following your nav list. It sits between Projects and Resume.

### H. Resume
- **Panel:** eyebrow, *Download my resume*, a one-line description, and file meta (`Pranith-Android-Engineer-Resume.pdf · PDF · 183 KB`).
- **Download resume (primary):** a real download through a temporary `<a href="./Pranith-Android-Engineer-Resume.pdf" download>`.
- **Open in new tab (secondary).**
- The existing PDF is used unchanged.

### I. Contact
- **Left:** eyebrow, *Get in touch*, "Open to Android and software engineering opportunities. Reach me by email, phone or WhatsApp." and "Based in Riyadh, Saudi Arabia (UTC+3)."
- **Right:** one raised panel with four rows (icon tile · label and value · actions):

| Row | Value | Actions |
| :--- | :--- | :--- |
| Email | pranithrajamoses@gmail.com | **Send email** (`mailto:`), **Copy** |
| Saudi Arabia | +966 50 278 7720 | **Call** (`tel:+966502787720`), **WhatsApp** (`https://wa.me/966502787720`)* |
| India | +91 93443 06632 | **Call** (`tel:+919344306632`), **WhatsApp** (`https://wa.me/919344306632`)* |
| GitHub | github.com/pranithrajamoses-dev | **View profile** (new tab) |

\* The User confirmed on 2026-12-02 that both numbers are registered with WhatsApp. A `wa.me` link opens a chat only while the number has a WhatsApp account; otherwise WhatsApp shows "this phone number isn't on WhatsApp". If a number stops using WhatsApp, set its `whatsAppUrl` to `null` in `PortfolioModels.kt`.

A **LinkedIn** row (and footer link) appears automatically when `PortfolioData.linkedInUrl` is set.

`tel:` and `mailto:` open in the same tab, and `wa.me` and GitHub open in a new tab with `noopener`. On desktops without a phone handler, **Call** may do nothing. The number stays visible and copyable as text.

### J. Footer
- **Top:** Pranith Raja Moses · Android Software Engineer · Riyadh, Saudi Arabia, with email and GitHub links on the right.
- **Bottom:** "© {current year} Pranith Raja Moses". The year comes from the browser clock at runtime. Next to it: "Built with Kotlin and Compose Multiplatform".

---

## 4. Interaction and accessibility
- **Touch targets:** at least 44 dp (48 dp in the mobile menu).
- **Buttons:** a visible hover state for every button and link, and a 2 dp accent focus ring (3 dp offset) on keyboard focus.
- **Keyboard:** Tab moves through nav, buttons and links in reading order, and Enter/Space activates them. If Compose's default `clickable` key handling is insufficient on Wasm, add key handlers explicitly.
- **Semantics:** headings marked as headings, and icon-only buttons given content descriptions.
- **Screen readers:** Compose canvas rendering exposes limited semantics to assistive technology. The hidden HTML outline in `index.html` stays the accessible text version and is updated to match the new content, including About, Education and Contact phone numbers.
- **Reduced motion:** respected for section scrolling.

---

## 5. Implementation plan (after approval)

| Area | Change |
| :--- | :--- |
| `theme/` | Light tokens in `Color.kt`; `lightColorScheme` in `Theme.kt`; new `Type.kt` (Inter `FontFamily`, type scale); `Spacing.kt` updated with radii and breakpoints |
| `composeResources/font/` | Inter 400/500/600/700, Latin subset, plus `OFL.txt` |
| `model/PortfolioModels.kt` | New nav list (7 items); about copy and focus areas; 8 skill categories; experience with `current` flag; projects gain `organization`, `period`, `platform`, `responsibilities`, `highlights`; `Education`; `ContactChannel` list (email, two phones with optional WhatsApp URL, GitHub). `metrics` removed |
| `components/` | `Navbar` (active state, menu); `Buttons` (primary / secondary / text, hover + focus); `Tag`; `SectionHeader`; `Icons` (stroke `ImageVector`s, no icon library); `ContactRow` |
| `sections/` | `HeroSection`, `AboutSection` (new), `SkillsSection`, `ExperienceSection`, `ProjectsSection`, `EducationSection` (new), `ResumeSection` and `ContactSection` (split from `ResumeContactSection`), `FooterSection` |
| `App.kt` | Three breakpoints, section offset map, active-section tracking, reduced-motion-aware scroll |
| `util/Platform*.kt` | `openUrl` treats `tel:` like `mailto:`; add `downloadFile`, `copyToClipboard`, `currentYear`, `prefersReducedMotion` (JS interop, no new dependency) |
| `index.html` | Loader and WasmGC fallback restyled to the light palette; `theme-color`; fallback and semantic outline gain About, Education and phone/WhatsApp links; meta description unchanged |
| Tests | Update the nav and count assertions. Add tests for: contact URL formats (`tel:+…`, `wa.me/` digits only), no percentage/progress wording, and the existing forbidden-phrase guard |
| Docs | FACTUAL_PROFILE phone status → published with User consent (2026-12-02); v1 spec marked superseded; handover file map updated |

- **Dependencies:** no new Gradle dependencies. The only new assets are the Inter font files.
- **Wasm payload:** about +0.3–0.5 MB for fonts, on top of roughly 10 MB today.

**Implementation notes (2026-12-02):**
- The four Inter weights are subset to Latin with fontTools: about 54 KB each, 216 KB in total. The OFL licence ships as `composeResources/files/licenses/Inter-OFL.txt`, since Compose's `font/` folder accepts only font files.
- The fonts load through `getFontResourceBytes` before the first frame (`theme/Fonts.kt`, with the `actual` in `wasmJsMain`). The HTML loader stays up until they are ready, so text never flashes in a fallback font. After a 6-second timeout the app falls back to the platform sans-serif.
- The app's own `.wasm` file grew from about 1.8 MB to 2.2 MB, which comes from the resources runtime and the new UI code. With the fonts, the total payload grew by about 0.65 MB.
- Focus rings follow CSS `:focus-visible` behaviour: they appear after keyboard navigation and hide when the pointer is used.
- The contact intro reads "Reach me by email, phone or WhatsApp." now that WhatsApp is confirmed for both numbers.

**Verification before release:**
- unit tests and a production build on JDK 21
- local review at 1440, 1024, 768, 390 and 360 widths
- link checks (`tel:`, `wa.me`, `mailto:`, GitHub, PDF download)
- push to `main`, then confirm the GitHub Actions deployment and the live site

---

## 6. Content changes versus the current site

- **Contact:** phone numbers added. You authorized them for publication in the redesign brief (2026-12-02).
- **Ascending Software role:** "Mobile App Developer / Android Developer" becomes **Android Developer**, per the brief. The resume PDF keeps the longer title.
- **Institution:** shown in full as *SCAD College of Engineering and Technology*. Years shown as 2018–2022, as on the resume.
- **Project periods** added from the resume: aircraft arresting-system suites May 2025 – Present; RAST-Cougar Dec 2024 – Feb 2025.
- **Defense naming generalized:** the customer and equipment designations are no longer named on the site. Projects are titled *Aircraft Arresting System – Tower Control* and *Aircraft Arresting System – Workshop Monitoring*, and the copy refers to "aircraft arresting systems". A unit test guards against the old names.
- **Backend and APIs category:** adds Firebase Authentication, Cloud Firestore, Flask and AWS (basics) from FACTUAL_PROFILE.md §3 (confirmed by the User).
- **Hero badges removed.** The sub-100 ms latency figure is kept as a project highlight.
- **About copy** is new and built from verified facts. "Cross-functional engineering" comes from your brief.

## 7. Decisions (resolved 2026-12-02)
1. **WhatsApp:** both numbers are registered with WhatsApp, so both rows show a WhatsApp action.
2. **Defense naming:** generalized on the site to "aircraft arresting systems". The customer and equipment designations are not shown.
3. **Extra backend skills:** included (Firebase Authentication, Cloud Firestore, Flask, AWS basics).
4. **LinkedIn:** wanted. The site shows it as soon as the profile URL is added to `PortfolioData.linkedInUrl`.
5. **Approval:** design direction approved without changes.
