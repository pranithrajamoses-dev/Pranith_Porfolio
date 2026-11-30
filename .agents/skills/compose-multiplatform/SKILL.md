---
name: compose-multiplatform
description: >-
  Develop UI with JetBrains Compose Multiplatform across shared codebases. Use when building declarative UI, design tokens, Material 3 themes, and composables for web delivery.
---

# Compose Multiplatform Development Skill

## Overview
This skill governs the construction of declarative, reactive user interfaces using JetBrains Compose Multiplatform (CMP) running on web targets via Skiko canvas rendering.

## Component Architecture
1. **Theme and Design System**:
   - Define a unified theme provider: `PortfolioTheme(darkTheme: Boolean = true, content: @Composable () -> Unit)`.
   - Maintain centralized color palettes, typography styles, spacing tokens (`Spacing.xs`, `Spacing.md`, etc.), and surface elevations.
   - Dark-mode first: professional engineering aesthetic tailored for modern tech recruiters.
2. **Component Granularity**:
   - Atomic composables: `TechBadge`, `PrimaryButton`, `OutlineButton`, `ProjectCard`, `SectionHeader`, `MetricsBadge`, `IconLink`.
   - Structural sections: `HeroSection`, `AboutSection`, `ExperienceSection`, `ProjectsSection`, `SkillsMatrixSection`, `ResumeSection`, `ContactFooter`.
3. **State Management**:
   - Unidirectional Data Flow (UDF).
   - Stateless composables accepting UI state and emitting events/lambdas.
   - Shared ViewModel or StateHolder pattern in `commonMain`.
4. **Skiko Canvas Considerations**:
   - Compose Multiplatform for Web draws UI elements onto an HTML `<canvas>` element via Skia/Skiko.
   - Micro-interactions (hover states, ripple effects, pointer cursors) must be implemented using standard Compose modifiers (`Modifier.hoverable`, `Modifier.pointerHoverIcon`, `Modifier.clickable`).
