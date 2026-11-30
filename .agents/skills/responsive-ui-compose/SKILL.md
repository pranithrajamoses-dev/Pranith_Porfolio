---
name: responsive-ui-compose
description: >-
  Build adaptive and responsive UI layouts in Compose Multiplatform using BoxWithConstraints, WindowSizeClass, and adaptive breakpoint systems. Use when handling multi-device layouts.
---

# Responsive UI Development in Compose Multiplatform

## Overview
Compose Multiplatform web applications run on diverse viewports ranging from mobile phones (375px) to 4K desktop monitors. This skill details responsive layout patterns in Compose.

## Breakpoint Architecture
```kotlin
enum class WindowSizeClass { Compact, Medium, Expanded }

@Composable
fun rememberWindowSizeClass(): WindowSizeClass {
    // Computes window width and returns Compact (<600dp), Medium (600-840dp), Expanded (>840dp)
}
```

## Responsive Layout Patterns
1. **Adaptive Navigation**:
   - Compact (< 600dp): TopAppBar with Hamburger Menu and Modal Navigation Drawer / Bottom Sheet.
   - Expanded (>= 840dp): Horizontal Navbar with inline navigation links and CTA buttons.
2. **Grid / Flow Adaptations**:
   - Hero Section: Stack vertically on Compact; two-column row on Expanded.
   - Project Cards: 1 column on Compact, 2 columns on Medium, 3 columns on Expanded.
   - Skills Matrix: FlowRow with auto-wrapping chips.
3. **Container Constraints**:
   - Limit max content width on desktop to `1200.dp` with horizontal centering (`Modifier.fillMaxWidth().wrapContentWidth(Alignment.CenterHorizontally)`).
   - Ensure minimum touch target size of `48.dp` on mobile screens.
