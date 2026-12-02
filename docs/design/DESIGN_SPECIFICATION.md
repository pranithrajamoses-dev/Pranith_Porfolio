# Comprehensive UI/UX Design Specification & Wireframes

> **Superseded (2026-12-02):** this is the v1 dark-theme design. The live site follows [DESIGN_SPECIFICATION_V2.md](DESIGN_SPECIFICATION_V2.md). This file is kept for history only. Some project names below are no longer used on the site.

This document defines the complete visual identity, design tokens, typography, component blueprints, interaction specifications, and multi-viewport wireframes for the **Kotlin Multiplatform Personal Portfolio** of **Pranith Raja Moses**.

---

## 1. Visual Identity & Design Philosophy
- **Aesthetic**: Technical, minimalist, modern, refined. Tailored specifically for senior engineering leadership, hiring managers, and technical recruiters at Tier-1 technology companies.
- **Tone**: High-contrast, tactile, deterministic, and clean. Emphasizes hardware reliability and low-latency performance through sharp borders, subtle glow accents, and monospace telemetry badges.
- **Anti-Patterns Strictly Avoided**:
  - No generic template bloat, cartoon vectors, or unrelated illustrations.
  - No disruptive parallax scrolling or sluggish animations.
  - No fake skill percentage bars or star ratings.
  - No non-functional message forms.

---

## 2. Design System & Design Tokens

### A. Color Palette (Dark-Mode Primary, Light-Mode Compatible)

#### Dark Theme (Default)
| Token Name | Hex Code | Purpose & Application | Contrast Ratio (vs Background) |
| :--- | :--- | :--- | :--- |
| `color-bg-base` | `#0A0E17` | Canvas root background (Deep Slate Blue) | Background |
| `color-bg-surface` | `#111827` | Card and section surfaces (Zinc Surface) | 1.2:1 (Subtle elevation) |
| `color-bg-elevated` | `#1F2937` | Hovered cards, modal drawers, popovers | 2.1:1 |
| `color-border-subtle`| `#1E293B` | Structural container dividers, card outlines | 1.8:1 |
| `color-border-active`| `#334155` | Focused buttons, active card borders | 3.2:1 |
| `color-brand-primary`| `#06B6D4` | Cyan accent: primary CTAs, active pills, links | 7.8:1 (WCAG AAA) |
| `color-brand-secondary`|`#10B981` | Emerald accent: latency metrics, verified badges | 8.2:1 (WCAG AAA) |
| `color-text-primary` | `#F8FAFC` | Primary headings, candidate name, card titles | 15.4:1 (WCAG AAA) |
| `color-text-secondary`|`#94A3B8` | Body paragraphs, meta notes, descriptions | 7.6:1 (WCAG AAA) |
| `color-text-muted` | `#64748B` | Footnotes, timestamps, inactive borders | 4.8:1 (WCAG AA) |

#### Light Theme (Auxiliary)
| Token Name | Hex Code | Purpose |
| :--- | :--- | :--- |
| `color-bg-base` | `#F8FAFC` | Clean bright slate background |
| `color-bg-surface` | `#FFFFFF` | Pure white card surfaces |
| `color-border-subtle`| `#E2E8F0` | Subtle gray container borders |
| `color-brand-primary`| `#0284C7` | Deep cyan brand accent |
| `color-text-primary` | `#0F172A` | Deep charcoal primary typography |
| `color-text-secondary`|`#475569` | Muted slate body copy |

---

### B. Typography Scale & Hierarchy
- **Primary Font Family (UI & Body)**: `Inter`, `-apple-system`, `BlinkMacSystemFont`, `sans-serif`
- **Monospace Font Family (Badges, Metrics, Code)**: `JetBrains Mono`, `ui-monospace`, `monospace`

| Style Name | Size (dp / px) | Weight | Line Height | Usage |
| :--- | :--- | :--- | :--- | :--- |
| **Display H1** | 44dp / 36dp (mobile) | Bold (700) | 1.15 | Candidate Name (`Pranith Raja Moses`) |
| **Headline H2**| 24dp / 20dp (mobile) | SemiBold (600) | 1.25 | Professional Title & Role Headline |
| **Section H3** | 28dp / 22dp (mobile) | Bold (700) | 1.3 | Major Section Headings (`Featured Projects`) |
| **Card Title** | 20dp | SemiBold (600) | 1.35 | Project Titles, Company Names |
| **Eyebrow Tag** | 12dp | Medium (500) | 1.0 | Uppercase section prefixes (`SELECTED WORKS`) |
| **Body Large** | 16dp | Regular (400) | 1.6 | Hero narrative, About Me paragraphs |
| **Body Medium**| 14dp | Regular (400) | 1.5 | Experience bullet points, card descriptions |
| **Mono Badge** | 12dp | SemiBold (600) | 1.0 | Tech chips, latency metrics (`<100ms`, `UDP`) |

---

