<p align="center">
  <img src="src/main/resources/META-INF/pluginIcon_dark.svg" alt="Vitesse Theme Logo" width="72" height="72" />
</p>

<h1 align="center">Vitesse Islands Theme</h1>

<p align="center">
  A faithful port of <a href="https://github.com/antfu/vscode-theme-vitesse"><strong>Anthony Fu's Vitesse Theme</strong></a> (<code>antfu/vscode-theme-vitesse</code>)<br/>
  crafted natively for the <strong>JetBrains Islands UI (2025.3+)</strong>.
</p>

<p align="center">
  <a href="https://plugins.jetbrains.com/"><img src="https://img.shields.io/badge/JetBrains-2025.3%2B-4d9375?style=flat-square&logo=jetbrains&logoColor=white" alt="JetBrains 2025.3+" /></a>
  <a href="https://github.com/antfu/vscode-theme-vitesse"><img src="https://img.shields.io/badge/Based%20on-antfu%2Fvscode--theme--vitesse-4d9375?style=flat-square&logo=github" alt="Based on antfu/vscode-theme-vitesse" /></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/License-MIT-6394bf?style=flat-square" alt="MIT License" /></a>
  <!-- Uncomment after publishing to JetBrains Marketplace (replace PLUGIN_ID with your numeric Marketplace ID):
  <a href="https://plugins.jetbrains.com/plugin/PLUGIN_ID"><img src="https://img.shields.io/jetbrains/plugin/v/PLUGIN_ID?style=flat-square&color=4d9375" alt="Marketplace Version" /></a>
  <a href="https://plugins.jetbrains.com/plugin/PLUGIN_ID"><img src="https://img.shields.io/jetbrains/plugin/d/PLUGIN_ID?style=flat-square&color=6394bf" alt="Marketplace Downloads" /></a>
  -->
</p>

<p align="center">
  <strong>English</strong> | <a href="README.zh-CN.md">简体中文</a>
</p>

---

## Preview

> Place screenshots under `docs/screenshots/` (or replace with uploaded GitHub image URLs) to showcase each variant.

| Vitesse Dark | Vitesse Dark Soft |
| :---: | :---: |
| ![Vitesse Dark](docs/screenshots/vitesse-dark.png) | ![Vitesse Dark Soft](docs/screenshots/vitesse-dark-soft.png) |

| Vitesse Black | Vitesse Light |
| :---: | :---: |
| ![Vitesse Black](docs/screenshots/vitesse-black.png) | ![Vitesse Light](docs/screenshots/vitesse-light.png) |

## Features

- **Faithful to `antfu/vscode-theme-vitesse`**: All 5 official variants (`Vitesse Dark`, `Vitesse Dark Soft`, `Vitesse Black`, `Vitesse Light`, `Vitesse Light Soft`) generated from a single-source palette ([`palette/vitesse.json`](palette/vitesse.json)) synced directly against Anthony Fu's upstream `scripts/colors.ts` and `scripts/theme.ts`.
- **Native JetBrains Islands UI (2025.3+)**: Inherits directly from `Islands Dark` and `Islands Light` with layered `MainWindow.background` canvases, clean distraction-free borderless editor framing, harmonized `EditorTabs`, and full `alt` contrast mode support.
- **Pixel-Accurate Color Math**: Uses exact sRGB alpha compositing to translate translucent VS Code colors (such as `#dbd7caee`, `#758575dd`, `#4d937550`) into opaque JetBrains XML color schemes.
- **Full-Stack Language Coverage**: Fine-tuned semantic syntax highlighting for **Java**, **Kotlin**, **TypeScript / JavaScript / JSX**, **Vue**, **HTML / XML**, **CSS / Sass**, **JSON**, **YAML**, **Markdown**, **SQL**, **Diff / VCS**, **Debugger / Breakpoints**, and **ANSI 16-color Terminal**.
- **All JetBrains IDEs Supported**: Pure resource plugin with zero runtime bytecode — compatible with IntelliJ IDEA, WebStorm, PyCharm, GoLand, RustRover, DataGrip, Rider, CLion, and more (`since-build="253"`).

## Variants

| Theme | Parent UI | Editor / Island | Main Window Canvas | Primary Accent | Text Contrast |
| :--- | :--- | :---: | :---: | :---: | :---: |
| **Vitesse Dark** | `Islands Dark` | `#121212` | `#1E1E1E` | `#4d9375` | `11.43:1` |
| **Vitesse Dark Soft** | `Islands Dark` | `#222222` | `#2D2D2D` | `#4d9375` | `9.81:1` |
| **Vitesse Black** | `Islands Dark` | `#000000` | `#141414` | `#4d9375` | `9.25:1` |
| **Vitesse Light** | `Islands Light` | `#FFFFFF` | `#F1F0E9` | `#1c6b48` | `11.48:1` |
| **Vitesse Light Soft** | `Islands Light` | `#F1F0E9` | `#E3E1D6` | `#1c6b48` | `10.05:1` |

## Installation

### JetBrains Marketplace
1. Open your JetBrains IDE (`2025.3+`).
2. Navigate to **Settings / Preferences → Plugins → Marketplace**.
3. Search for **Vitesse Islands Theme** (by `MasonFu`) and click **Install**.
4. Activate any variant under **Settings → Appearance & Behavior → Appearance → Theme**.

