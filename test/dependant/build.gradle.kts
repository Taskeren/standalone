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
    implementation(project(":core"))
    standaloneImplementation(project(path = ":core", configuration = "standaloneApiElements"))
}
