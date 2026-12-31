# AGENTS.md — Vitesse Islands Theme Maintainer & Agent Guide

This document describes the architecture, build commands, and JetBrains Marketplace release workflow for `jetbrains-theme-vitesse` (`org.ixyz.vitesse.theme`).

## Architecture

- **`palette/vitesse.json`**: Single source of truth for all 5 Vitesse variants (`vitesse-dark`, `vitesse-dark-soft`, `vitesse-black`, `vitesse-light`, `vitesse-light-soft`), synced from [antfu/vscode-theme-vitesse](https://github.com/antfu/vscode-theme-vitesse) (`scripts/colors.ts` & `scripts/theme.ts`).
- **`buildSrc/src/main/kotlin/vitesse/`**: Zero-dependency Kotlin theme generator & validator:
  - `ColorMath.kt`: sRGB alpha compositing (converts VS Code 8-digit translucent hex values into opaque 6-digit JetBrains XML values) and WCAG 2.1 contrast calculation.
  - `VitessePalette.kt` & `MiniJson.kt`: Loads `palette/vitesse.json` and resolves variant overrides.
  - `ThemeJsonGenerator.kt`: Emits native JetBrains 2025.3+ **Islands UI** `.theme.json` files (`parentTheme: "Islands Dark" | "Islands Light"`, `Islands: 1`, `Island.*`, `alt.*`, borderless distraction-free editor framing, `icons.ColorPalette`).
  - `ColorSchemeXmlGenerator.kt`: Emits JetBrains Color Scheme `.xml` files (`version="142"`) covering General, Java, Kotlin, TypeScript/JavaScript/JSX, Vue, HTML/XML, CSS/Sass, JSON, YAML, Markdown, SQL, Diff/VCS, Debugger/Breakpoints, and ANSI 16-color Terminal.
  - `GenerateThemesTask.kt` & `VerifyThemesTask.kt`: Gradle tasks `generateThemes` and `verifyThemes`.
- **`src/main/resources/themes/`**: Generated `.theme.json` and `.xml` files (committed to Git; CI verifies they stay in sync with `palette/vitesse.json`).
- **`src/main/resources/META-INF/`**: `plugin.xml`, `pluginIcon.svg`, `pluginIcon_dark.svg`.

### Key Islands UI Conventions
- Never edit files under `src/main/resources/themes/` manually — always modify `palette/vitesse.json` or `buildSrc/` and run `./gradlew generateThemes verifyThemes`.
- JetBrains Color Scheme XML requires **6-digit lowercase hex without `#`** (`verifyThemes` enforces this).
- Distraction-free editor framing relies on `EditorTabs.underTabsBorderColor = transparent`, `Borders.color = transparent`, `OnePixelDivider.background = transparent`, plus XML colors `TEARLINE_COLOR`, `INDENT_GUIDE`, `RIGHT_MARGIN_COLOR`, `BREADCRUMBS_BORDER_COLOR`, `BORDER_LINES_COLOR`, and `STICKY_LINES_BORDER_COLOR` matching the editor background.

## Common Commands

```bash
# Regenerate all 5 .theme.json and .xml files from palette/vitesse.json
./gradlew generateThemes

# Run automated theme validation (JSON/XML syntax, Islands keys, hex format, WCAG contrast, plugin.xml sync)
./gradlew verifyThemes

# Full check + build distributable archive -> build/distributions/jetbrains-theme-vitesse-<version>.zip
./gradlew check buildPlugin

# Verify IntelliJ Platform plugin configuration
./gradlew verifyPluginConfiguration

# Launch a sandbox JetBrains IDE with the plugin pre-installed
./gradlew runIde
```

### macOS Local Build Tips
- `gradle.properties` defaults to `localIdePath=/Applications/IntelliJ IDEA.app` when present so local builds complete in seconds. Pass `-PlocalIdePath=` to download `platformVersion` (`2025.3`) from JetBrains repositories (as CI does).
- If no system JDK is configured, reuse IntelliJ IDEA's bundled JetBrains Runtime:
  ```bash
  JAVA_HOME="/Applications/IntelliJ IDEA.app/Contents/jbr/Contents/Home" ./gradlew check buildPlugin --no-daemon
  ```

## CI/CD & Publishing to JetBrains Marketplace

Workflows under `.github/workflows/`:
- **`ci.yml`**: Runs on push to `main` and pull requests (Java 21 + Gradle, `-PlocalIdePath=`). Runs `generateThemes check buildPlugin verifyPluginConfiguration`, fails if `src/main/resources/themes/` has uncommitted drift, and uploads the built `.zip` artifact.
- **`release.yml`**: Runs on pushing a version tag (`v*`, e.g., `v1.0.1`) or manual `workflow_dispatch`. Builds the plugin, publishes to **JetBrains Marketplace**, and creates a **GitHub Release** with the `.zip` attached.

### One-Time Marketplace Setup
1. **Initial Manual Upload (required once by JetBrains)**:
   - Run `./gradlew buildPlugin` to produce `build/distributions/jetbrains-theme-vitesse-1.0.0.zip`.
   - Upload it manually on [JetBrains Marketplace](https://plugins.jetbrains.com/) and wait for initial review approval.
2. **Generate a Permanent Token**:
   - Create a token at [JetBrains Marketplace → My Profile → Permanent Tokens](https://plugins.jetbrains.com/author/me/tokens).
3. **Configure GitHub Repository Secrets** (`Settings → Secrets and variables → Actions`):
   - **Required**: `PUBLISH_TOKEN`
   - **Optional (Plugin Signing)**: `CERTIFICATE_CHAIN`, `PRIVATE_KEY`, `PRIVATE_KEY_PASSWORD` (see [JetBrains Plugin Signing](https://plugins.jetbrains.com/docs/intellij/plugin-signing.html); skipped automatically when unset).

### Release Checklist
Changelogs are **100% automated** — `buildSrc/src/main/kotlin/vitesse/GitChangelog.kt` injects HTML `<change-notes>` into `plugin.xml` from Git commits since the previous `v*` tag, and `release.yml` auto-generates GitHub Release notes.

1. Update `pluginVersion` in `gradle.properties` (and run `./gradlew generateThemes verifyThemes` if palette/generators changed).
2. Commit, tag, and push:
   ```bash
   git add -A
   git commit -m "chore: release v1.0.1"
   git tag v1.0.1
   git push origin main --tags
   ```
   - Pre-release tags (e.g., `v1.1.0-beta.1`) automatically publish to the `beta` Marketplace channel and mark the GitHub Release as a pre-release.