### C. Spacing, Elevation & Corner Radii
- **Base Grid Unit**: 4dp / 8dp system.
  - `Spacing.xxs` = 4dp
  - `Spacing.xs` = 8dp
  - `Spacing.sm` = 12dp
  - `Spacing.md` = 16dp
  - `Spacing.lg` = 24dp
  - `Spacing.xl` = 32dp
  - `Spacing.xxl` = 48dp
  - `Spacing.section` = 80dp (desktop) / 56dp (mobile)
- **Corner Radii**:
  - Small (Chips, Badges): `6dp`
  - Medium (Buttons, Inputs): `10dp`
  - Large (Project Cards, Dialogs): `16dp`
- **Max Content Container Width**: `1140dp` (centered horizontally on ultrawide viewports).

---

## 3. Component Blueprints

```text
+---------------------------------------------------------------------------------------+
|  [PRM]  Pranith Raja Moses         About  Skills  Experience  Projects  Resume  Contact  [Get in Touch] |
+---------------------------------------------------------------------------------------+
|                                                                                       |
|   [📍 Riyadh, Saudi Arabia]                                                           |
|   PRANITH RAJA MOSES                                                                  |
|   Android Software Engineer | Kotlin & Java | Real-Time Systems                       |
|                                                                                       |
|   "Specialized in architecting high-reliability Android applications, real-time UDP/  |
|    TCP networking systems, and mission-critical hardware communications..."           |
|                                                                                       |
|   [ View Projects ]   [ Download Resume (PDF) ]   [ Contact Me ]                      |
|                                                                                       |
|   Verified: [ GitHub ]   [ LinkedIn (Pending) ]   [ pranithrajamoses@gmail.com ]      |
+---------------------------------------------------------------------------------------+
```

### 1. Typographic Monogram & Header
- **Monogram Icon**: Stylized rounded square badge with gradient border containing `PRM` in bold monospace.
- **Navbar Layout**:
  - Sticky glassmorphic bar (`backdrop-filter: blur(12px)` with semi-transparent `#0A0E17DD` background).
  - Horizontal menu on Desktop; sleek sliding drawer on Mobile with hamburger toggle.

### 2. Metric / Impact Badges
- Emphasizes the candidate's real-time hardware telemetry experience:
  - `⚡ <100ms Latency`: Highlighted with emerald pulse border.
  - `🛡️ RSAF Defense Telemetry`: Highlighting mission-critical stability.
  - `📡 Fiber & RF Communication`: Highlighting systems integration breadth.

### 3. Project Cards (Composable Blueprint)
- **Top Bar**: Category Badge (e.g. `DEFENSE TELEMETRY`) on left; Verified Metric (e.g. `<100ms UDP`) on right.
- **Middle**: Prominent Project Title (`RSAF – Arresting Gear Tower Control System`), followed by 2-3 concise, quantified architectural bullet points.
- **Bottom**: FlowRow of rounded technology chips (`Kotlin`, `UDP Networking`, `Real-Time Systems`, `NVR Integration`).
- **Interactive States**: Hover elevates card by 4dp, brightens border from `#1E293B` to `#06B6D4`, and changes cursor to pointer.

### 4. Technical Skills Matrix
- Divided into 9 clean domain cards arranged in a responsive grid.
- Each card has an icon, domain title, and auto-wrapping pill tags with subtle border outlines.

### 5. Experience Timeline
- Vertical glowing line connecting company nodes:
  - **Node 1**: `AVC Defense` (Dec 2024 – Present) • `Software Engineer` (Riyadh, Saudi Arabia).
  - **Node 2**: `Ascending Software` (Apr 2022 – Nov 2024) • `Mobile App Developer` (Tamil Nadu, India).
  - Expandable / formatted bullet list of verified achievements and technical stacks.

### 6. Download Resume & Contact Cards
- **Download Resume Section**: Centered card with document icon, file size (`~180 KB`), format (`PDF`), and prominent primary button.
- **Contact Channels**: 3 high-contrast direct action cards:
  - Card 1: `Email` (`pranithrajamoses@gmail.com` with one-click mailto trigger).
  - Card 2: `GitHub` (`github.com/pranithrajamoses-dev` opening in new tab).
  - Card 3: `Location` (`Riyadh, Saudi Arabia • Available for Relocation & Remote`).

---

## 4. Multi-Device Wireframes

