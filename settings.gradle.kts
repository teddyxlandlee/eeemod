pluginManagement {
    repositories {
       // Formerly COVID-Trump
        maven("https://maven.hixland.com") {
            name = "Teddy's Maven"
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

rootProject.name = "eeemod"

