---
name: git-github-workflows
description: >-
  Manage Git version control, branching conventions, atomic commits, pull requests, and repository maintenance. Use when executing version control workflows.
---

# Git and GitHub Workflows Skill

## Overview
This skill governs Git repository management, version control conventions, and GitHub collaboration best practices for the portfolio project.

## Conventions
1. **Branching Strategy**:
   - `main`: Production-ready branch deployed to GitHub Pages.
   - `develop` or feature branches: `feature/<phase-name>`, `docs/<topic>`, `fix/<issue-name>`.
2. **Commit Message Format (Conventional Commits)**:
   - `feat(ui): add responsive project cards in commonMain`
   - `docs(adr): document wasm vs js compatibility strategy`
   - `fix(wasm): configure correct base path in index.html for gh-pages`
   - `chore(deps): update compose-multiplatform to 1.7.1`
3. **Clean History**:
   - Rebase or squashed merge on feature branches.
   - Zero committed secrets, environment variables, or build artifacts (`build/`, `.gradle/`).
