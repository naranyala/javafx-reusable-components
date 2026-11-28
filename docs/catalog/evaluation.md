# Evaluating Libraries and Build-vs-Buy Decisions

> A repeatable way to decide whether to adopt a JavaFX library, build a component, or wrap someone else's work. The goal is not to find the “best” library in the abstract — it is to find the least risky fit for *your* product, team, and distribution model.

---

## 1. The decision tree

```
Is the component core to your product's differentiation?
├─ Yes → Build it (or wrap a library behind your own API).
└─ No → Continue.

Is it commodity with a mature, maintained library?
├─ Yes → Adopt it, but isolate it behind an adapter.
└─ No → Continue.

Is it a small composition of built-ins (< ~300 lines, no deep domain knowledge)?
├─ Yes → Build it in-house.
└─ No → Continue.

Is it a deep domain (PDF, calendars, text layout, maps, Gantt, media, browser)?
├─ Yes → Adopt a specialist library; do not rebuild the domain.
└─ No → Build a prototype, timebox it, then decide.
```

**The 80/20 rule:** adopt for *hard* problems (text layout, PDF, calendars, maps), build for *product* problems (workflows, data grids, domain editors), and wrap everything so the library does not leak into your public API.

---

## 2. Weighted scorecard

Score each candidate 1–5. Adjust weights to your context.

| Criterion | Weight | What “5” looks like | What “1” looks like |
|---|---:|---|---|
| **License fit** | 20% | Apache/MIT/BSD; compatible with your distribution | GPL/AGPL/commercial with unclear terms |
| **Maintenance** | 20% | Releases within 12 months; responsive issues; CI green | No release in 3+ years; abandoned |
| **JavaFX compatibility** | 15% | Explicitly supports your JavaFX/JDK; tested in CI | Built for JavaFX 8; uses internal APIs |
| **API quality** | 10% | Properties, bindings, builders, no required subclassing | Static singletons, blocking calls, global state |
| **Theming/CSS** | 10% | Style classes, looked-up colors, CSS metadata | Hard-coded colors/fonts |
| **Accessibility** | 10% | Roles, keyboard, focus, screen-reader tested | Mouse-only, no roles |
| **Performance** | 5% | Virtualized, lazy, no leaks | Creates nodes per row, leaks listeners |
| **Packaging** | 5% | JPMS, jlink/jpackage, native-image notes | Classpath hacks, split packages |
| **Documentation** | 5% | Javadoc, samples, migration guides | “Read the source” |

**Interpretation:**

- **≥ 4.0:** strong candidate.
- **3.0–3.9:** acceptable with a wrapper and a migration plan.
- **< 3.0:** build or find another option.

---

## 3. Compatibility matrix

`✓` supported · `△` likely works, test · `✗` not supported · `?` unknown

