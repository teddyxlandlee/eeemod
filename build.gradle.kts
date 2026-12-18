import xland.gradle.fiij.v4.Invocation
import xland.gradle.fiij.v4.InvocationFactory

plugins {
    java
    id("xland.gradle.forge-init-injector") version "4.0.1-alpha.3"
}

group = "wiki.mcbbs.mod"
version = "2.4.0"

repositories {
    maven(url = "https://maven.hixland.com") {
        name = "Teddy's Maven"
    }
//    maven(url = "https://maven.terraformersmc.com/releases/") {
//        name = "TerraformersMC"
//    }
    mavenCentral()
}

java {
    toolchain.languageVersion = JavaLanguageVersion.of(17)
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.release = 8
}

dependencies {
    implementation("xland.mcmod:enchlevel-langpatch:3.13.4")
}

forgeInitInjector {
    modId = "eeemod"
    stubPackage = "adKe0vWgGQ0PSxr2PMQf6"
    targetAllEnvironments()

    initConditionalHook(
        predicateFactory = InvocationFactory.ofClassLoaded(
            "xland.mcmod.enchlevellangpatch.api.EnchantmentLevelLangPatch"
        ),
        hookFactory = {
            Invocation(Invocation.Type.CONSTRUCTOR, "wiki/mcbbs/mod/eee/EEE", "<init>", "()V")
        },
    )
}

tasks.processResources {
    //dependsOn("generateModClass")
    inputs.property("version", project.version)
    filesMatching(listOf("fabric.mod.json", "quilt.mod.json5", "META-INF/mods.toml", "META-INF/neoforge.mods.toml")) {
        expand("version" to project.version)
    }
}
