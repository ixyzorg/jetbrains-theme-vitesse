package vitesse

/**
 * Generates JetBrains 2025.3+ Islands UI `.theme.json` files from a ResolvedVariant.
 * Aligns directly with official ManyIslandsDark / ManyIslandsLight theme architecture.
 */
object ThemeJsonGenerator {

    fun generate(v: ResolvedVariant): String {
        val fg = v.solid("foreground")
        val fgActive = v.solid("activeForeground")
        val fgSecondary = v.solid("secondaryForeground")
        val fgMuted = v.solid("ignored")
        val bg = v.bg
        val activeBg = v.activeBg
        val canvasBg = v.canvasBackground
        val altCanvasBg = v.altCanvasBackground
        val altToolWindowBg = v.altToolWindowBackground
        val popupBg = v.popupBackground
        val border = v.border
        val subtleBorder = v.subtleBorder
        val primary = v.primary

        val primaryHover = if (v.isDark) ColorMath.mix("#FFFFFF", primary, 0.14) else ColorMath.mix("#000000", primary, 0.12)
        val primaryPressed = if (v.isDark) ColorMath.mix("#000000", primary, 0.15) else ColorMath.mix("#000000", primary, 0.22)
        val primaryTextOnBg = if (v.isDark) "#121212" else "#FFFFFF"

        val selectionBg = if (v.isDark) ColorMath.mix(primary, bg, 0.24) else ColorMath.mix(primary, bg, 0.16)
        val selectionBgMuted = if (v.isDark) ColorMath.mix(primary, bg, 0.15) else ColorMath.mix(primary, bg, 0.10)
        val selectionBgInactive = if (v.isDark) ColorMath.mix(fg, bg, 0.10) else ColorMath.mix(fg, bg, 0.08)

        val tabSelectedBg = if (v.isDark) ColorMath.mix(primary, bg, 0.20) else ColorMath.mix(primary, bg, 0.12)
        val tabSelectedInactiveBg = activeBg
        val tabSelectedBorder = primary
        val tabSelectedInactiveBorder = subtleBorder

        val hoverOverlay = if (v.isDark) "#FFFFFF12" else "#0000000D"
        val pressedOverlay = if (v.isDark) "#FFFFFF22" else "#00000018"
        val scrollbarThumb = if (v.isDark) "#DEDCD524" else "#393A3424"
        val scrollbarThumbHover = if (v.isDark) "#DEDCD544" else "#393A3444"
        val transparent = ColorMath.withAlpha(canvasBg, "00")
        val focusRing = ColorMath.withAlpha(primary, "99")

        val red = v.solid("red")
        val orange = v.solid("orange")
        val yellow = v.solid("yellow")
        val green = v.solid("green")
        val cyan = v.solid("cyan")
        val blue = v.solid("blue")
        val magenta = v.solid("magenta")

        val errorBg = if (v.isDark) ColorMath.mix(red, bg, 0.18) else ColorMath.mix(red, bg, 0.12)
        val errorBorder = if (v.isDark) ColorMath.mix(red, bg, 0.45) else ColorMath.mix(red, bg, 0.35)
        val warningBg = if (v.isDark) ColorMath.mix(orange, bg, 0.18) else ColorMath.mix(orange, bg, 0.12)
        val warningBorder = if (v.isDark) ColorMath.mix(orange, bg, 0.45) else ColorMath.mix(orange, bg, 0.35)
        val successBg = if (v.isDark) ColorMath.mix(green, bg, 0.18) else ColorMath.mix(green, bg, 0.12)
        val successBorder = if (v.isDark) ColorMath.mix(green, bg, 0.45) else ColorMath.mix(green, bg, 0.35)
        val infoBg = if (v.isDark) ColorMath.mix(blue, bg, 0.18) else ColorMath.mix(blue, bg, 0.12)
        val infoBorder = if (v.isDark) ColorMath.mix(blue, bg, 0.45) else ColorMath.mix(blue, bg, 0.35)

        val controlBg = activeBg
        val controlBorder = subtleBorder
        val controlDisabledBorder = border
        val raisedBg = if (v.isDark) ColorMath.mix("#FFFFFF", activeBg, 0.06) else ColorMath.mix("#000000", activeBg, 0.04)
        val searchMatchStart = ColorMath.mix(yellow, bg, if (v.isDark) 0.42 else 0.45)
        val searchMatchEnd = ColorMath.mix(orange, bg, if (v.isDark) 0.42 else 0.45)

        val colors = linkedMapOf(
            "bg" to bg,
            "activeBg" to activeBg,
            "canvasBg" to canvasBg,
            "altCanvasBg" to altCanvasBg,
            "altToolWindowBg" to altToolWindowBg,
            "popupBg" to popupBg,
            "raisedBg" to raisedBg,
            "controlBg" to controlBg,
            "border" to border,
            "subtleBorder" to subtleBorder,
            "controlBorder" to controlBorder,
            "controlDisabledBorder" to controlDisabledBorder,
            "transparent" to transparent,

            "fg" to fg,
            "fgActive" to fgActive,
            "fgSecondary" to fgSecondary,
            "fgMuted" to fgMuted,

            "primary" to primary,
            "primaryHover" to primaryHover,
            "primaryPressed" to primaryPressed,
            "primaryTextOnBg" to primaryTextOnBg,
            "focusRing" to focusRing,

            "selectionBg" to selectionBg,
            "selectionBgMuted" to selectionBgMuted,
            "selectionBgInactive" to selectionBgInactive,
            "hoverOverlay" to hoverOverlay,
            "pressedOverlay" to pressedOverlay,

            "tabSelectedBg" to tabSelectedBg,
            "tabSelectedInactiveBg" to tabSelectedInactiveBg,
            "tabSelectedBorder" to tabSelectedBorder,
            "tabSelectedInactiveBorder" to tabSelectedInactiveBorder,
            "tabFileColorMask" to ColorMath.withAlpha(bg, "80"),

            "scrollbarThumb" to scrollbarThumb,
            "scrollbarThumbHover" to scrollbarThumbHover,

            "red" to red,
            "orange" to orange,
            "yellow" to yellow,
            "green" to green,
            "cyan" to cyan,
            "blue" to blue,
            "magenta" to magenta,

            "errorBg" to errorBg,
            "errorBorder" to errorBorder,
            "warningBg" to warningBg,
            "warningBorder" to warningBorder,
            "successBg" to successBg,
            "successBorder" to successBorder,
            "infoBg" to infoBg,
            "infoBorder" to infoBorder,

            "searchMatchStart" to searchMatchStart,
            "searchMatchEnd" to searchMatchEnd,
            "dragDropArea" to ColorMath.withAlpha(primary, "33"),
            "dragDropHint" to ColorMath.withAlpha(primary, "1A"),
            "dragDropButton" to ColorMath.withAlpha(primary, "70")
        )

        val ui = linkedMapOf<String, Any>(
            "*" to linkedMapOf(
                "background" to "bg",
                "foreground" to "fg",
                "borderColor" to "transparent",
                "disabledBackground" to "bg",
                "disabledForeground" to "fgMuted",
                "disabledText" to "fgMuted",
                "disabledBorderColor" to "controlDisabledBorder",
                "inactiveBackground" to "bg",
                "inactiveForeground" to "fgMuted",
                "infoForeground" to "fgSecondary",
                "acceleratorForeground" to "fgSecondary",
                "acceleratorSelectionForeground" to "fg",
                "shortcutForeground" to "fgSecondary",
                "selectionBackground" to "selectionBg",
                "lightSelectionBackground" to "selectionBgMuted",
                "selectionForeground" to "fg",
                "selectionInactiveBackground" to "selectionBgInactive",
                "selectionInactiveForeground" to "fgActive",
                "hoverBackground" to "hoverOverlay",
                "focusColor" to "focusRing",
                "underlineColor" to "primary",
                "inactiveUnderlineColor" to "subtleBorder",
                "separatorColor" to "subtleBorder",
                "separatorForeground" to "fgSecondary",
                "modifiedItemForeground" to "primary"
            ),

            // Core JetBrains 2025.3+ Islands UI architecture
            "Islands" to 1,
            "Island" to linkedMapOf(
                "arc" to 20,
                "arc.compact" to 16,
                "borderArcLength" to 14,
                "borderArcLength.compact" to 10,
                "borderWidth" to 6,
                "borderWidth.compact" to 4,
                "borderColor" to "bg",
                "inactiveAlpha" to 0.56,
                "toolWindowAlpha" to 0.2
            ),

            // Alternative contrast mode ("Different tool window background" in Islands settings)
            "alt" to linkedMapOf(
                "MainWindow.background" to "altCanvasBg",
                "MainToolbar.background" to "altCanvasBg",
                "ToolWindow.Stripe.background" to "altCanvasBg",
                "StatusBar.background" to "altCanvasBg",
                "ToolWindow.background" to "altToolWindowBg",
                "ToolWindow.Header.background" to "altToolWindowBg",
                "ToolWindow.Header.inactiveBackground" to "altToolWindowBg",
                "Island.borderColor" to "altToolWindowBg",
                "Borders.color" to "transparent",
                "Borders.ContrastBorderColor" to "transparent",
                "ToolWindow.Header.borderColor" to "transparent"
            ),

            "Borders.color" to "transparent",
            "Borders.ContrastBorderColor" to "transparent",
            "OnePixelDivider.background" to "transparent",

            "MainWindow.background" to "canvasBg",
            "MainWindow.Tab" to linkedMapOf(
                "background" to "canvasBg",
                "foreground" to "fgSecondary",
                "selectedBackground" to "bg",
                "selectedForeground" to "fg",
                "hoverBackground" to "hoverOverlay",
                "separatorColor" to "subtleBorder"
            ),

            "MainToolbar" to linkedMapOf(
                "background" to "canvasBg",
                "inactiveBackground" to "canvasBg",
                "borderColor" to "transparent",
                "separatorColor" to "subtleBorder",
                "Icon" to linkedMapOf(
                    "background" to "canvasBg",
                    "hoverBackground" to "hoverOverlay",
                    "pressedBackground" to "pressedOverlay"
                ),
                "Dropdown" to linkedMapOf(
                    "background" to "canvasBg",
                    "hoverBackground" to "hoverOverlay",
                    "pressedBackground" to "pressedOverlay",
                    "transparentHoverBackground" to "hoverOverlay"
                )
            ),

            "StatusBar" to linkedMapOf(
                "background" to "canvasBg",
                "borderColor" to "transparent",
                "topBorderWidth" to 0,
                "hoverBackground" to "hoverOverlay",
                "Widget" to linkedMapOf(
                    "foreground" to "fgActive",
                    "hoverBackground" to "hoverOverlay",
                    "pressedBackground" to "pressedOverlay",
                    "hoverForeground" to "fg"
                )
            ),

            "ToolWindow" to linkedMapOf(
                "background" to "bg",
                "borderColor" to "transparent",
                "Header" to linkedMapOf(
                    "background" to "bg",
                    "inactiveBackground" to "bg",
                    "borderColor" to "transparent"
                ),
                "HeaderTab" to linkedMapOf(
                    "selectedBackground" to "tabSelectedBg",
                    "selectedInactiveBackground" to "tabSelectedInactiveBg",
                    "hoverBackground" to "hoverOverlay",
                    "hoverInactiveBackground" to "hoverOverlay",
                    "underlineColor" to "primary",
                    "inactiveUnderlineColor" to "subtleBorder",
                    "underlinedTabBackground" to "tabSelectedBg",
                    "underlinedTabInactiveBackground" to "tabSelectedInactiveBg"
                ),
                "Button" to linkedMapOf(
                    "foreground" to "fgSecondary",
                    "hoverBackground" to "hoverOverlay",
                    "selectedBackground" to "primary",
                    "selectedForeground" to "primaryTextOnBg",
                    "DragAndDrop" to linkedMapOf(
                        "buttonDropBackground" to "dragDropButton",
                        "buttonDropBorderColor" to "primary",
                        "buttonFloatingBackground" to "raisedBg"
                    )
                ),
                "Stripe" to linkedMapOf(
                    "background" to "canvasBg",
                    "borderColor" to "transparent",
                    "separatorColor" to "subtleBorder",
                    "DragAndDrop" to linkedMapOf(
                        "separatorColor" to "primary"
                    )
                ),
                "DragAndDrop" to linkedMapOf(
                    "areaBackground" to "dragDropArea",
                    "hintBackground" to "dragDropHint"
                )
            ),

            "EditorTabs" to linkedMapOf(
                "background" to "bg",
                "hoverBackground" to "hoverOverlay",
                "hoverInactiveBackground" to "hoverOverlay",
                "inactiveColoredFileBackground" to "tabFileColorMask",
                "underTabsBorderColor" to "transparent",
                "underlinedBorderColor" to "tabSelectedBorder",
                "underlinedTabBackground" to "tabSelectedBg",
                "underlinedTabForeground" to "fg",
                "inactiveUnderlinedTabBorderColor" to "tabSelectedInactiveBorder",
                "inactiveUnderlinedTabBackground" to "tabSelectedInactiveBg",
                "underlineHeight" to 3,
                "underlineArc" to 4
            ),

            "DefaultTabs" to linkedMapOf(
                "background" to "bg",
                "borderColor" to "transparent",
                "hoverBackground" to "hoverOverlay",
                "underlineColor" to "primary",
                "inactiveUnderlineColor" to "subtleBorder",
                "underlinedTabBackground" to "tabSelectedBg",
                "underlinedTabForeground" to "fg"
            ),

            "Editor" to linkedMapOf(
                "background" to "bg",
                "foreground" to "fg",
                "shortcutForeground" to "primary",
                "SearchField" to linkedMapOf(
                    "background" to "activeBg",
                    "borderColor" to "subtleBorder"
                ),
                "Toolbar" to linkedMapOf(
                    "borderColor" to "transparent"
                ),
                "ToolTip" to linkedMapOf(
                    "background" to "popupBg",
                    "foreground" to "fg",
                    "border" to "subtleBorder",
                    "errorBackground" to "errorBg",
                    "errorBorder" to "errorBorder",
                    "warningBackground" to "warningBg",
                    "warningBorder" to "warningBorder",
                    "successBackground" to "successBg",
                    "successBorder" to "successBorder",
                    "iconHoverBackground" to "hoverOverlay",
                    "selectionBackground" to "selectionBg"
                )
            ),

            "EditorPane" to linkedMapOf(
                "background" to "bg",
                "inactiveBackground" to "bg",
                "caretForeground" to "primary"
            ),

            "ActionButton" to linkedMapOf(
                "hoverBackground" to "hoverOverlay",
                "hoverBorderColor" to "transparent",
                "pressedBackground" to "pressedOverlay",
                "pressedBorderColor" to "transparent",
                "focusedBorderColor" to "focusRing",
                "hoverSeparatorColor" to "subtleBorder"
            ),

            "Button" to linkedMapOf(
                "background" to "bg",
                "foreground" to "fg",
                "startBackground" to "controlBg",
                "endBackground" to "controlBg",
                "startBorderColor" to "controlBorder",
                "endBorderColor" to "controlBorder",
                "focusedBorderColor" to "focusRing",
                "disabledBorderColor" to "controlDisabledBorder",
                "disabledText" to "fgMuted",
                "shadowColor" to "transparent",
                "default" to linkedMapOf(
                    "foreground" to "primaryTextOnBg",
                    "startBackground" to "primary",
                    "endBackground" to "primary",
                    "startBorderColor" to "primary",
                    "endBorderColor" to "primary",
                    "focusColor" to "focusRing",
                    "focusedBorderColor" to "primaryHover",
                    "shadowColor" to "transparent"
                )
            ),

            "Component" to linkedMapOf(
                "focusColor" to "focusRing",
                "focusedBorderColor" to "primary",
                "borderColor" to "controlBorder",
                "disabledBorderColor" to "controlDisabledBorder",
                "hoverIconColor" to "fg",
                "iconColor" to "fgSecondary",
                "infoForeground" to "fgSecondary",
                "errorFocusColor" to "red",
                "inactiveErrorFocusColor" to "errorBorder",
                "warningFocusColor" to "orange",
                "inactiveWarningFocusColor" to "warningBorder"
            ),

            "CheckBox" to linkedMapOf(
                "background" to "bg",
                "foreground" to "fg",
                "select" to "primary",
                "disabledText" to "fgMuted"
            ),

            "ComboBox" to linkedMapOf(
                "background" to "controlBg",
                "nonEditableBackground" to "controlBg",
                "foreground" to "fg",
                "selectionBackground" to "selectionBg",
                "selectionForeground" to "fg",
                "ArrowButton" to linkedMapOf(
                    "background" to "controlBg",
                    "nonEditableBackground" to "controlBg",
                    "iconColor" to "fgSecondary",
                    "disabledIconColor" to "fgMuted"
                )
            ),

            "TextField" to linkedMapOf(
                "background" to "controlBg",
                "foreground" to "fg",
                "caretForeground" to "primary",
                "selectionBackground" to "selectionBg",
                "selectionForeground" to "fg"
            ),

            "TextArea" to linkedMapOf(
                "background" to "controlBg",
                "foreground" to "fg",
                "caretForeground" to "primary",
                "selectionBackground" to "selectionBg",
                "selectionForeground" to "fg"
            ),

            "Link" to linkedMapOf(
                "activeForeground" to "primary",
                "hoverForeground" to "primaryHover",
                "pressedForeground" to "primaryPressed",
                "visitedForeground" to "primary",
                "secondaryForeground" to "fgSecondary",
                "focusedBorderColor" to "focusRing"
            ),

            "Label" to linkedMapOf(
                "foreground" to "fg",
                "disabledForeground" to "fgMuted",
                "infoForeground" to "fgSecondary",
                "errorForeground" to "red",
                "warningForeground" to "orange",
                "successForeground" to "green"
            ),

            "Tree" to linkedMapOf(
                "background" to "bg",
                "foreground" to "fgActive",
                "selectionBackground" to "selectionBg",
                "selectionForeground" to "fg",
                "selectionInactiveBackground" to "selectionBgInactive",
                "selectionInactiveForeground" to "fgActive",
                "hoverBackground" to "hoverOverlay",
                "hoverInactiveBackground" to "hoverOverlay",
                "modifiedItemForeground" to "primary",
                "hash" to "subtleBorder"
            ),

            "List" to linkedMapOf(
                "background" to "bg",
                "foreground" to "fg",
                "selectionBackground" to "selectionBg",
                "selectionForeground" to "fg",
                "selectionInactiveBackground" to "selectionBgInactive",
                "selectionInactiveForeground" to "fgActive",
                "hoverBackground" to "hoverOverlay",
                "hoverInactiveBackground" to "hoverOverlay"
            ),

            "Table" to linkedMapOf(
                "background" to "bg",
                "foreground" to "fg",
                "stripeColor" to "activeBg",
                "gridColor" to "subtleBorder",
                "selectionBackground" to "selectionBg",
                "selectionForeground" to "fg",
                "selectionInactiveBackground" to "selectionBgInactive",
                "selectionInactiveForeground" to "fgActive",
                "hoverBackground" to "hoverOverlay",
                "hoverInactiveBackground" to "hoverOverlay",
                "lightSelectionBackground" to "selectionBgMuted",
                "lightSelectionForeground" to "fg"
            ),

            "TableHeader" to linkedMapOf(
                "background" to "bg",
                "foreground" to "fgSecondary",
                "bottomSeparatorColor" to "subtleBorder",
                "separatorColor" to "subtleBorder"
            ),

            "Popup" to linkedMapOf(
                "background" to "popupBg",
                "borderColor" to "subtleBorder",
                "inactiveBorderColor" to "border",
                "innerBorderColor" to "subtleBorder",
                "paintBorder" to true,
                "Header" to linkedMapOf(
                    "activeBackground" to "popupBg",
                    "inactiveBackground" to "popupBg",
                    "activeForeground" to "fg",
                    "inactiveForeground" to "fgSecondary"
                ),
                "Advertiser" to linkedMapOf(
                    "background" to "activeBg",
                    "foreground" to "fgSecondary",
                    "borderColor" to "subtleBorder"
                ),
                "Toolbar" to linkedMapOf(
                    "background" to "popupBg",
                    "borderColor" to "subtleBorder"
                )
            ),

            "PopupMenu" to linkedMapOf(
                "background" to "popupBg",
                "foreground" to "fg",
                "selectionBackground" to "selectionBg",
                "selectionForeground" to "fg",
                "borderColor" to "subtleBorder"
            ),

            "Menu" to linkedMapOf(
                "background" to "popupBg",
                "foreground" to "fg",
                "selectionBackground" to "selectionBg",
                "selectionForeground" to "fg",
                "separatorColor" to "subtleBorder"
            ),

            "MenuItem" to linkedMapOf(
                "background" to "popupBg",
                "foreground" to "fg",
                "selectionBackground" to "selectionBg",
                "selectionForeground" to "fg",
                "acceleratorForeground" to "fgSecondary",
                "disabledForeground" to "fgMuted"
            ),

            "CompletionPopup" to linkedMapOf(
                "background" to "popupBg",
                "foreground" to "fg",
                "selectionBackground" to "selectionBg",
                "selectionInactiveBackground" to "selectionBgInactive",
                "matchForeground" to "primary",
                "Advertiser" to linkedMapOf(
                    "background" to "activeBg",
                    "foreground" to "fgSecondary"
                )
            ),

            "ParameterInfo" to linkedMapOf(
                "background" to "popupBg",
                "borderColor" to "subtleBorder",
                "foreground" to "fg",
                "currentOverloadBackground" to "selectionBg",
                "currentParameterForeground" to "primary",
                "disabledForeground" to "fgMuted",
                "infoForeground" to "fgSecondary",
                "lineSeparatorColor" to "subtleBorder"
            ),

            "SearchEverywhere" to linkedMapOf(
                "Header" to linkedMapOf(
                    "background" to "popupBg"
                ),
                "SearchField" to linkedMapOf(
                    "background" to "popupBg",
                    "borderColor" to "subtleBorder",
                    "infoForeground" to "fgSecondary"
                ),
                "Tab" to linkedMapOf(
                    "selectedBackground" to "tabSelectedBg",
                    "selectedForeground" to "fg"
                ),
                "List" to linkedMapOf(
                    "separatorColor" to "subtleBorder",
                    "separatorForeground" to "fgSecondary"
                ),
                "Advertiser" to linkedMapOf(
                    "background" to "activeBg",
                    "foreground" to "fgSecondary",
                    "borderColor" to "subtleBorder"
                )
            ),

            "SearchMatch" to linkedMapOf(
                "startBackground" to "searchMatchStart",
                "endBackground" to "searchMatchEnd"
            ),

            "Notification" to linkedMapOf(
                "background" to "popupBg",
                "foreground" to "fg",
                "borderColor" to "subtleBorder",
                "errorBackground" to "errorBg",
                "errorBorderColor" to "errorBorder",
                "errorForeground" to "fg",
                "warningBackground" to "warningBg",
                "warningBorderColor" to "warningBorder",
                "warningForeground" to "fg",
                "ToolWindow" to linkedMapOf(
                    "informativeBackground" to "infoBg",
                    "informativeBorderColor" to "infoBorder",
                    "informativeForeground" to "fg",
                    "warningBackground" to "warningBg",
                    "warningBorderColor" to "warningBorder",
                    "warningForeground" to "fg",
                    "errorBackground" to "errorBg",
                    "errorBorderColor" to "errorBorder",
                    "errorForeground" to "fg"
                )
            ),

            "Panel" to linkedMapOf(
                "background" to "bg",
                "foreground" to "fg"
            ),

            "TabbedPane" to linkedMapOf(
                "background" to "bg",
                "foreground" to "fgActive",
                "hoverColor" to "hoverOverlay",
                "focusColor" to "tabSelectedBg",
                "underlineColor" to "primary",
                "contentAreaColor" to "subtleBorder",
                "disabledForeground" to "fgMuted"
            ),

            "ProgressBar" to linkedMapOf(
                "progressColor" to "primary",
                "indeterminateStartColor" to "primary",
                "indeterminateEndColor" to "cyan",
                "trackColor" to "subtleBorder",
                "failedColor" to "red",
                "failedEndColor" to "errorBorder",
                "passedColor" to "green",
                "passedEndColor" to "successBorder"
            ),

            "ScrollBar" to linkedMapOf(
                "background" to "bg",
                "thumbColor" to "scrollbarThumb",
                "hoverThumbColor" to "scrollbarThumbHover",
                "thumbBorderColor" to "transparent",
                "hoverThumbBorderColor" to "transparent",
                "trackColor" to "transparent",
                "hoverTrackColor" to "transparent",
                "Mac" to linkedMapOf(
                    "thumbColor" to "scrollbarThumb",
                    "hoverThumbColor" to "scrollbarThumbHover",
                    "thumbBorderColor" to "transparent",
                    "hoverThumbBorderColor" to "transparent",
                    "Transparent" to linkedMapOf(
                        "thumbColor" to "scrollbarThumb",
                        "hoverThumbColor" to "scrollbarThumbHover",
                        "thumbBorderColor" to "transparent",
                        "hoverThumbBorderColor" to "transparent"
                    )
                )
            ),

            "Counter" to linkedMapOf(
                "background" to "primary",
                "foreground" to "primaryTextOnBg"
            ),

            "Plugins" to linkedMapOf(
                "background" to "bg",
                "borderColor" to "subtleBorder",
                "hoverBackground" to "hoverOverlay",
                "lightSelectionBackground" to "selectionBgMuted",
                "SectionHeader" to linkedMapOf(
                    "background" to "activeBg",
                    "foreground" to "fgSecondary"
                ),
                "Tab" to linkedMapOf(
                    "selectedBackground" to "tabSelectedBg",
                    "selectedForeground" to "fg",
                    "hoverBackground" to "hoverOverlay"
                ),
                "Button" to linkedMapOf(
                    "installBackground" to "primary",
                    "installForeground" to "primaryTextOnBg",
                    "installBorderColor" to "primary",
                    "installFillBackground" to "primary",
                    "installFillForeground" to "primaryTextOnBg",
                    "updateBackground" to "blue",
                    "updateForeground" to "primaryTextOnBg",
                    "updateBorderColor" to "blue"
                )
            ),

            "SegmentedButton" to linkedMapOf(
                "focusedSelectedButtonColor" to "tabSelectedBg",
                "selectedButtonColor" to "activeBg",
                "selectedStartBorderColor" to "primary",
                "selectedEndBorderColor" to "primary"
            ),

            "Separator" to linkedMapOf(
                "separatorColor" to "subtleBorder"
            ),

            "SidePanel" to linkedMapOf(
                "background" to "bg"
            ),

            "SplitPane" to linkedMapOf(
                "highlight" to "subtleBorder"
            ),

            "TitlePane" to linkedMapOf(
                "background" to "canvasBg",
                "inactiveBackground" to "canvasBg",
                "infoForeground" to "fgSecondary",
                "inactiveInfoForeground" to "fgMuted"
            ),

            "ToggleButton" to linkedMapOf(
                "onBackground" to "primary",
                "onForeground" to "primaryTextOnBg",
                "offBackground" to "raisedBg",
                "offForeground" to "fgSecondary",
                "buttonColor" to "fg"
            ),

            "ToolTip" to linkedMapOf(
                "background" to "popupBg",
                "foreground" to "fg",
                "borderColor" to "subtleBorder",
                "shortcutForeground" to "fgSecondary"
            ),

            "ValidationTooltip" to linkedMapOf(
                "errorBackground" to "errorBg",
                "errorBorderColor" to "errorBorder",
                "warningBackground" to "warningBg",
                "warningBorderColor" to "warningBorder"
            ),

            "VersionControl" to linkedMapOf(
                "GitLog" to linkedMapOf(
                    "headIconColor" to "yellow",
                    "localBranchIconColor" to "green",
                    "remoteBranchIconColor" to "blue",
                    "tagIconColor" to "orange",
                    "otherIconColor" to "cyan"
                ),
                "Log" to linkedMapOf(
                    "Commit" to linkedMapOf(
                        "currentBranchBackground" to "activeBg",
                        "hoveredBackground" to "hoverOverlay",
                        "unmatchedForeground" to "fgMuted"
                    )
                ),
                "RefLabel" to linkedMapOf(
                    "backgroundBase" to "activeBg",
                    "foreground" to "fg"
                )
            ),

            "WelcomeScreen" to linkedMapOf(
                "background" to "canvasBg",
                "SidePanel.background" to "bg",
                "Details.background" to "bg",
                "separatorColor" to "subtleBorder",
                "Projects" to linkedMapOf(
                    "background" to "bg",
                    "selectionBackground" to "selectionBg",
                    "selectionInactiveBackground" to "selectionBgInactive",
                    "actions.background" to "activeBg",
                    "actions.selectionBackground" to "selectionBg"
                )
            ),

            "FileColor" to linkedMapOf(
                "Yellow" to ColorMath.mix(yellow, bg, if (v.isDark) 0.14 else 0.18),
                "Green" to ColorMath.mix(green, bg, if (v.isDark) 0.14 else 0.18),
                "Blue" to ColorMath.mix(blue, bg, if (v.isDark) 0.14 else 0.18),
                "Violet" to ColorMath.mix(magenta, bg, if (v.isDark) 0.14 else 0.18),
                "Orange" to ColorMath.mix(orange, bg, if (v.isDark) 0.14 else 0.18),
                "Rose" to ColorMath.mix(red, bg, if (v.isDark) 0.14 else 0.18)
            )
        )

        val iconPalette = linkedMapOf(
            "Actions.Grey" to fgSecondary,
            "Actions.GreyInline" to fgMuted,
            "Actions.GreyInline.Dark" to fgMuted,
            "Actions.Red" to red,
            "Actions.Yellow" to yellow,
            "Actions.Green" to green,
            "Actions.Blue" to blue,
            "Objects.Grey" to fgSecondary,
            "Objects.RedStatus" to red,
            "Objects.Red" to red,
            "Objects.Pink" to magenta,
            "Objects.Yellow" to yellow,
            "Objects.YellowDark" to orange,
            "Objects.Green" to green,
            "Objects.Blue" to blue,
            "Objects.Purple" to v.solid("class"),
            "Objects.BlackText" to fg,
            "Checkbox.Background.Default" to controlBg,
            "Checkbox.Background.Selected" to primary,
            "Checkbox.Border.Default" to controlBorder,
            "Checkbox.Border.Selected" to primary,
            "Checkbox.Foreground.Selected" to primaryTextOnBg,
            "Checkbox.Focus.Thin.Default" to focusRing,
            "Checkbox.Focus.Thin.Selected" to focusRing,
            "#CED0D6" to fgActive
        )

        val root = linkedMapOf<String, Any>(
            "name" to v.name,
            "dark" to v.isDark,
            "author" to v.author,
            "parentTheme" to v.parentTheme,
            "editorScheme" to "/themes/${v.id}.xml",
            "colors" to colors,
            "ui" to ui,
            "icons" to linkedMapOf("ColorPalette" to iconPalette)
        )

        return MiniJson.stringify(root, indent = 2)
    }
}