| Library | JFX 8 | JFX 11 | JFX 17 | JFX 21 | JFX 25 | JFX 27 | JPMS | Notes |
|---|:--:|:--:|:--:|:--:|:--:|:--:|:--:|---|
| ControlsFX 11.2.2 | ✗ | ✓ | △ | △ | △ | △ | ✓ | Test on 25/27; some visual drift |
| GemsFX 4.17.0 | ✗ | ✓ | ✓ | ✓ | △ | △ | ✓ | Library targets Java 11/JavaFX 17 |
| MaterialFX 11.17.0 | ✗ | ✓ | △ | △ | △ | △ | ✓ | 21.x alpha for newer |
| AtlantaFX 3.0.0 | ✗ | ✗ | ✗ | ✗ | ✓ | ✓ | ✓ | 3.x requires Java 25/JavaFX 27 |
| CalendarFX 12.2.0 | ✗ | ✗ | ✗ | ✓ | ✓ | ✓ | ✓ | Requires Java 21/JavaFX 23+ |
| FormsFX 11.6.0 | ✗ | ✓ | △ | △ | △ | △ | ✓ | Older API |
| ValidatorFX 1.0.0 | ✗ | ✓ | ✓ | ✓ | △ | △ | ✓ | Small, stable API |
| PreferencesFX 11.19.0 | ✗ | ✓ | △ | △ | △ | △ | ✓ | Test styling |
| RichTextFX 0.11.5 | ✗ | ✓ | ✓ | ✓ | △ | △ | ✓ | Test WebView-free paths |
| Ikonli 12.4.0 | ✗ | ✓ | ✓ | ✓ | ✓ | △ | ✓ | Icon packs independent |
| Medusa 21.0.9 | ✗ | ✗ | ✗ | ✓ | △ | △ | ✓ | JavaFX 21 baseline |
| TilesFX 21.0.9 | ✗ | ✗ | ✗ | ✓ | △ | △ | ✓ | JavaFX 21 baseline |
| HanSolo Charts 21.0.27 | ✗ | ✗ | ✗ | ✓ | △ | △ | ✓ | JavaFX 21 baseline |
| ChartFX 11.3.1 | ✗ | ✓ | △ | △ | ? | ? | ? | LGPL; verify |
| PDFViewFX 3.6.1 | ✗ | ✓ | ✓ | ✓ | △ | △ | ✓ | PDFBox dependency |
| WorkbenchFX 11.3.1 | ✗ | ✓ | △ | △ | ? | ? | ✓ | Opinionated |
| DockFX | ✗ | ✓ | △ | △ | ? | ? | ? | Fork-dependent |
| JFoenix 9.0.10 | ✓ | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | Internal APIs; legacy |
| JFXtras 17-r1 | ✗ | ✗ | ✓ | △ | ✗ | ✗ | ? | Stale |
| BootstrapFX 0.4.0 | ✓ | ✓ | △ | △ | ✗ | ✗ | ? | CSS only; stale |
| AnimateFX 1.3.0 | ✗ | ✓ | ✓ | △ | △ | △ | ✓ | Presets |
| TestFX 4.0.18 | ✗ | ✓ | ✓ | △ | ? | ? | ? | EUPL; maintenance |
| Monocle 21.0.2 | ✗ | ✗ | ✗ | ✓ | ? | ? | ? | Match JavaFX version |

**Rule:** a library that supports JavaFX 11 is not automatically safe on 27. Run your UI test suite on the exact JavaFX/JDK pair you ship.

---

## 4. License matrix

| License | Examples | Closed-source use | Obligations |
|---|---|---|---|
| **Apache-2.0** | GemsFX, CalendarFX, Ikonli, Medusa, TilesFX, HanSolo Charts | Yes | Notice, license text, patent grant |
| **MIT** | AtlantaFX, JFoenix, BootstrapFX, jsvg, FXTrayIcon | Yes | Notice, license text |
| **BSD-2/3** | ControlsFX, RichTextFX, UndoFX, Flowless | Yes | Notice, license text; BSD-3 adds no-endorsement |
| **MPL-2.0** | DockFX | Yes | File-level copyleft: modifications to MPL files must be shared |
| **LGPL-3.0** | MaterialFX, ChartFX | Generally yes, with conditions | Dynamic linking/relinking, notices, source for modifications |
| **LGPL-2.1** | JFreeChart | Generally yes, with conditions | Similar to LGPL-3 |
| **GPL-3.0** | Gluon Maps, Orson Charts (GPL option), ScenicView | No (unless you GPL your app) | Copyleft |
| **EUPL-1.1** | TestFX | Yes, with conditions | Copyleft-ish; check compatibility |
| **GPL-2 + CPE** | Monocle | Generally yes for testing | Classpath exception |
| **Commercial** | FlexGanttFX, Gluon Charm, JPro | Yes, per contract | License fees/terms |

> This is a summary, not legal advice. LGPL/GPL/EUPL obligations depend on how you link, distribute, and modify. Get counsel for commercial products.

**Practical guidance:**

- Prefer **Apache/MIT/BSD** for libraries you ship.
- Treat **LGPL** as “legal review required”; avoid if you cannot comply with relinking/notice terms.
- Avoid **GPL** in closed-source products unless you have a commercial license.
- Keep a **license inventory** in CI (`license-gradle-plugin`, `license-maven-plugin`, OWASP Dependency-Check).

---

## 5. Maintenance signals

Check these before adopting:

