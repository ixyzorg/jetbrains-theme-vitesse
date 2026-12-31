package vitesse

/**
 * Generates JetBrains Editor Color Scheme XML files (version 142) faithfully
 * translating Vitesse semantic & TextMate scopes across General, Java, Kotlin,
 * TypeScript/JavaScript/JSX, Vue, HTML/XML, CSS/Sass, JSON, YAML, Markdown,
 * SQL, Diff/VCS, Log, and ANSI 16-color Terminal.
 */
object ColorSchemeXmlGenerator {

    private data class Attr(
        val fg: String? = null,
        val bg: String? = null,
        val fontType: Int? = null,          // 1 = bold, 2 = italic, 3 = bold+italic
        val effectColor: String? = null,
        val effectType: Int? = null,        // 1 = underline, 2 = underwave, 3 = strikeout, 5 = dotted
        val errorStripe: String? = null,
        val baseAttributes: String? = null
    )

    fun generate(v: ResolvedVariant): String {
        val bg = v.bg
        val activeBg = v.activeBg

        // Core Vitesse syntax colors (all converted to opaque 6-digit lowercase hex)
        val cBg = v.xml("background")
        val cActiveBg = v.xml("activeBackground")
        val cPopupBg = v.xmlHex(v.popupBackground)
        val cFg = v.xml("foreground")
        val cActiveFg = v.xml("activeForeground")
        val cSecondaryFg = v.xml("secondaryForeground")
        val cIgnored = v.xml("ignored")
        val cPrimary = v.xml("primary")
        val cBorder = v.xmlHex(v.subtleBorder)

        val cComment = v.xml("comment")
        val cString = v.xml("string")
        val cVariable = v.xml("variable")
        val cKeyword = v.xml("keyword")
        val cNumber = v.xml("number")
        val cBoolean = v.xml("boolean")
        val cOperator = v.xml("operator")
        val cFunction = v.xml("function")
        val cConstant = v.xml("constant")
        val cClass = v.xml("class")
        val cInterface = v.xml("interface")
        val cType = v.xml("type")
        val cBuiltin = v.xml("builtin")
        val cProperty = v.xml("property")
        val cNamespace = v.xml("namespace")
        val cPunctuation = v.xml("punctuation")
        val cDecorator = v.xml("decorator")
        val cRegex = v.xml("regex")

        val cGreen = v.xml("green")
        val cCyan = v.xml("cyan")
        val cBlue = v.xml("blue")
        val cRed = v.xml("red")
        val cOrange = v.xml("orange")
        val cYellow = v.xml("yellow")
        val cMagenta = v.xml("magenta")

        // Derived editor surfaces matching antfu/vscode-theme-vitesse/scripts/theme.ts
        val cSelectionBg = if (v.id == "vitesse-black") {
            ColorMath.mix("#EEEEEE", bg, 0.14).removePrefix("#").lowercase()
        } else {
            v.xml("selectionBackground")
        }
        val cIndentGuide = v.xmlHex(if (v.isDark) "#FFFFFF15" else "#00000015")
        val cIndentGuideSelected = v.xmlHex(if (v.isDark) "#FFFFFF30" else "#00000030")
        val cFoldBg = v.xmlHex(if (v.isDark) "#EEEEEE10" else "#22222210")
        val cBracketMatchBg = v.xmlHex(if (v.isDark) "#4D937528" else "#1C6B4822")
        val cWordHighlightBg = v.xmlHex(if (v.isDark) "#4D93751F" else "#1C6B4816")
        val cWordHighlightWriteBg = v.xmlHex(if (v.isDark) "#C98A7D26" else "#B569591F")
        val cFindMatchBg = v.xmlHex(if (v.isDark) "#E6CC7730" else "#E6CC7755")
        val cFindMatchWriteBg = v.xmlHex(if (v.isDark) "#D4976C38" else "#D4976C55")
        val cInjectedBg = v.xmlHex(if (v.isDark) "#FFFFFF08" else "#00000006")
        val cInlayBg = ColorMath.mix(v.solid("foreground"), bg, if (v.isDark) 0.06 else 0.05).removePrefix("#").lowercase()
        val cSmartCastBg = ColorMath.mix(v.solid("green"), bg, if (v.isDark) 0.12 else 0.09).removePrefix("#").lowercase()
        val cUnused = ColorMath.mix(v.solid("foreground"), bg, if (v.isDark) 0.50 else 0.52).removePrefix("#").lowercase()
        val cBreakpointBg = ColorMath.mix(v.solid("red"), bg, if (v.isDark) 0.13 else 0.09).removePrefix("#").lowercase()
        val cExecPointBg = ColorMath.mix(v.solid("blue"), bg, if (v.isDark) 0.22 else 0.15).removePrefix("#").lowercase()
        val cNotTopFrameBg = ColorMath.mix(v.solid("cyan"), bg, if (v.isDark) 0.14 else 0.10).removePrefix("#").lowercase()
        val cSmartStepTargetBg = ColorMath.mix(v.solid("primary"), bg, if (v.isDark) 0.18 else 0.12).removePrefix("#").lowercase()
        val cSmartStepSelBg = ColorMath.mix(v.solid("primary"), bg, if (v.isDark) 0.30 else 0.20).removePrefix("#").lowercase()

        // Diff backgrounds derived from Vitesse diffEditor.*TextBackground
        val cDiffInserted = v.xmlHex(if (v.isDark) "#4D937538" else "#1C6B4826")
        val cDiffDeleted = v.xmlHex(if (v.isDark) "#AB595938" else "#AB59592C")
        val cDiffModified = v.xmlHex(if (v.isDark) "#6394BF33" else "#296AA322")
        val cDiffConflict = v.xmlHex(if (v.isDark) "#D4976C3B" else "#A65E2B2A")

        // Editor <colors>
        val colors = linkedMapOf(
            "ADDED_LINES_COLOR" to cGreen,
            "ANNOTATIONS_COLOR" to cSecondaryFg,
            "ANNOTATIONS_LAST_COMMIT_COLOR" to cFg,
            "BORDER_LINES_COLOR" to cBg,
            "BREADCRUMBS_BORDER_COLOR" to cBg,
            "CARET_COLOR" to cPrimary,
            "CARET_ROW_COLOR" to cActiveBg,
            "CONSOLE_BACKGROUND_KEY" to cBg,
            "DELETED_LINES_COLOR" to cRed,
            "DIFF_SEPARATORS_BACKGROUND" to cActiveBg,
            "DOCUMENTATION_COLOR" to cPopupBg,
            "DOC_COMMENT_GUIDE" to cIndentGuide,
            "DOC_COMMENT_LINK" to cPrimary,
            "EDITOR_GUTTER_BACKGROUND" to cBg,
            "ERROR_HINT" to cRed,
            "FILESTATUS_ADDED" to cGreen,
            "FILESTATUS_COPIED" to cGreen,
            "FILESTATUS_DELETED" to cRed,
            "FILESTATUS_HIJACKED" to cMagenta,
            "FILESTATUS_IDEA_FILESTATUS_DELETED_FROM_FILE_SYSTEM" to cRed,
            "FILESTATUS_IDEA_FILESTATUS_IGNORED" to cIgnored,
            "FILESTATUS_IDEA_FILESTATUS_MERGED_WITH_BOTH_CONFLICTS" to cOrange,
            "FILESTATUS_IDEA_FILESTATUS_MERGED_WITH_CONFLICTS" to cOrange,
            "FILESTATUS_IDEA_FILESTATUS_MERGED_WITH_PROPERTY_CONFLICTS" to cOrange,
            "FILESTATUS_MERGED" to cMagenta,
            "FILESTATUS_MODIFIED" to cBlue,
            "FILESTATUS_NOT_CHANGED_IMMEDIATE" to cBlue,
            "FILESTATUS_NOT_CHANGED_RECURSIVE" to cBlue,
            "FILESTATUS_OBSOLETE" to cIgnored,
            "FILESTATUS_RENAMED" to cCyan,
            "FILESTATUS_SUPPRESSED" to cIgnored,
            "FILESTATUS_SWITCHED" to cOrange,
            "FILESTATUS_UNKNOWN" to cCyan,
            "FOLDED_TEXT_BORDER_COLOR" to cBorder,
            "GUTTER_BACKGROUND" to cBg,
            "HINT_BORDER" to cBorder,
            "INDENT_GUIDE" to cBg,
            "INFORMATION_HINT" to cPopupBg,
            "LINE_NUMBERS_COLOR" to cIgnored,
            "LINE_NUMBER_ON_CARET_ROW_COLOR" to cActiveFg,
            "LOOKUP_COLOR" to cPopupBg,
            "METHOD_SEPARATORS_COLOR" to cBorder,
            "MODIFIED_LINES_COLOR" to cBlue,
            "NOTIFICATION_BACKGROUND" to cPopupBg,
            "PROMOTION_PANE" to cActiveBg,
            "QUESTION_HINT" to cPopupBg,
            "RECENT_LOCATIONS_SELECTION" to cActiveBg,
            "RIGHT_MARGIN_COLOR" to cBg,
            "SELECTED_INDENT_GUIDE" to cIndentGuideSelected,
            "SELECTED_TEARLINE_COLOR" to cBg,
            "SELECTION_BACKGROUND" to cSelectionBg,
            "SELECTION_FOREGROUND" to cFg,
            "SEPARATOR_ABOVE_COLOR" to cBg,
            "SEPARATOR_BELOW_COLOR" to cBg,
            "SOFT_WRAP_SIGN_COLOR" to cIgnored,
            "STICKY_LINES_BACKGROUND" to cActiveBg,
            "STICKY_LINES_BORDER_COLOR" to cBg,
            "STICKY_LINES_HOVERED_COLOR" to cActiveBg,
            "TEARLINE_COLOR" to cBg,
            "VCS_ANNOTATIONS_COLOR_1" to ColorMath.mix(v.solid("green"), bg, 0.16).removePrefix("#").lowercase(),
            "VCS_ANNOTATIONS_COLOR_2" to ColorMath.mix(v.solid("blue"), bg, 0.16).removePrefix("#").lowercase(),
            "VCS_ANNOTATIONS_COLOR_3" to ColorMath.mix(v.solid("cyan"), bg, 0.16).removePrefix("#").lowercase(),
            "VCS_ANNOTATIONS_COLOR_4" to ColorMath.mix(v.solid("orange"), bg, 0.16).removePrefix("#").lowercase(),
            "VCS_ANNOTATIONS_COLOR_5" to ColorMath.mix(v.solid("magenta"), bg, 0.16).removePrefix("#").lowercase(),
            "VISUAL_INDENT_GUIDE" to cBg,
            "WHITESPACES" to cIndentGuide,
            "WHITESPACES_MODIFIED_LINES_COLOR" to cCyan
        )

        val attrs = linkedMapOf(
            // ========================
            // 1. Base & General Editor
            // ========================
            "TEXT" to Attr(fg = cFg, bg = cBg),
            "DEFAULT_IDENTIFIER" to Attr(fg = cVariable),
            "DEFAULT_KEYWORD" to Attr(fg = cKeyword),
            "DEFAULT_STRING" to Attr(fg = cString),
            "DEFAULT_VALID_STRING_ESCAPE" to Attr(fg = cYellow),
            "DEFAULT_INVALID_STRING_ESCAPE" to Attr(fg = cRed, effectColor = cRed, effectType = 2),
            "DEFAULT_NUMBER" to Attr(fg = cNumber),
            "DEFAULT_CONSTANT" to Attr(fg = cConstant),
            "DEFAULT_OPERATION_SIGN" to Attr(fg = cOperator),
            "DEFAULT_BRACES" to Attr(fg = cPunctuation),
            "DEFAULT_BRACKETS" to Attr(fg = cPunctuation),
            "DEFAULT_PARENTHS" to Attr(fg = cPunctuation),
            "DEFAULT_COMMA" to Attr(fg = cPunctuation),
            "DEFAULT_DOT" to Attr(fg = cPunctuation),
            "DEFAULT_SEMICOLON" to Attr(fg = cPunctuation),
            "DEFAULT_LINE_COMMENT" to Attr(fg = cComment, fontType = 2),
            "DEFAULT_BLOCK_COMMENT" to Attr(fg = cComment, fontType = 2),
            "DEFAULT_DOC_COMMENT" to Attr(fg = cComment, fontType = 2),
            "DEFAULT_DOC_COMMENT_TAG" to Attr(fg = cKeyword, fontType = 2),
            "DEFAULT_DOC_COMMENT_TAG_VALUE" to Attr(fg = cVariable, fontType = 2),
            "DEFAULT_DOC_MARKUP" to Attr(fg = cProperty),
            "DEFAULT_CLASS_NAME" to Attr(fg = cClass),
            "DEFAULT_CLASS_REFERENCE" to Attr(fg = cClass),
            "DEFAULT_INTERFACE_NAME" to Attr(fg = cInterface),
            "DEFAULT_FUNCTION_DECLARATION" to Attr(fg = cFunction),
            "DEFAULT_FUNCTION_CALL" to Attr(fg = cFunction),
            "DEFAULT_PARAMETER" to Attr(fg = cFg),
            "DEFAULT_LOCAL_VARIABLE" to Attr(fg = cVariable),
            "DEFAULT_GLOBAL_VARIABLE" to Attr(fg = cVariable),
            "DEFAULT_INSTANCE_FIELD" to Attr(fg = cProperty),
            "DEFAULT_STATIC_FIELD" to Attr(fg = cConstant),
            "DEFAULT_STATIC_METHOD" to Attr(fg = cFunction),
            "DEFAULT_INSTANCE_METHOD" to Attr(fg = cFunction),
            "DEFAULT_METADATA" to Attr(fg = cDecorator),
            "DEFAULT_LABEL" to Attr(fg = cNamespace),
            "DEFAULT_TAG" to Attr(fg = cPunctuation),
            "DEFAULT_ATTRIBUTE" to Attr(fg = cVariable),
            "DEFAULT_ENTITY" to Attr(fg = cConstant),
            "DEFAULT_PREDEFINED_SYMBOL" to Attr(fg = cBuiltin),
            "DEFAULT_TEMPLATE_LANGUAGE_COLOR" to Attr(bg = cActiveBg),
            "DEFAULT_REASSIGNED_LOCAL_VARIABLE" to Attr(fg = cVariable, effectColor = cPunctuation, effectType = 1),
            "DEFAULT_REASSIGNED_PARAMETER" to Attr(fg = cFg, effectColor = cPunctuation, effectType = 1),

            // Editor highlights, diagnostics, inlays
            "BAD_CHARACTER" to Attr(fg = cRed, effectColor = cRed, effectType = 2),
            "ERRORS_ATTRIBUTES" to Attr(effectColor = cRed, effectType = 2, errorStripe = cRed),
            "WARNING_ATTRIBUTES" to Attr(effectColor = cOrange, effectType = 2, errorStripe = cOrange),
            "WEAK_WARNING_ATTRIBUTES" to Attr(effectColor = cYellow, effectType = 2, errorStripe = cYellow),
            "INFO_ATTRIBUTES" to Attr(effectColor = cBlue, effectType = 2, errorStripe = cBlue),
            "NOT_USED_ELEMENT_ATTRIBUTES" to Attr(fg = cUnused),
            "DEPRECATED_ATTRIBUTES" to Attr(effectColor = cSecondaryFg, effectType = 3),
            "MARKED_FOR_REMOVAL_ATTRIBUTES" to Attr(effectColor = cRed, effectType = 3),
            "WRONG_REFERENCES_ATTRIBUTES" to Attr(fg = cRed),
            "UNMATCHED_BRACE_ATTRIBUTES" to Attr(fg = cRed, fontType = 1),
            "MATCHED_BRACE_ATTRIBUTES" to Attr(bg = cBracketMatchBg, fontType = 1),
            "IDENTIFIER_UNDER_CARET_ATTRIBUTES" to Attr(bg = cWordHighlightBg, errorStripe = cPrimary),
            "WRITE_IDENTIFIER_UNDER_CARET_ATTRIBUTES" to Attr(bg = cWordHighlightWriteBg, errorStripe = cString),
            "SEARCH_RESULT_ATTRIBUTES" to Attr(bg = cFindMatchBg, errorStripe = cYellow),
            "WRITE_SEARCH_RESULT_ATTRIBUTES" to Attr(bg = cFindMatchWriteBg, errorStripe = cOrange),
            "TEXT_SEARCH_RESULT_ATTRIBUTES" to Attr(bg = cFindMatchBg, effectColor = cYellow, errorStripe = cYellow),
            "FOLDED_TEXT_ATTRIBUTES" to Attr(fg = cSecondaryFg, bg = cFoldBg),
            "HYPERLINK_ATTRIBUTES" to Attr(fg = cPrimary, effectColor = cPrimary, effectType = 1),
            "FOLLOWED_HYPERLINK_ATTRIBUTES" to Attr(fg = cPrimary, effectColor = cPrimary, effectType = 1),
            "INJECTED_LANGUAGE_FRAGMENT" to Attr(bg = cInjectedBg),
            "TODO_DEFAULT_ATTRIBUTES" to Attr(fg = cYellow, fontType = 3, errorStripe = cYellow),
            "INLAY_DEFAULT" to Attr(fg = cPunctuation, bg = cInlayBg),
            "INLAY_TEXT_WITHOUT_BACKGROUND" to Attr(fg = cPunctuation),
            "INLINE_PARAMETER_HINT" to Attr(fg = cPunctuation, bg = cInlayBg),
            "INLINE_PARAMETER_HINT_CURRENT" to Attr(fg = cFg, bg = cSelectionBg),
            "INLINE_PARAMETER_HINT_HIGHLIGHTED" to Attr(fg = cActiveFg, bg = cActiveBg),
            "LINE_FULL_COVERAGE" to Attr(fg = cGreen, fontType = 1),
            "LINE_PARTIAL_COVERAGE" to Attr(fg = cYellow, fontType = 1),
            "LINE_NONE_COVERAGE" to Attr(fg = cRed, fontType = 1),
            "BREADCRUMBS_DEFAULT" to Attr(fg = cSecondaryFg),
            "BREADCRUMBS_HOVERED" to Attr(fg = cFg, bg = cActiveBg),
            "BREADCRUMBS_CURRENT" to Attr(fg = cFg, bg = cActiveBg),
            "BREADCRUMBS_INACTIVE" to Attr(fg = cIgnored),
            "CODE_LENS_BORDER_COLOR" to Attr(effectColor = cBorder),
            "RAINBOW_COLOR0" to Attr(fg = cCyan),
            "RAINBOW_COLOR1" to Attr(fg = cGreen),
            "RAINBOW_COLOR2" to Attr(fg = cOrange),
            "RAINBOW_COLOR3" to Attr(fg = cMagenta),
            "RAINBOW_COLOR4" to Attr(fg = cYellow),

            // Debugger & Breakpoints (low-glare Vitesse tones)
            "BREAKPOINT_ATTRIBUTES" to Attr(bg = cBreakpointBg, errorStripe = cRed),
            "EXECUTIONPOINT_ATTRIBUTES" to Attr(bg = cExecPointBg, errorStripe = cBlue),
            "NOT_TOP_FRAME_ATTRIBUTES" to Attr(bg = cNotTopFrameBg),
            "DEBUGGER_INLINED_VALUES" to Attr(fg = cComment, fontType = 2),
            "DEBUGGER_INLINED_VALUES_EXECUTION_LINE" to Attr(fg = cCyan, fontType = 2),
            "DEBUGGER_INLINED_VALUES_MODIFIED" to Attr(fg = cYellow, fontType = 2),
            "DEBUGGER_SMART_STEP_INTO_TARGET" to Attr(bg = cSmartStepTargetBg),
            "DEBUGGER_SMART_STEP_INTO_SELECTION" to Attr(bg = cSmartStepSelBg, effectColor = cPrimary),
            "EVALUATED_EXPRESSION_ATTRIBUTES" to Attr(bg = cActiveBg),
            "EVALUATED_EXPRESSION_EXECUTION_LINE_ATTRIBUTES" to Attr(bg = cSelectionBg),
            "INLINE_STACK_FRAMES" to Attr(bg = cActiveBg),

            // ========================
            // 2. Java & Kotlin
            // ========================
            "JAVA_KEYWORD" to Attr(fg = cKeyword),
            "JAVA_STRING" to Attr(fg = cString),
            "JAVA_NUMBER" to Attr(fg = cNumber),
            "JAVA_OPERATION_SIGN" to Attr(fg = cOperator),
            "JAVA_BRACES" to Attr(fg = cPunctuation),
            "JAVA_BRACKETS" to Attr(fg = cPunctuation),
            "JAVA_PARENTH" to Attr(fg = cPunctuation),
            "JAVA_COMMA" to Attr(fg = cPunctuation),
            "JAVA_DOT" to Attr(fg = cPunctuation),
            "JAVA_SEMICOLON" to Attr(fg = cPunctuation),
            "JAVA_LINE_COMMENT" to Attr(fg = cComment, fontType = 2),
            "JAVA_BLOCK_COMMENT" to Attr(fg = cComment, fontType = 2),
            "JAVA_DOC_COMMENT" to Attr(fg = cComment, fontType = 2),
            "JAVA_DOC_TAG" to Attr(fg = cKeyword, fontType = 2),
            "JAVA_DOC_MARKUP" to Attr(fg = cProperty),
            "ANNOTATION_NAME_ATTRIBUTES" to Attr(fg = cDecorator),
            "ANNOTATION_ATTRIBUTE_NAME_ATTRIBUTES" to Attr(fg = cProperty),
            "CLASS_NAME_ATTRIBUTES" to Attr(fg = cClass),
            "ANONYMOUS_CLASS_NAME_ATTRIBUTES" to Attr(fg = cClass),
            "ABSTRACT_CLASS_NAME_ATTRIBUTES" to Attr(fg = cClass),
            "INTERFACE_NAME_ATTRIBUTES" to Attr(fg = cInterface),
            "ENUM_NAME_ATTRIBUTES" to Attr(fg = cType),
            "RECORD_NAME_ATTRIBUTES" to Attr(fg = cClass),
            "RECORD_COMPONENT_ATTRIBUTES" to Attr(fg = cProperty),
            "TYPE_PARAMETER_NAME_ATTRIBUTES" to Attr(fg = cType),
            "CONSTRUCTOR_DECLARATION_ATTRIBUTES" to Attr(fg = cFunction),
            "CONSTRUCTOR_CALL_ATTRIBUTES" to Attr(fg = cClass),
            "METHOD_DECLARATION_ATTRIBUTES" to Attr(fg = cFunction),
            "METHOD_CALL_ATTRIBUTES" to Attr(fg = cFunction),
            "ABSTRACT_METHOD_ATTRIBUTES" to Attr(fg = cFunction),
            "INHERITED_METHOD_ATTRIBUTES" to Attr(fg = cFunction),
            "STATIC_METHOD_ATTRIBUTES" to Attr(fg = cFunction),
            "STATIC_METHOD_IMPORTED_ATTRIBUTES" to Attr(fg = cFunction, fontType = 2),
            "INSTANCE_FIELD_ATTRIBUTES" to Attr(fg = cProperty),
            "STATIC_FIELD_ATTRIBUTES" to Attr(fg = cConstant),
            "STATIC_FINAL_FIELD_ATTRIBUTES" to Attr(fg = cConstant),
            "STATIC_FINAL_FIELD_IMPORTED_ATTRIBUTES" to Attr(fg = cConstant, fontType = 2),
            "PARAMETER_ATTRIBUTES" to Attr(fg = cFg),
            "IMPLICIT_ANONYMOUS_CLASS_PARAMETER_ATTRIBUTES" to Attr(fg = cVariable),
            "LOCAL_VARIABLE_ATTRIBUTES" to Attr(fg = cVariable),
            "REASSIGNED_LOCAL_VARIABLE_ATTRIBUTES" to Attr(fg = cVariable, effectColor = cPunctuation, effectType = 1),
            "REASSIGNED_PARAMETER_ATTRIBUTES" to Attr(fg = cFg, effectColor = cPunctuation, effectType = 1),
            "LAMBDA_PARAMETER_ATTRIBUTES" to Attr(fg = cFg),

            // Kotlin
            "KOTLIN_KEYWORD" to Attr(fg = cKeyword),
            "KOTLIN_BUILTIN_ANNOTATION" to Attr(fg = cDecorator),
            "KOTLIN_ANNOTATION" to Attr(fg = cDecorator),
            "KOTLIN_CLASS" to Attr(fg = cClass),
            "KOTLIN_ABSTRACT_CLASS" to Attr(fg = cClass),
            "KOTLIN_OBJECT" to Attr(fg = cClass),
            "KOTLIN_TRAIT" to Attr(fg = cInterface),
            "KOTLIN_ENUM_ENTRY" to Attr(fg = cConstant),
            "KOTLIN_TYPE_ALIAS" to Attr(fg = cType),
            "KOTLIN_TYPE_PARAMETER" to Attr(fg = cType),
            "KOTLIN_FUNCTION_DECLARATION" to Attr(fg = cFunction),
            "KOTLIN_FUNCTION_CALL" to Attr(fg = cFunction),
            "KOTLIN_EXTENSION_FUNCTION_CALL" to Attr(fg = cFunction, fontType = 2),
            "KOTLIN_PACKAGE_FUNCTION_CALL" to Attr(fg = cFunction),
            "KOTLIN_SUSPEND_FUNCTION_CALL" to Attr(fg = cFunction),
            "KOTLIN_CONSTRUCTOR" to Attr(fg = cClass),
            "KOTLIN_PROPERTY_WITH_BACKING_FIELD" to Attr(fg = cProperty),
            "KOTLIN_PROPERTY_WITH_CUSTOM_ACCESSOR" to Attr(fg = cProperty),
            "KOTLIN_PACKAGE_PROPERTY" to Attr(fg = cConstant),
            "KOTLIN_EXTENSION_PROPERTY" to Attr(fg = cProperty, fontType = 2),
            "KOTLIN_BACKING_FIELD_VARIABLE" to Attr(fg = cBuiltin),
            "KOTLIN_LOCAL_VARIABLE" to Attr(fg = cVariable),
            "KOTLIN_MUTABLE_VARIABLE" to Attr(fg = cVariable, effectColor = cPunctuation, effectType = 1),
            "KOTLIN_PARAMETER" to Attr(fg = cFg),
            "KOTLIN_NAMED_ARGUMENT" to Attr(fg = cProperty),
            "KOTLIN_LABEL" to Attr(fg = cNamespace),
            "KOTLIN_ARROW" to Attr(fg = cPunctuation),
            "KOTLIN_COLON" to Attr(fg = cPunctuation),
            "KOTLIN_DOUBLE_COLON" to Attr(fg = cOperator),
            "KOTLIN_SAFE_ACCESS" to Attr(fg = cOperator),
            "KOTLIN_EXCLEXCL" to Attr(fg = cRed),
            "KOTLIN_QUEST" to Attr(fg = cOperator),
            "KOTLIN_STRING_LITERAL_BRACES_AND_ARROW" to Attr(fg = cKeyword),
            "KOTLIN_SMART_CAST_VALUE" to Attr(bg = cSmartCastBg),
            "KOTLIN_SMART_CAST_RECEIVER" to Attr(bg = cSmartCastBg),
            "KOTLIN_SMART_CONSTANT" to Attr(bg = cSmartCastBg),
            "KOTLIN_DYNAMIC_FUNCTION_CALL" to Attr(fg = cFunction, fontType = 2),
            "KOTLIN_DYNAMIC_PROPERTY_CALL" to Attr(fg = cProperty, fontType = 2),

            // ========================
            // 3. Web (JS / TS / JSX / Vue / HTML / XML / CSS)
            // ========================
            "JS.KEYWORD" to Attr(fg = cKeyword),
            "JS.STRING" to Attr(fg = cString),
            "JS.NUMBER" to Attr(fg = cNumber),
            "JS.REGEXP" to Attr(fg = cRegex),
            "JS.OPERATION_SIGN" to Attr(fg = cOperator),
            "JS.BRACES" to Attr(fg = cPunctuation),
            "JS.BRACKETS" to Attr(fg = cPunctuation),
            "JS.PARENTHS" to Attr(fg = cPunctuation),
            "JS.COMMA" to Attr(fg = cPunctuation),
            "JS.DOT" to Attr(fg = cPunctuation),
            "JS.SEMICOLON" to Attr(fg = cPunctuation),
            "JS.LINE_COMMENT" to Attr(fg = cComment, fontType = 2),
            "JS.BLOCK_COMMENT" to Attr(fg = cComment, fontType = 2),
            "JS.DOC_COMMENT" to Attr(fg = cComment, fontType = 2),
            "JS.DOC_MARKUP" to Attr(fg = cProperty),
            "JS.DOC_TAG" to Attr(fg = cKeyword, fontType = 2),
            "JS.CLASS" to Attr(fg = cClass),
            "JS.EXPORTED.CLASS" to Attr(fg = cClass),
            "JS.GLOBAL_FUNCTION" to Attr(fg = cFunction),
            "JS.LOCAL_FUNCTION" to Attr(fg = cFunction),
            "JS.EXPORTED.FUNCTION" to Attr(fg = cFunction),
            "JS.INSTANCE_MEMBER_FUNCTION" to Attr(fg = cFunction),
            "JS.GLOBAL_VARIABLE" to Attr(fg = cVariable),
            "JS.LOCAL_VARIABLE" to Attr(fg = cVariable),
            "JS.EXPORTED.VARIABLE" to Attr(fg = cVariable),
            "JS.INSTANCE_MEMBER_VARIABLE" to Attr(fg = cProperty),
            "JS.PARAMETER" to Attr(fg = cFg),
            "JS.DECORATOR" to Attr(fg = cDecorator),
            "JS.MODULE_NAME" to Attr(fg = cNamespace),
            "JS.JSX_CLIENT_COMPONENT" to Attr(fg = cType),
            "JS.JSX_INJECTED_EXPRESSION" to Attr(fg = cFg),

            // TypeScript
            "TS.CLASS" to Attr(fg = cClass),
            "TS.INTERFACE" to Attr(fg = cInterface),
            "TS.ENUM" to Attr(fg = cType),
            "TS.TYPE_PARAMETER" to Attr(fg = cType),
            "TS.TYPE_GUARD" to Attr(fg = cKeyword),
            "TS.PRIMITIVE.TYPES" to Attr(fg = cType),
            "TS.MODULE_NAME" to Attr(fg = cNamespace),
            "TS.TYPE_ALIAS" to Attr(fg = cInterface),

            // Vue (matching antfu/vscode-theme-vitesse signature rules)
            "VUE.DIRECTIVE" to Attr(fg = cFunction),
            "VUE.SCRIPT_TAG" to Attr(fg = cKeyword),
            "VUE.TEMPLATE_TAG" to Attr(fg = cKeyword),
            "VUE.STYLE_TAG" to Attr(fg = cKeyword),
            "VUE.COMPONENT" to Attr(fg = cType),
            "VUE.INTERPOLATION" to Attr(fg = cKeyword),
            "VUE.SHORTHAND" to Attr(fg = cOperator),

            // HTML & XML
            "HTML_CODE" to Attr(fg = cFg),
            "HTML_TAG" to Attr(fg = cPunctuation),
            "HTML_TAG_NAME" to Attr(fg = cKeyword),
            "HTML_CUSTOM_TAG_NAME" to Attr(fg = cType),
            "HTML_ATTRIBUTE_NAME" to Attr(fg = cVariable),
            "HTML_ATTRIBUTE_VALUE" to Attr(fg = cString),
            "HTML_ENTITY_REFERENCE" to Attr(fg = cConstant),
            "HTML_COMMENT" to Attr(fg = cComment, fontType = 2),
            "XML_TAG" to Attr(fg = cPunctuation),
            "XML_TAG_NAME" to Attr(fg = cKeyword),
            "XML_ATTRIBUTE_NAME" to Attr(fg = cVariable),
            "XML_ATTRIBUTE_VALUE" to Attr(fg = cString),
            "XML_ENTITY_REFERENCE" to Attr(fg = cConstant),
            "XML_PROLOGUE" to Attr(fg = cComment),
            "XML_NS_PREFIX" to Attr(fg = cNamespace),

            // CSS / SCSS / Sass
            "CSS.TAG_NAME" to Attr(fg = cKeyword),
            "CSS.CLASS_NAME" to Attr(fg = cFunction),
            "CSS.ID_SELECTOR" to Attr(fg = cConstant),
            "CSS.PSEUDO" to Attr(fg = cInterface),
            "CSS.PROPERTY_NAME" to Attr(fg = cProperty),
            "CSS.PROPERTY_VALUE" to Attr(fg = cString),
            "CSS.IDENT" to Attr(fg = cVariable),
            "CSS.FUNCTION" to Attr(fg = cFunction),
            "CSS.NUMBER" to Attr(fg = cNumber),
            "CSS.STRING" to Attr(fg = cString),
            "CSS.URL" to Attr(fg = cPrimary, effectColor = cPrimary, effectType = 1),
            "CSS.IMPORTANT" to Attr(fg = cBuiltin, fontType = 1),
            "CSS.COLOR" to Attr(fg = cConstant),
            "CSS.KEYWORD" to Attr(fg = cKeyword),
            "CSS.OPERATORS" to Attr(fg = cOperator),
            "CSS.BRACES" to Attr(fg = cPunctuation),
            "CSS.BRACKETS" to Attr(fg = cPunctuation),
            "CSS.COLON" to Attr(fg = cPunctuation),
            "CSS.COMMA" to Attr(fg = cPunctuation),
            "CSS.SEMICOLON" to Attr(fg = cPunctuation),
            "CSS.COMMENT" to Attr(fg = cComment, fontType = 2),
            "SASS_VARIABLE" to Attr(fg = cVariable),
            "SASS_MIXIN" to Attr(fg = cFunction),
            "SASS_EXTEND" to Attr(fg = cKeyword),
            "SASS_DEFAULT" to Attr(fg = cBuiltin),

            // ========================
            // 4. JSON / YAML / Markdown / SQL
            // ========================
            "JSON.PROPERTY_KEY" to Attr(fg = cProperty),
            "JSON.STRING" to Attr(fg = cString),
            "JSON.NUMBER" to Attr(fg = cNumber),
            "JSON.KEYWORD" to Attr(fg = cBoolean),
            "JSON.BRACES" to Attr(fg = cPunctuation),
            "JSON.BRACKETS" to Attr(fg = cPunctuation),
            "JSON.COLON" to Attr(fg = cPunctuation),
            "JSON.COMMA" to Attr(fg = cPunctuation),
            "JSON.LINE_COMMENT" to Attr(fg = cComment, fontType = 2),
            "JSON.BLOCK_COMMENT" to Attr(fg = cComment, fontType = 2),

            "YAML_SCALAR_KEY" to Attr(fg = cProperty),
            "YAML_SCALAR_VALUE" to Attr(fg = cString),
            "YAML_SCALAR_STRING" to Attr(fg = cString),
            "YAML_SCALAR_DSTRING" to Attr(fg = cString),
            "YAML_SCALAR_LIST" to Attr(fg = cString),
            "YAML_TEXT" to Attr(fg = cFg),
            "YAML_ANCHOR" to Attr(fg = cConstant),
            "YAML_SIGN" to Attr(fg = cPunctuation),
            "YAML_COMMENT" to Attr(fg = cComment, fontType = 2),

            "MARKDOWN_HEADER_LEVEL_1" to Attr(fg = cPrimary, fontType = 1),
            "MARKDOWN_HEADER_LEVEL_2" to Attr(fg = cPrimary, fontType = 1),
            "MARKDOWN_HEADER_LEVEL_3" to Attr(fg = cPrimary, fontType = 1),
            "MARKDOWN_HEADER_LEVEL_4" to Attr(fg = cPrimary, fontType = 1),
            "MARKDOWN_HEADER_LEVEL_5" to Attr(fg = cPrimary, fontType = 1),
            "MARKDOWN_HEADER_LEVEL_6" to Attr(fg = cPrimary, fontType = 1),
            "MARKDOWN_HEADER_MARKER" to Attr(fg = cPunctuation),
            "MARKDOWN_BOLD" to Attr(fg = cFg, fontType = 1),
            "MARKDOWN_ITALIC" to Attr(fg = cFg, fontType = 2),
            "MARKDOWN_STRIKE_THROUGH" to Attr(fg = cSecondaryFg, effectColor = cSecondaryFg, effectType = 3),
            "MARKDOWN_CODE_SPAN" to Attr(fg = cPrimary, bg = cActiveBg),
            "MARKDOWN_CODE_BLOCK" to Attr(fg = cFg, bg = cActiveBg),
            "MARKDOWN_CODE_FENCE" to Attr(fg = cComment),
            "MARKDOWN_BLOCK_QUOTE" to Attr(fg = cInterface),
            "MARKDOWN_BLOCK_QUOTE_MARKER" to Attr(fg = cPunctuation),
            "MARKDOWN_LIST_ITEM" to Attr(fg = cFg),
            "MARKDOWN_UNORDERED_LIST_MARKER" to Attr(fg = cOrange),
            "MARKDOWN_ORDERED_LIST_MARKER" to Attr(fg = cOrange),
            "MARKDOWN_LINK_TEXT" to Attr(fg = cString),
            "MARKDOWN_LINK_DESTINATION" to Attr(fg = cSecondaryFg, effectColor = cSecondaryFg, effectType = 1),
            "MARKDOWN_INLINE_HTML" to Attr(fg = cKeyword),
            "MARKDOWN_HRULE" to Attr(fg = cPunctuation),

            "SQL_KEYWORD" to Attr(fg = cKeyword),
            "SQL_TABLE" to Attr(fg = cClass),
            "SQL_COLUMN" to Attr(fg = cProperty),
            "SQL_SCHEMA" to Attr(fg = cNamespace),
            "SQL_PROCEDURE" to Attr(fg = cFunction),
            "SQL_PARAMETER" to Attr(fg = cVariable),
            "SQL_STRING" to Attr(fg = cString),
            "SQL_NUMBER" to Attr(fg = cNumber),
            "SQL_COMMENT" to Attr(fg = cComment, fontType = 2),
            "SQL_SYNTETIC_ENTITY" to Attr(fg = cInterface),
            "SQL_DATABASE_OBJECT" to Attr(fg = cType),
            "SQL_OPERATOR" to Attr(fg = cOperator),
            "SQL_BRACES" to Attr(fg = cPunctuation),
            "SQL_BRACKETS" to Attr(fg = cPunctuation),
            "SQL_PARENS" to Attr(fg = cPunctuation),
            "SQL_COMMA" to Attr(fg = cPunctuation),
            "SQL_SEMICOLON" to Attr(fg = cPunctuation),

            // ========================
            // 5. Diff / VCS / Log / Terminal ANSI 16 Colors
            // ========================
            "DIFF_INSERTED" to Attr(bg = cDiffInserted, errorStripe = cGreen),
            "DIFF_DELETED" to Attr(bg = cDiffDeleted, errorStripe = cRed),
            "DIFF_MODIFIED" to Attr(bg = cDiffModified, errorStripe = cBlue),
            "DIFF_CONFLICT" to Attr(bg = cDiffConflict, errorStripe = cOrange),

            "CONSOLE_NORMAL_OUTPUT" to Attr(fg = cFg),
            "CONSOLE_SYSTEM_OUTPUT" to Attr(fg = cSecondaryFg),
            "CONSOLE_USER_INPUT" to Attr(fg = cGreen, fontType = 2),
            "CONSOLE_ERROR_OUTPUT" to Attr(fg = cRed),
            "CONSOLE_RANGE_TO_EXECUTE" to Attr(bg = cActiveBg),

            // ANSI 16 terminal colors (direct 1:1 from antfu/vscode-theme-vitesse/scripts/theme.ts)
            "CONSOLE_BLACK_OUTPUT" to Attr(fg = v.xml("ansiBlack")),
            "CONSOLE_RED_OUTPUT" to Attr(fg = cRed),
            "CONSOLE_GREEN_OUTPUT" to Attr(fg = cGreen),
            "CONSOLE_YELLOW_OUTPUT" to Attr(fg = cYellow),
            "CONSOLE_BLUE_OUTPUT" to Attr(fg = cBlue),
            "CONSOLE_MAGENTA_OUTPUT" to Attr(fg = cMagenta),
            "CONSOLE_CYAN_OUTPUT" to Attr(fg = cCyan),
            "CONSOLE_GRAY_OUTPUT" to Attr(fg = v.xml("ansiWhite")),
            "CONSOLE_DARKGRAY_OUTPUT" to Attr(fg = v.xml("ansiBrightBlack")),
            "CONSOLE_RED_BRIGHT_OUTPUT" to Attr(fg = cRed),
            "CONSOLE_GREEN_BRIGHT_OUTPUT" to Attr(fg = cGreen),
            "CONSOLE_YELLOW_BRIGHT_OUTPUT" to Attr(fg = cYellow),
            "CONSOLE_BLUE_BRIGHT_OUTPUT" to Attr(fg = cBlue),
            "CONSOLE_MAGENTA_BRIGHT_OUTPUT" to Attr(fg = cMagenta),
            "CONSOLE_CYAN_BRIGHT_OUTPUT" to Attr(fg = cCyan),
            "CONSOLE_WHITE_OUTPUT" to Attr(fg = v.xml("ansiBrightWhite")),

            "LOG_ERROR_OUTPUT" to Attr(fg = cRed),
            "LOG_WARNING_OUTPUT" to Attr(fg = cOrange),
            "LOG_INFO_OUTPUT" to Attr(fg = cGreen),
            "LOG_DEBUG_OUTPUT" to Attr(fg = cBlue),
            "LOG_VERBOSE_OUTPUT" to Attr(fg = cSecondaryFg),
            "LOG_EXPIRED_ENTRY" to Attr(fg = cIgnored)
        )

        val sb = StringBuilder()
        sb.append("<scheme name=\"").append(escapeXml(v.name))
            .append("\" version=\"142\" parent_scheme=\"").append(escapeXml(v.parentScheme))
            .append("\">\n")
        sb.append("  <metaInfo>\n")
        sb.append("    <property name=\"ide\">idea</property>\n")
        sb.append("    <property name=\"originalScheme\">").append(escapeXml(v.name)).append("</property>\n")
        sb.append("  </metaInfo>\n")

        sb.append("  <colors>\n")
        for ((key, value) in colors) {
            sb.append("    <option name=\"").append(escapeXml(key))
                .append("\" value=\"").append(value).append("\"/>\n")
        }
        sb.append("  </colors>\n")

        sb.append("  <attributes>\n")
        for ((key, attr) in attrs) {
            if (attr.baseAttributes != null) {
                sb.append("    <option name=\"").append(escapeXml(key))
                    .append("\" baseAttributes=\"").append(escapeXml(attr.baseAttributes)).append("\"/>\n")
            } else {
                sb.append("    <option name=\"").append(escapeXml(key)).append("\">\n")
                sb.append("      <value>\n")
                attr.fg?.let { sb.append("        <option name=\"FOREGROUND\" value=\"").append(it).append("\"/>\n") }
                attr.bg?.let { sb.append("        <option name=\"BACKGROUND\" value=\"").append(it).append("\"/>\n") }
                attr.fontType?.let { sb.append("        <option name=\"FONT_TYPE\" value=\"").append(it).append("\"/>\n") }
                attr.effectColor?.let { sb.append("        <option name=\"EFFECT_COLOR\" value=\"").append(it).append("\"/>\n") }
                attr.effectType?.let { sb.append("        <option name=\"EFFECT_TYPE\" value=\"").append(it).append("\"/>\n") }
                attr.errorStripe?.let { sb.append("        <option name=\"ERROR_STRIPE_COLOR\" value=\"").append(it).append("\"/>\n") }
                sb.append("      </value>\n")
                sb.append("    </option>\n")
            }
        }
        sb.append("  </attributes>\n")
        sb.append("</scheme>\n")
        return sb.toString()
    }

    private fun escapeXml(s: String): String = s
        .replace("&", "&amp;")
        .replace("<", "&lt;")
        .replace(">", "&gt;")
        .replace("\"", "&quot;")
}
