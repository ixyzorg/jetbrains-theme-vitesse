package vitesse

import org.gradle.api.DefaultTask
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.tasks.InputFile
import org.gradle.api.tasks.OutputDirectory
import org.gradle.api.tasks.TaskAction

abstract class GenerateThemesTask : DefaultTask() {

    @get:InputFile
    abstract val paletteFile: RegularFileProperty

    @get:OutputDirectory
    abstract val outputDir: DirectoryProperty

    @TaskAction
    fun generate() {
        val variants = VitessePaletteLoader.load(paletteFile.get().asFile)
        val out = outputDir.get().asFile
        out.mkdirs()

        for (variant in variants) {
            val themeJsonFile = out.resolve("${variant.id}.theme.json")
            val schemeXmlFile = out.resolve("${variant.id}.xml")

            themeJsonFile.writeText(ThemeJsonGenerator.generate(variant), Charsets.UTF_8)
            schemeXmlFile.writeText(ColorSchemeXmlGenerator.generate(variant), Charsets.UTF_8)

            logger.lifecycle("Generated ${variant.name}: ${themeJsonFile.name}, ${schemeXmlFile.name}")
        }
    }
}