| Signal | Good | Warning | Bad |
|---|---|---|---|
| Last release | < 12 months | 12–24 months | > 24 months |
| Last commit | < 3 months | 3–12 months | > 12 months |
| Release cadence | Regular | Sporadic | None |
| Issues | Triaged, responded | Some unanswered | Graveyard |
| PRs | Reviewed/merged | Slow | Ignored |
| CI | Green | Flaky | None |
| Maintainers | 2+ | 1 active | 0 |
| JavaFX version | Tracks current | Lags 1–2 | JavaFX 8 |
| Docs | Javadoc + samples | README only | None |
| Migration guide | Yes | Partial | No |
| Security policy | Yes | No | No |

**Bus factor:** a single-maintainer library is not disqualifying, but have an exit plan (fork, wrapper, alternative). Check whether the code is small enough to maintain yourself.

---

## 6. Security checklist

| Risk | Check |
|---|---|
| **WebView** | Untrusted HTML/JS, remote content, `executeScript`, user agent, zoom, DevTools |
| **PDF** | Untrusted PDFs, parser CVEs, sandboxing, size limits |
| **Images** | Decompression bombs, huge dimensions, untrusted formats |
| **FXML** | Never load untrusted FXML; `FXMLLoader` can instantiate classes |
| **Serialization** | Avoid Java serialization for untrusted data |
| **Native libs** | JCEF/Media/PDF native binaries, platform packaging, updates |
| **Dependencies** | Transitive CVEs; run OWASP Dependency-Check/Snyk in CI |
| **Updates** | JavaFX and library update cadence; security releases |
| **Permissions** | File/system access from components; least privilege |
| **Logging** | Do not log secrets/PII from form components |

**Rule:** a UI component that parses or renders untrusted content is a security boundary. Treat it like one.

---

## 7. Performance checklist

| Question | Why it matters |
|---|---|
| Does it virtualize large data? | `ListView`/`TableView` cells must be reused |
| Does it create nodes per item? | Thousands of nodes kill layout/pulse |
| Does it use `Canvas` appropriately? | Dense visuals belong on a canvas |
| Does it cache static effects? | Blur/shadows are expensive per frame |
| Does it leak listeners? | Long-lived observables keep components alive |
| Does it stop animations when hidden? | Background animation wastes CPU |
| Does it block the FX thread? | Any I/O or heavy computation must be async |
| Does it respect reduced motion? | Accessibility and battery |
| Does it handle 10k/100k rows? | Test with realistic data, not 10 rows |
| Does it start fast? | Measure cold start and first paint |

**Test method:** generate synthetic data (1k/10k/100k rows), measure scroll FPS, memory after GC, and startup time. Compare against a built-in baseline.

---

## 8. Accessibility checklist

| Area | Check |
|---|---|
| **Roles** | `AccessibleRole` set on custom controls |
| **Names** | `AccessibleText`/`AccessibleHelp` meaningful |
| **Keyboard** | Tab order, Space/Enter, arrows, Escape |
| **Focus** | Visible focus ring; no focus traps |
| **Screen reader** | Test NVDA (Windows), VoiceOver (macOS), Orca (Linux) |
| **Contrast** | WCAG AA (4.5:1 text, 3:1 UI) |
| **Color** | Never color-only; add icon/text |
| **Motion** | Honor `Platform.getPreferences().isReducedMotion()` |
| **Scaling** | 200% font/DPI without clipping |
| **RTL** | `NodeOrientation.RIGHT_TO_LEFT` works |
| **Errors** | Announced, associated with the field, focus moves |

A component that fails keyboard or screen-reader use is not “reusable” for a large part of your audience.

---

## 9. Packaging checklist

| Item | Check |
|---|---|
| **JPMS** | `module-info.class` or stable automatic module name |
| **Exports** | Only public packages; no split packages |
| **Opens** | FXML packages opened to `javafx.fxml` |
| **Resources** | CSS/FXML/images load from the module, not the working directory |
| **jlink** | No unnecessary modules; `requires` are accurate |
| **jpackage** | Installer builds on each target OS |
| **Native image** | Reflection config, resources, JavaFX modules |
| **Classpath** | Works without modules for simple apps (if you claim support) |
| **Versioning** | Semantic versioning; changelog |
| **Reproducibility** | Pinned dependencies, lockfiles where possible |

---

## 10. Exit strategy (avoid lock-in)

