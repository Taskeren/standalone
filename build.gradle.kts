plugins {
    `kotlin-dsl`
    `maven-publish`
}

group = "cn.elytra"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.jetbrains.kotlin:kotlin-gradle-plugin:2.4.0")
    implementation("com.gradleup.shadow:shadow-gradle-plugin:9.4.2")
}

tasks.test {
    useJUnitPlatform()
}

gradlePlugin {
    plugins {
        create("standalone") {
            id = "com.github.taskeren.standalone"
            implementationClass = "cn.elytra.gradle.standalone.StandalonePlugin"
        }
    }
}

kotlin {
    jvmToolchain(17)
}
