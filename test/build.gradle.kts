plugins {
    kotlin("jvm") version "2.4.0"
    id("com.gradleup.shadow") version "9.4.2"

    id("com.github.taskeren.standalone")
}

repositories {
    mavenCentral()
    maven("https://libraries.minecraft.net")
}

dependencies {
    standaloneImplementation("com.mojang:brigadier:1.0.18")
}

standalone {
    mainClass = "test.main.Main"
}

tasks.register("buildAll") {
    group = "build"
    description =
        "Build all JARs including the base library (assemble), fat standalone jar (standaloneJar), normal standaloneJar (standaloneJarThin)"
    dependsOn("assemble", "standaloneJar", "standaloneJarThin")
}
