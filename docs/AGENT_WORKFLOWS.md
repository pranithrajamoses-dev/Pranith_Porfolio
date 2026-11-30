# Agent Workflows & Collaboration Protocol

This document outlines the operational workflows, communication patterns, phase transition gates, and artifact handoffs among the six specialized agents.

---

## 1. Interaction Model
The multi-agent team operates on a **Hierarchical Orchestration Model**:
- **Agent 0 (Orchestrator)** acts as the central hub. All phase assignments, cross-agent handoffs, and external communications with the User pass through Agent 0.
- Specialized agents (Agents 1-5) focus strictly on their domain deliverables.
- To prevent file write collisions and cognitive drift, only one specialized agent executes primary writes in any given phase.

```mermaid
flowchart TD
    User([User / Engineering Lead]) <--> Agent0[Agent 0: Project Manager & Orchestrator]
    
    subgraph Core Team
        Agent0 -->|Phase 1 & 2 Task| Agent1[Agent 1: Profile & Content Specialist]
        Agent0 -->|Phase 3 Task| Agent2[Agent 2: UI/UX Designer]
        Agent0 -->|Phase 5 Task| Agent3[Agent 3: Senior KMP Developer]
        Agent0 -->|Phase 6 Task| Agent4[Agent 4: QA Engineer]
        Agent0 -->|Phase 7 Task| Agent5[Agent 5: DevOps & Deployment]
    end

    Agent1 -.->|Content Specs| Agent0
    Agent2 -.->|Design Specs| Agent0
    Agent0 ==>|Phase 4 Approval Gate| User
    User ==>|Sign-off Granted| Agent0
    Agent3 -.->|Build Artifacts| Agent0
    Agent4 -.->|Test Report| Agent0
    Agent5 -.->|Production URL| Agent0
```

---

## 2. Phase-by-Phase Execution Flow

### Phase 1: Profile Research & Requirements
- **Initiator**: Agent 0 delegates resume parsing to Agent 1.
- **Action**: Agent 1 analyzes resume/LinkedIn, runs `resume-analysis` skill, and drafts verified facts.
- **Handoff**: Agent 1 produces `docs/content/FACTUAL_PROFILE.md` and submits to Agent 0.
- **Exit Criteria**: All roles, dates, stacks, and defense boundaries verified.

### Phase 2: Personal Branding & Content Strategy
- **Initiator**: Agent 0 assigns content strategy to Agent 1.
- **Action**: Agent 1 runs `personal-branding` and `seo-web-metadata` skills to draft executive summary, project case studies, and SEO copy.
- **Handoff**: Agent 1 delivers `docs/content/COPYWRITING_SPECS.md`.
- **Exit Criteria**: Factual, quantified, engaging copy ready for design integration.

### Phase 3: UI/UX Design
- **Initiator**: Agent 0 hands copy specs to Agent 2.
- **Action**: Agent 2 runs `portfolio-ui-ux-design` and `responsive-ui-compose` skills. Produces wireframes, color palette tokens, typography rules, and Compose component blueprints.
- **Handoff**: Agent 2 delivers `docs/design/DESIGN_SPECIFICATION.md`.
- **Exit Criteria**: Complete desktop, tablet, and mobile wireframes and interaction specs ready.

### Phase 4: Design Review & Approval (MANDATORY GATE)
- **Initiator**: Agent 0 presents `DESIGN_SPECIFICATION.md` to the User.
- **Action**: Interactive review. User evaluates aesthetics, layout, and component specs.
- **Strict Rule**: No coding permitted.
- **Exit Criteria**: Explicit User approval documented in `docs/PROJECT_TASKS.md`.

### Phase 5: Kotlin Multiplatform Development
- **Initiator**: Upon User approval, Agent 0 delegates development to Agent 3.
- **Action**: Agent 3 configures Gradle Kotlin DSL, sets up `composeApp`, implements components in `commonMain`, and binds Kotlin/Wasm in `wasmJsMain`.
- **Handoff**: Agent 3 commits clean codebase and triggers local production build.
- **Exit Criteria**: Clean compilation with `./gradlew wasmJsBrowserDistribution`.

### Phase 6: QA and Browser Compatibility
- **Initiator**: Agent 0 assigns test verification to Agent 4.
- **Action**: Agent 4 runs `browser-compatibility-testing`, `web-accessibility-compose`, and `kotlin-testing` skills. Verifies Chrome, Firefox, Safari, Edge, mobile responsiveness, links, and resume download.
- **Handoff**: Agent 4 delivers `docs/testing/QA_TEST_REPORT.md`.
- **Exit Criteria**: Zero blocker/high defects.

### Phase 7: GitHub Integration & Deployment
- **Initiator**: Agent 0 assigns deployment pipeline to Agent 5.
- **Action**: Agent 5 runs `github-actions-ci` and `github-pages-deployment` skills. Configures `.github/workflows/deploy.yml` and pushes to GitHub repository.
- **Handoff**: Agent 5 delivers deployment logs and live GitHub Pages link.
- **Exit Criteria**: GitHub Actions workflow completes green; site live on GitHub Pages.

### Phase 8: Final Production Verification
- **Initiator**: Agent 0 coordinates final verification with Agent 4 and User.
- **Action**: Live production URL verification, asset loading speed check, and final handover.
- **Exit Criteria**: User signs off on live website.

---

## 3. Conflict Resolution Protocol
1. **Scope Conflict**: If an agent requests features beyond the zero-budget static portfolio scope, Agent 0 rejects the request.
2. **Design vs Code Conflict**: If Agent 3 encounters a Compose Multiplatform limitation implementing Agent 2's design, Agent 3 submits an architectural note to Agent 0. Agent 0 facilitates an adjustment between Agent 2 and Agent 3 without unilateral design deviation.
3. **Compatibility Conflict**: If Kotlin/Wasm encounters browser-breaking bugs, Agent 0 triggers the fallback strategy documented in `docs/WEB_COMPATIBILITY.md`.
