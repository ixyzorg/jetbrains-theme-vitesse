<p align="center">
  <img src="src/main/resources/META-INF/pluginIcon_dark.svg" alt="Vitesse Theme Logo" width="72" height="72" />
</p>

<h1 align="center">Vitesse Islands Theme</h1>

<p align="center">
  忠实移植自 <a href="https://github.com/antfu/vscode-theme-vitesse"><strong>Anthony Fu（antfu）的 Vitesse 主题</strong></a>（<code>antfu/vscode-theme-vitesse</code>），<br/>
  专为 <strong>JetBrains Islands UI（2025.3+）</strong> 原生打造的极简低眩光主题插件。
</p>

<p align="center">
  <a href="https://plugins.jetbrains.com/"><img src="https://img.shields.io/badge/JetBrains-2025.3%2B-4d9375?style=flat-square&logo=jetbrains&logoColor=white" alt="JetBrains 2025.3+" /></a>
  <a href="https://github.com/antfu/vscode-theme-vitesse"><img src="https://img.shields.io/badge/Based%20on-antfu%2Fvscode--theme--vitesse-4d9375?style=flat-square&logo=github" alt="Based on antfu/vscode-theme-vitesse" /></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/License-MIT-6394bf?style=flat-square" alt="MIT License" /></a>
  <!-- 上架 JetBrains Marketplace 后取消注释并将 PLUGIN_ID 替换为数字插件 ID：
  <a href="https://plugins.jetbrains.com/plugin/PLUGIN_ID"><img src="https://img.shields.io/jetbrains/plugin/v/PLUGIN_ID?style=flat-square&color=4d9375" alt="Marketplace Version" /></a>
  <a href="https://plugins.jetbrains.com/plugin/PLUGIN_ID"><img src="https://img.shields.io/jetbrains/plugin/d/PLUGIN_ID?style=flat-square&color=6394bf" alt="Marketplace Downloads" /></a>
  -->
</p>

<p align="center">
  <a href="README.md">English</a> | <strong>简体中文</strong>
</p>

---

## 效果预览

> 将实际 IDE 截图放入 `docs/screenshots/` 目录（或直接替换为 GitHub 图片链接）即可展示各变体效果。

| Vitesse Dark | Vitesse Dark Soft |
| :---: | :---: |
| ![Vitesse Dark](docs/screenshots/vitesse-dark.png) | ![Vitesse Dark Soft](docs/screenshots/vitesse-dark-soft.png) |

| Vitesse Black | Vitesse Light |
| :---: | :---: |
| ![Vitesse Black](docs/screenshots/vitesse-black.png) | ![Vitesse Light](docs/screenshots/vitesse-light.png) |

## 核心特性

- **原汁原味还原 `antfu/vscode-theme-vitesse`**：完整收录全部 5 套官方变体（`Vitesse Dark`、`Vitesse Dark Soft`、`Vitesse Black`、`Vitesse Light`、`Vitesse Light Soft`），所有色值由单源调色板 [`palette/vitesse.json`](palette/vitesse.json) 驱动，与 Anthony Fu 上游 `scripts/colors.ts` / `scripts/theme.ts` 精确对齐。
- **原生适配 JetBrains Islands UI（2025.3+）**：直接继承 `Islands Dark` 与 `Islands Light`，精细调校外层画布（`MainWindow.background`）层次、无冗余分割线的纯净编辑区、标签页高亮以及 `alt` 对比模式。
- **像素级透明色合成**：通过精确的 sRGB Alpha 合成算法，将 VS Code 中的半透明色值（如 `#dbd7caee`、`#758575dd`、`#4d937550`）无损映射为 JetBrains 编辑器 XML 配色方案。
- **全栈语言语法高亮覆盖**：除通用语法外，专门针对 **Java**、**Kotlin**、**TypeScript / JavaScript / JSX**、**Vue**、**HTML / XML**、**CSS / Sass**、**JSON**、**YAML**、**Markdown**、**SQL**、**Diff / VCS**、**调试器与断点** 以及 **ANSI 16 色终端** 做了深度配色。
- **全系 JetBrains IDE 通用**：纯资源主题插件，零运行时字节码开销，支持 IntelliJ IDEA、WebStorm、PyCharm、GoLand、RustRover、DataGrip、Rider、CLion 等全部 2025.3+ IDE（`since-build="253"`）。

## 主题变体

| 主题变体 | 继承父主题 | 编辑器 / Island 背景 | 外层画布 (`MainWindow`) | 主强调色 | 文本对比度 |
| :--- | :--- | :---: | :---: | :---: | :---: |
| **Vitesse Dark** | `Islands Dark` | `#121212` | `#1E1E1E` | `#4d9375` | `11.43:1` |
| **Vitesse Dark Soft** | `Islands Dark` | `#222222` | `#2D2D2D` | `#4d9375` | `9.81:1` |
| **Vitesse Black** | `Islands Dark` | `#000000` | `#141414` | `#4d9375` | `9.25:1` |
| **Vitesse Light** | `Islands Light` | `#FFFFFF` | `#F1F0E9` | `#1c6b48` | `11.48:1` |
| **Vitesse Light Soft** | `Islands Light` | `#F1F0E9` | `#E3E1D6` | `#1c6b48` | `10.05:1` |

## 安装方式

### 方式一：JetBrains Marketplace 插件市场
1. 打开任意 JetBrains IDE（`2025.3+`）。
2. 进入 **设置（Settings）→ 插件（Plugins）→ Marketplace**。
3. 搜索 **Vitesse Islands Theme**（作者 `MasonFu`）并点击 **安装**。
4. 在 **设置 → 外观与行为 → 外观 → 主题** 中切换任意 5 套 Vitesse 变体。

