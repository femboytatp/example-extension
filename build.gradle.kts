plugins {
    java
    id("gg.essential.loom") version "0.10.0.+"
    id("dev.architectury.architectury-pack200") version "0.1.3"
}

version = "1.0" // This is the version, you should change it when updating your Extension
group = "meowtils.extension"

// Compiles for Java 8 (what Minecraft 1.8.9 runs on) using any JDK 17+, you can change this if wanted
tasks.compileJava { options.release.set(8) }

loom.forge.pack200Provider.set(dev.architectury.pack200.java.Pack200Adapter())

repositories {
    mavenCentral()
}

dependencies {
    minecraft("com.mojang:minecraft:1.8.9")
    mappings("de.oceanlabs.mcp:mcp_stable:22-1.8.9")
    forge("net.minecraftforge:forge:1.8.9-11.15.1.2318-1.8.9")

    // Meowtils API jar (for extensions)
    compileOnly(files("libs/Meowtils-API.jar"))
}

tasks.jar {
    archiveExtension.set("meowtils")
    archiveClassifier.set("")
}

tasks.remapJar {
    enabled = false
}
