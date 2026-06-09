plugins {
    kotlin("jvm") version "2.4.0" apply false
    id("com.gradleup.shadow") version "9.4.2" apply false
}

repositories {
    mavenCentral()
    maven("https://libraries.minecraft.net")
}

subprojects {
    tasks.register("buildAll") {
        group = "build"
        description =
            "Build all JARs including the base library (assemble), fat standalone jar (standaloneJar), normal standaloneJar (standaloneJarThin)"
        dependsOn("assemble", "standaloneJar", "standaloneJarThin")
    }
}