### GitHub Releases / Local Disk
1. Download `jetbrains-theme-vitesse-*.zip` from the [Releases](../../releases) page (or build locally with `./gradlew buildPlugin`).
2. Go to **Settings → Plugins → ⚙️ → Install Plugin from Disk...**.
3. Select the downloaded `.zip` archive and restart the IDE if prompted.

## Development

### Project Structure

```text
├── palette/
│   └── vitesse.json                 # Single source of truth synced from antfu/vscode-theme-vitesse
├── buildSrc/src/main/kotlin/vitesse/
│   ├── ColorMath.kt                 # sRGB alpha compositing & WCAG contrast verification
│   ├── VitessePalette.kt            # Palette loader & variant resolver
│   ├── ThemeJsonGenerator.kt        # JetBrains 2025.3+ Islands UI .theme.json generator
│   ├── ColorSchemeXmlGenerator.kt   # Full-stack editor color scheme .xml generator
│   ├── GenerateThemesTask.kt        # ./gradlew generateThemes
│   └── VerifyThemesTask.kt          # ./gradlew verifyThemes
├── src/main/resources/
│   ├── META-INF/plugin.xml          # Plugin descriptor & themeProvider registrations
│   └── themes/                      # Generated 5x .theme.json + 5x .xml
└── .github/workflows/
    ├── ci.yml                       # PR & push verification + artifact build
    └── release.yml                  # Tag-triggered JetBrains Marketplace & GitHub Release
```

### Build & Verification Commands

```bash
# Regenerate all 5 .theme.json and .xml files from palette/vitesse.json
./gradlew generateThemes

# Run automated validation (JSON/XML syntax, Islands keys, hex rules, WCAG contrast)
./gradlew verifyThemes

# Build distributable plugin archive -> build/distributions/jetbrains-theme-vitesse-*.zip
./gradlew buildPlugin

# Launch a sandbox JetBrains IDE with the plugin pre-installed
./gradlew runIde
```

> **macOS Tip**: `gradle.properties` uses `localIdePath=/Applications/IntelliJ IDEA.app` when available for fast local builds. Pass `-PlocalIdePath=` to download `platformVersion` automatically (as CI does). If no system JDK is installed, point `JAVA_HOME` to IntelliJ IDEA's bundled JetBrains Runtime:
> ```bash
> JAVA_HOME="/Applications/IntelliJ IDEA.app/Contents/jbr/Contents/Home" ./gradlew check buildPlugin
> ```

## CI/CD & Publishing to JetBrains Marketplace

This repository ships with two GitHub Actions workflows:
- [`.github/workflows/ci.yml`](.github/workflows/ci.yml): Validates generated themes, ensures `src/main/resources/themes/` matches `palette/vitesse.json`, builds the plugin `.zip`, and uploads it as a workflow artifact on every push to `main` and pull request.
- [`.github/workflows/release.yml`](.github/workflows/release.yml): Triggered by pushing a version tag (`v*`, e.g., `v1.0.1`) or via manual `workflow_dispatch`. Builds the plugin, publishes it to **JetBrains Marketplace**, and creates a **GitHub Release** with the `.zip` attached.

### Marketplace Setup Steps
1. **First Manual Upload (one-time JetBrains requirement)**:
   - Run `./gradlew buildPlugin` to produce `build/distributions/jetbrains-theme-vitesse-1.0.0.zip`.
   - Upload it once manually on [JetBrains Marketplace](https://plugins.jetbrains.com/) and wait for initial review approval.
2. **Generate a Permanent Token**:
   - Create a token at [JetBrains Marketplace → My Profile → Permanent Tokens](https://plugins.jetbrains.com/author/me/tokens).
3. **Configure GitHub Repository Secrets** (**Settings → Secrets and variables → Actions**):
   - **Required**: `PUBLISH_TOKEN`
   - **Optional (Plugin Signing)**: `CERTIFICATE_CHAIN`, `PRIVATE_KEY`, `PRIVATE_KEY_PASSWORD` (see [JetBrains Plugin Signing](https://plugins.jetbrains.com/docs/intellij/plugin-signing.html); signing is skipped automatically if omitted).
4. **Cut a Release**:
   - Update `pluginVersion` in `gradle.properties`, [`CHANGELOG.md`](CHANGELOG.md), and `<change-notes>` in [`plugin.xml`](src/main/resources/META-INF/plugin.xml).
   - Tag and push:
     ```bash
     git tag v1.0.1
     git push origin main --tags
     ```
   - Pre-release tags (e.g., `v1.1.0-beta.1`) automatically publish to the `beta` Marketplace channel and mark the GitHub Release as a pre-release.

## Credits & License

- Original theme design and color palette by **[Anthony Fu](https://github.com/antfu)** — ported from [antfu/vscode-theme-vitesse](https://github.com/antfu/vscode-theme-vitesse) (MIT License).
- JetBrains Islands UI port by **[MasonFu](https://ixyz.org)**.
- Licensed under the [MIT License](LICENSE).
