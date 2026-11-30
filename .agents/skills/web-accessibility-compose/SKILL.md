---
name: web-accessibility-compose
description: >-
  Implement accessibility standards (WCAG 2.1 AA) in Compose Multiplatform web applications. Use when configuring semantics, ARIA roles, contrast ratios, and keyboard navigation.
---

# Web Accessibility in Compose Multiplatform

## Overview
Compose Multiplatform for Web uses canvas rendering, which presents unique accessibility challenges. This skill outlines how to achieve WCAG 2.1 AA compliance in Compose Web.

## Accessibility Strategies
1. **Compose Semantics**:
   - Apply `Modifier.semantics { contentDescription = "..." }` on all interactive and non-text elements.
   - Mark headings with `Modifier.semantics { heading() }`.
   - Ensure custom clickable elements use `Modifier.clickable(role = Role.Button, onClickLabel = "...")`.
2. **Keyboard Navigation & Focus Management**:
   - Ensure all interactive elements can be focused via the Tab key (`Modifier.focusable()`).
   - Provide clear visible focus indicators (rings/borders) on focused composables.
3. **Color Contrast (WCAG AA)**:
   - Body text: Minimum 4.5:1 contrast against background.
   - Large text / Headings: Minimum 3:1 contrast against background.
   - Interactive icons and button borders: Minimum 3:1 contrast.
4. **HTML Semantic Fallback**:
   - Maintain an accessible HTML DOM outline inside `index.html` beneath the canvas container for screen readers that do not yet fully interface with experimental Skiko canvas accessibility trees.
