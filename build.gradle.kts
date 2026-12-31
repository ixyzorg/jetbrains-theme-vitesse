import vitesse.GenerateThemesTask
import vitesse.GitChangelog
import vitesse.VerifyThemesTask

plugins {
    id("org.jetbrains.intellij.platform") version "2.20.1"
}

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

group = providers.gradleProperty("pluginGroup").get()
version = providers.gradleProperty("pluginVersion").get()

repositories {
    mavenCentral()
    intellijPlatform {
        defaultRepositories()
    }
}

dependencies {
    intellijPlatform {
        val localPath = providers.gradleProperty("localIdePath").orNull?.trim().orEmpty()
        if (localPath.isNotEmpty() && file(localPath).exists()) {
            local(localPath)
        } else {
            intellijIdea(providers.gradleProperty("platformVersion"))
        }
    }
}

intellijPlatform {
    instrumentCode = false
    buildSearchableOptions = false

    pluginConfiguration {
        id = providers.gradleProperty("pluginId")
        name = providers.gradleProperty("pluginName")
        version = providers.gradleProperty("pluginVersion")
        changeNotes = providers.gradleProperty("pluginVersion").map { ver ->
            GitChangelog.toHtml(projectDir, ver)
        }

        vendor {
            name = "MasonFu"
            url = "https://github.com/ixyzorg"
        }

        ideaVersion {
            sinceBuild = providers.gradleProperty("pluginSinceBuild")
            untilBuild = provider { null }
        }
    }

    signing {
        certificateChain = providers.environmentVariable("CERTIFICATE_CHAIN")
        privateKey = providers.environmentVariable("PRIVATE_KEY")
        password = providers.environmentVariable("PRIVATE_KEY_PASSWORD")
    }

    publishing {
        token = providers.environmentVariable("PUBLISH_TOKEN")
        channels = providers.gradleProperty("pluginVersion").map { version ->
            listOf(version.substringAfter('-', "").substringBefore('.').ifEmpty { "default" })
        }
    }
}

val generateThemes = tasks.register<GenerateThemesTask>("generateThemes") {
    group = "vitesse"
    description = "Generates all 5 Vitesse Islands UI .theme.json and editor color scheme .xml files from palette/vitesse.json."
    paletteFile.set(layout.projectDirectory.file("palette/vitesse.json"))
    outputDir.set(layout.projectDirectory.dir("src/main/resources/themes"))
}

val verifyThemes = tasks.register<VerifyThemesTask>("verifyThemes") {
    group = "verification"
    description = "Validates generated Vitesse theme JSONs, editor color scheme XMLs, Islands UI keys, and plugin.xml registrations."
    dependsOn(generateThemes)
    themesDir.set(layout.projectDirectory.dir("src/main/resources/themes"))
    pluginXmlFile.set(layout.projectDirectory.file("src/main/resources/META-INF/plugin.xml"))
}

tasks.named("processResources") {
    dependsOn(generateThemes)
}

tasks.named("check") {
    dependsOn(verifyThemes)
}
