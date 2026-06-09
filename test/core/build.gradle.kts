plugins {
    kotlin("jvm")
    id("com.gradleup.shadow")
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