Even for a good library, assume you may need to replace it.

1. **Wrap it.** Expose your own interface/model; keep library types out of public API where practical.
2. **Adapt at the edge.** A `DateRangePickerAdapter` is cheaper to replace than 40 call sites.
3. **Keep models independent.** Your domain model should not extend library classes.
4. **Pin versions.** Upgrade deliberately; read changelogs; run UI tests.
5. **Fork if small.** A 2k-line library can be vendored; a 200k-line one cannot.
6. **Document the dependency.** Why it exists, what it replaces, and the migration path.

---

## 11. Red flags

- No release in 3+ years, but the README says “actively maintained”.
- Uses `com.sun.javafx.*` or other internal APIs.
- No `LICENSE` file, or a license that contradicts the README.
- GPL/AGPL in a closed-source product without a commercial license.
- Requires patching the JDK or JavaFX.
- No tests, no CI, no issue triage.
- Huge transitive dependency tree for a small widget.
- Creates a new `Stage`/`Scene`/`Toolkit` internally.
- Static singletons and global state.
- Hard-coded colors, fonts, and sizes.
- Mouse-only interaction; no keyboard/focus.
- “Beta” for years with breaking changes every release.
- Blocks the FX thread or uses `Thread.sleep`.
- Leaks listeners/animations when removed from the scene.

---

## 12. Worked example: choosing a notification system

**Need:** toasts for save/error, a notification center for background jobs, accessible, themeable, no leaks.

| Option | License | Maintenance | API | Theming | A11y | Score | Verdict |
|---|---|---:|---:|---:|---:|---:|---|
| ControlsFX `Notifications` | BSD-3 | 5 | 4 | 3 | 3 | **3.9** | Good for quick toasts; wrap it |
| GemsFX `InfoCenterPane` | Apache-2.0 | 5 | 5 | 4 | 4 | **4.5** | Best fit for a center + toasts |
| Custom `ToastHost` | — | — | 5 | 5 | 5 | **4.2** | Build if notifications are core UX |
| JFoenix `JFXSnackbar` | MIT | 1 | 3 | 3 | 2 | **2.1** | Avoid for new work |

**Decision:** adopt GemsFX `InfoCenterPane` behind a `NotificationService` interface; build a thin `ToastHost` only if the design requires behavior GemsFX does not expose. This keeps the door open to replacing either.

---

## 13. ADR template

Use a short Architecture Decision Record for every non-trivial dependency or component.

```markdown
# ADR-0007: Adopt GemsFX for date/time controls

## Status
Accepted (2026-11-28)

## Context
We need date range, time, duration, and month/year pickers. JavaFX only
provides DatePicker. Building these ourselves is ~4–6 weeks plus ongoing
maintenance. GemsFX provides all of them with an Apache-2.0 license.

## Decision
Adopt `com.dlsc.gemsfx:gemsfx:4.17.0` for date/time controls only.
Wrap it behind our `DateInputs` facade so the rest of the app does not
depend on GemsFX types.

## Consequences
- Positive: faster delivery, consistent APIs, active maintenance.
- Negative: adds a dependency; must track JavaFX 17+ baseline.
- Mitigation: facade + UI tests + version pin; revisit if GemsFX stalls.

## Alternatives considered
- Build in-house (rejected: effort/maintenance).
- ControlsFX (no date range).
- CalendarFX (too heavy for pickers).
```

---

## 14. Evaluation worksheet

Copy this for each candidate:

```text
Library: ______________________________
Version: ______________________________
License: ______________________________
Repository: ___________________________
JavaFX/JDK baseline: __________________

Score (1–5):
  License fit:            __  (weight 20%)
  Maintenance:            __  (weight 20%)
  JavaFX compatibility:   __  (weight 15%)
  API quality:            __  (weight 10%)
  Theming/CSS:            __  (weight 10%)
  Accessibility:          __  (weight 10%)
  Performance:            __  (weight 5%)
  Packaging:              __  (weight 5%)
  Documentation:          __  (weight 5%)

Weighted total: __________

Risks:
  ____________________________________________________________
  ____________________________________________________________

Exit strategy:
  ____________________________________________________________

Decision: adopt / wrap / build / reject
Date: __________________
```
