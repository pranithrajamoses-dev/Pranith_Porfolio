---
name: security-confidentiality
description: >-
  Enforce defense-project confidentiality, proprietary data masking, secret hygiene, and secure dependency management. Use when vetting content and code.
---

# Security and Confidentiality Skill

## Overview
As an engineer with background in real-time defense or proprietary systems, maintaining strict information security and confidentiality is an absolute requirement.

## Rules & Checklists
1. **Confidential Project Masking**:
   - Replace internal project names, defense agency codenames, or proprietary protocol names with generalized industry terminology (e.g., "Defense Communication Subsystem" -> "Tactical Real-Time Mesh Protocol").
   - Never reveal classified throughput figures, hardware cryptographic keys, or operational frequencies.
2. **Credential & Secret Protection**:
   - NEVER commit API keys, GitHub Personal Access Tokens (PATs), SSH private keys, or passwords.
   - Employ `.gitignore` to prevent accidental inclusion of sensitive files.
3. **Zero Third-Party Tracking**:
   - Zero invasive analytics, telemetry, or third-party cookies.
   - Keep the portfolio 100% self-contained and privacy-compliant.
