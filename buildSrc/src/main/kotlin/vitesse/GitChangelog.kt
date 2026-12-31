package vitesse

import java.io.File

/**
 * Generates HTML `<change-notes>` automatically from Git commits between
 * the previous `v*` tag and HEAD so maintainers never write manual changelogs.
 */
object GitChangelog {

    fun toHtml(repoDir: File, version: String): String {
        val commits = collectCommits(repoDir)
        val items = if (commits.isEmpty()) {
            listOf("Maintenance and stability improvements.")
        } else {
            commits
        }

        val sb = StringBuilder()
        sb.append("<h3>").append(escapeHtml(version)).append("</h3>\n<ul>\n")
        for (msg in items) {
            sb.append("  <li>").append(escapeHtml(msg)).append("</li>\n")
        }
        sb.append("</ul>")
        return sb.toString()
    }

    private fun collectCommits(repoDir: File): List<String> {
        if (!File(repoDir, ".git").exists()) return emptyList()

        val headTags = runGit(repoDir, "tag", "--points-at", "HEAD")
            .orEmpty()
            .lineSequence()
            .filter { it.startsWith("v") }
            .toList()

        val prevTag = if (headTags.isNotEmpty()) {
            runGit(repoDir, "describe", "--tags", "--match", "v*", "--abbrev=0", "HEAD^")
        } else {
            runGit(repoDir, "describe", "--tags", "--match", "v*", "--abbrev=0")
        }?.trim()?.takeIf { it.isNotEmpty() }

        val rawLog = if (prevTag != null) {
            runGit(repoDir, "log", "$prevTag..HEAD", "--no-merges", "--pretty=format:%s")
        } else {
            runGit(repoDir, "log", "-n", "15", "--no-merges", "--pretty=format:%s")
        }.orEmpty()

        val lines = parseSubjects(rawLog)
        if (lines.isNotEmpty()) return lines

        // Fallback when rebuilding directly on an existing tag with no newer commits
        val recentLog = runGit(repoDir, "log", "-n", "10", "--no-merges", "--pretty=format:%s").orEmpty()
        return parseSubjects(recentLog)
    }

    private fun parseSubjects(raw: String): List<String> {
        val releaseChore = Regex("^chore(\\([^)]*\\))?:\\s*release\\b.*", RegexOption.IGNORE_CASE)
        return raw.lineSequence()
            .map { it.trim() }
            .filter { it.isNotEmpty() && !releaseChore.matches(it) }
            .distinct()
            .toList()
    }

    private fun runGit(repoDir: File, vararg args: String): String? {
        return try {
            val process = ProcessBuilder(listOf("git") + args)
                .directory(repoDir)
                .redirectErrorStream(false)
                .start()
            val out = process.inputStream.bufferedReader(Charsets.UTF_8).readText()
            val code = process.waitFor()
            if (code == 0) out else null
        } catch (_: Exception) {
            null
        }
    }

    private fun escapeHtml(s: String): String = s
        .replace("&", "&amp;")
        .replace("<", "&lt;")
        .replace(">", "&gt;")
        .replace("\"", "&quot;")
}