### 方式二：GitHub Releases / 本地磁盘安装
1. 从 [Releases](../../releases) 页面下载 `jetbrains-theme-vitesse-*.zip`（或本地运行 `./gradlew buildPlugin` 构建）。
2. 打开 **设置 → 插件 → ⚙️ → 从磁盘安装插件...**。
3. 选择下载的 `.zip` 安装包并按提示重启 IDE 即可。

## 本地开发与构建

### 目录结构

```text
├── palette/
│   └── vitesse.json                 # 单源调色板（同步自 antfu/vscode-theme-vitesse）
├── buildSrc/src/main/kotlin/vitesse/
│   ├── ColorMath.kt                 # sRGB Alpha 合成与 WCAG 对比度校验
│   ├── VitessePalette.kt            # 色板加载与变体解析
│   ├── ThemeJsonGenerator.kt        # JetBrains 2025.3+ Islands UI .theme.json 生成器
│   ├── ColorSchemeXmlGenerator.kt   # 全栈编辑器配色方案 .xml 生成器
│   ├── GenerateThemesTask.kt        # ./gradlew generateThemes
│   └── VerifyThemesTask.kt          # ./gradlew verifyThemes
├── src/main/resources/
│   ├── META-INF/plugin.xml          # 插件声明与 themeProvider 注册
│   └── themes/                      # 自动生成的 5 套 .theme.json + .xml
└── .github/workflows/
    ├── ci.yml                       # PR / Push 自动校验与构建
    └── release.yml                  # 推送 Tag 自动发布至 JetBrains Marketplace 与 GitHub Release
```

### 常用命令

```bash
# 根据 palette/vitesse.json 重新生成全部 5 套 .theme.json 与 .xml
./gradlew generateThemes

# 运行自动化校验（JSON/XML 语法、Islands 必备键、色值规范、WCAG 对比度）
./gradlew verifyThemes

# 打包可分发的插件压缩包 -> build/distributions/jetbrains-theme-vitesse-*.zip
./gradlew buildPlugin

# 启动沙箱版 JetBrains IDE 实时预览主题
./gradlew runIde
```

> **macOS 本地极速构建提示**：`gradle.properties` 默认在检测到 `/Applications/IntelliJ IDEA.app` 时直接复用本机 IDE 加速构建；传入 `-PlocalIdePath=` 可自动从 JetBrains 仓库拉取 `platformVersion`（CI 环境已自动启用）。若本机未单独配置系统 JDK，可直接复用 IDEA 内置 JBR：
> ```bash
> JAVA_HOME="/Applications/IntelliJ IDEA.app/Contents/jbr/Contents/Home" ./gradlew check buildPlugin
> ```

## 通过 GitHub Actions 自动发布到 JetBrains Marketplace

本仓库内置两套自动化工作流：
- [`.github/workflows/ci.yml`](.github/workflows/ci.yml)：每次向 `main` 推送或提交 PR 时自动校验主题、检查 `src/main/resources/themes/` 与色板是否同步，并上传 `.zip` 构建产物。
- [`.github/workflows/release.yml`](.github/workflows/release.yml)：推送版本 Tag（如 `v1.0.1`）或手动触发时，自动校验构建、发布到 **JetBrains Marketplace**，并创建附带 `.zip` 的 **GitHub Release**。

### 上架配置步骤
1. **首次手动上传审核（JetBrains 官方要求，仅第一次需要）**：
   - 运行 `./gradlew buildPlugin` 生成 `build/distributions/jetbrains-theme-vitesse-1.0.0.zip`。
   - 登录 [JetBrains Marketplace](https://plugins.jetbrains.com/) 点击 **Upload plugin** 手动提交首个版本并等待初审通过。
2. **创建 Permanent Token**：
   - 在 [JetBrains Marketplace → My Profile → Permanent Tokens](https://plugins.jetbrains.com/author/me/tokens) 生成发布 Token。
3. **配置 GitHub Repository Secrets**（**Settings → Secrets and variables → Actions**）：
   - **必填**：`PUBLISH_TOKEN`
   - **可选（插件签名）**：`CERTIFICATE_CHAIN`、`PRIVATE_KEY`、`PRIVATE_KEY_PASSWORD`（参考 [JetBrains Plugin Signing 文档](https://plugins.jetbrains.com/docs/intellij/plugin-signing.html)；未配置时自动跳过签名，不影响正常发布）。
4. **打 Tag 自动发版**：
   - 更新 `gradle.properties` 中的 `pluginVersion`、[`CHANGELOG.md`](CHANGELOG.md) 和 [`plugin.xml`](src/main/resources/META-INF/plugin.xml) 中的 `<change-notes>`。
   - 提交并推送 Tag：
     ```bash
     git tag v1.0.1
     git push origin main --tags
     ```
   - 推送预发布 Tag（如 `v1.1.0-beta.1`）会自动发布到 Marketplace 的 `beta` 频道，并在 GitHub Releases 中标记为 Pre-release。

## 致谢与协议

- 配色方案与极简设计美学完全源自 **[Anthony Fu（antfu）](https://github.com/antfu)** 的开源项目 [antfu/vscode-theme-vitesse](https://github.com/antfu/vscode-theme-vitesse)（MIT 协议）。
- JetBrains Islands UI 移植版由 **[MasonFu](https://ixyz.org)** 维护。
- 本项目基于 [MIT License](LICENSE) 开源。