### A. Desktop Wireframe (Viewport >= 1024px)
```text
========================================================================================
[Sticky Header: Monogram PRM | Nav: About, Skills, Experience, Projects, Resume, Contact | CTA]
========================================================================================
                                      HERO SECTION
             [📍 Riyadh, SA] 
             PRANITH RAJA MOSES
             Android Software Engineer | Kotlin & Java | Real-Time Systems
             [Brief Executive Pitch on Android Internals & Sub-100ms UDP Telemetry]
             [ View Projects ]   [ Download Resume ]   [ Contact ]
             Metrics Bar: [3+ Years Experience] [Sub-100ms Telemetry] [Defense-Grade Systems]
----------------------------------------------------------------------------------------
                                    ABOUT ME SECTION
  [Left: Systems Engineering Philosophy]         [Right: Core Competency Highlights]
  - Anna University ECE Background               - Low-Latency UDP/TCP Sockets
  - RSAF Runway Systems Engineering              - Modern Jetpack Compose UI
  - Hardware & Media Protocols                   - Mission-Critical Fault Isolation
----------------------------------------------------------------------------------------
                                 TECHNICAL SKILLS (9 Grid)
  [ Programming ]    [ Android Dev ]     [ Architecture ]
  [ Concurrency ]    [ Networking ]      [ Real-Time & Media ]
  [ Databases ]      [ Testing & QA ]    [ Tools & CI/CD ]
----------------------------------------------------------------------------------------
                             PROFESSIONAL EXPERIENCE TIMELINE
  (o) AVC Defense (12/2024 - Present) - Software Engineer | Riyadh, Saudi Arabia
      • RSAF Arresting Gear Tower Control & Workshop Monitoring
      • Sub-100ms UDP hardware telemetry, live video streaming & NVR recording
  
  (o) Ascending Software (04/2022 - 11/2024) - Mobile App Developer | Tamil Nadu, India
      • Herdex Livestock Tracking (RFID Integration & REST sync)
      • Enterprise HRMS software development with Kotlin Coroutines & MVVM
----------------------------------------------------------------------------------------
                                   FEATURED PROJECTS
  +-----------------------------------+   +-----------------------------------+
  | RSAF Tower Control System (Android)|   | RSAF Workshop Monitoring (Android)|
  | • Sub-100ms BAK-14/15 Telemetry   |   | • Fiber & RF Communication Links  |
  | • Live Video Streaming & NVR      |   | • Fault Status Classification     |
  | [Kotlin] [UDP] [Real-Time] [NVR]  |   | [Kotlin] [UDP] [RF] [Diagnostics] |
  +-----------------------------------+   +-----------------------------------+
  +-----------------------------------+   +-----------------------------------+
  | Herdex Livestock Platform (Android)|  | Enterprise HRMS Software (Android)|
  | • RFID Scanning & REST API Sync   |   | • MVVM & Clean Architecture       |
  | • Local Room Database Storage     |   | • Attendance & Personnel Workflows|
  | [Kotlin] [RFID] [REST] [Room]     |   | [Kotlin] [Jetpack] [Retrofit]     |
  +-----------------------------------+   +-----------------------------------+
  +---------------------------------------------------------------------------+
  | RAST-Cougar: RAST BDS Control Software (Desktop C++ / Qt)                  |
  | • Desktop Multimedia Control • Real-Time UDP Socket Hardware Coordination |
  +---------------------------------------------------------------------------+
----------------------------------------------------------------------------------------
                              RESUME & VERIFIED CREDENTIALS
  [ Document Icon: Pranith-Android-Engineer-Resume.pdf • Anna University B.E. ECE ]
  [ 📄 Download Public-Safe PDF Resume ]
----------------------------------------------------------------------------------------
                                  CONTACT & INQUIRIES
  [ ✉️ pranithrajamoses@gmail.com ]   [ 💻 github.com/pranithrajamoses-dev ]   [ 📍 Riyadh, SA ]
========================================================================================
[Footer: © 2026 Pranith Raja Moses • Built with Kotlin Multiplatform • GitHub Pages]
========================================================================================
```

### B. Tablet Wireframe (Viewport 768px - 1023px)
- Max width constrained to `720dp` with 24dp lateral margins.
- Sticky navbar with compact navigation links.
- 2-column project cards grid.
- Skills matrix reflows into 2-column cards.
- Timeline maintains clean vertical alignment.

### C. Mobile Wireframe (Viewport 375px - 767px)
- Compact single-column vertical flow with 16dp margins.
- TopAppBar features `PRM` logo and Hamburger menu button that toggles an animated full-screen or sliding navigation drawer.
- Hero headline wraps gracefully; CTA buttons stack vertically with full width and minimum `48dp` touch height.
- Project cards and Skills cards stack in a single column with full touch targets.
- Zero horizontal scrolling or clipped text.

---

## 5. Subtle Animations & Micro-Interactions
1. **Initial Wasm Splash Screen**:
   - Inlined inside `index.html` (zero delay). Displays a glowing cyan progress circle and "Loading Portfolio..." text.
   - Smoothly fades out (opacity: `1.0 -> 0.0` over 300ms) once `CanvasBasedWindow` renders its first frame.
2. **Project Card Hover**:
   - Subtle vertical elevation (`translateY(-4dp)`), border brightness transition, and pointer cursor icon.
3. **Smooth Scroll**:
   - Navigation links trigger smooth animated canvas scrolling to section anchors.
4. **Button Clicks**:
   - Ripple effect and micro-scale depression (`scale(0.98)`).
