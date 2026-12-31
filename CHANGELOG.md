# Changelog

All notable changes to **Vitesse Islands Theme** for JetBrains IDEs are documented in this file.

## [1.0.0] - 2026-12-31

### Added
- All 5 official Vitesse variants faithfully ported from [antfu/vscode-theme-vitesse](https://github.com/antfu/vscode-theme-vitesse) (`v1.0.1`):
  - **Vitesse Dark** (`#121212` / Islands canvas `#1E1E1E`)
  - **Vitesse Dark Soft** (`#222222` / Islands canvas `#2D2D2D`)
  - **Vitesse Black** (`#000000` / Islands canvas `#141414`)
  - **Vitesse Light** (`#FFFFFF` / Islands canvas `#F1F0E9`)
  - **Vitesse Light Soft** (`#F1F0E9` / Islands canvas `#E3E1D6`)
- Native **JetBrains Islands UI (2025.3+)** support inheriting from `Islands Dark` and `Islands Light`, including borderless distraction-free editor framing and alternative tool-window contrast mode (`alt`).
- Full editor color schemes covering Java, Kotlin, TypeScript, JavaScript, JSX/TSX, Vue, HTML/XML, CSS/Sass, JSON, YAML, Markdown, SQL, Diff/VCS, Debugger/Breakpoints, and ANSI 16-color Terminal.
- Single-source palette (`palette/vitesse.json`) with automated Gradle Kotlin generator (`generateThemes`) and validator (`verifyThemes`).
- GitHub Actions CI & automated JetBrains Marketplace release workflow.
