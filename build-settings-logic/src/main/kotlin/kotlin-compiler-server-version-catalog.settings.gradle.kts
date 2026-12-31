pluginManagement {
    repositories {
        mavenLocal()
        gradlePluginPortal()
        mavenCentral()

        maven("https://packages.jetbrains.team/maven/p/ij/intellij-dependencies/")
        maven("https://packages.jetbrains.team/maven/p/kt/kotlin-ide/")
    }
}

dependencyResolutionManagement {
    @Suppress("UnstableApiUsage")
    repositories {
        mavenLocal()
        mavenCentral()
        gradlePluginPortal()

        maven("https://packages.jetbrains.team/maven/p/ij/intellij-dependencies/")
        maven("https://packages.jetbrains.team/maven/p/kt/kotlin-ide/")
    }

    versionCatalogs {
        register("libs").configure {
            val kotlinVersion = providers.gradleProperty("kotlin_version")
            if (kotlinVersion.isPresent) {
                version("kotlin", kotlinVersion.get())
            }
        }
    }
}
