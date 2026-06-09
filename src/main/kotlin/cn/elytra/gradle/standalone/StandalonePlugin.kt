package cn.elytra.gradle.standalone

import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.jvm.tasks.Jar
import org.gradle.kotlin.dsl.*
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension

class StandalonePlugin : Plugin<Project> {
    override fun apply(project: Project) {
        project.pluginManager.withPlugin("java") {
            val standaloneExtension = project.extensions.create("standalone", StandaloneExtension::class.java)

            val javaExtension = project.extensions.getByType<JavaPluginExtension>()

            val sourceSets = javaExtension.sourceSets
            val mainSourceSet by sourceSets.named("main")
            val standaloneSourceSet by sourceSets.register("standalone") {
                compileClasspath += mainSourceSet.compileClasspath
                runtimeClasspath += mainSourceSet.runtimeClasspath
            }

            val configurations = project.configurations
            val implementationConfiguration by configurations.named("implementation")
            val runtimeOnlyConfiguration by configurations.named("runtimeOnly")
            configurations.named("standaloneImplementation") { extendsFrom(implementationConfiguration) }
            configurations.named("standaloneRuntimeOnly") { extendsFrom(runtimeOnlyConfiguration) }

            project.pluginManager.withPlugin("org.jetbrains.kotlin.jvm") {
                val jvmProjectExtension = project.extensions.getByType<KotlinJvmProjectExtension>()
                jvmProjectExtension.target.compilations.named("standalone") {
                    associateWith(jvmProjectExtension.target.compilations.getByName("main"))
                }
            }

            project.tasks.register<Jar>("standaloneJarThin") {
                group = "standalone"
                archiveClassifier.set("standalone-thin")

                from(mainSourceSet.output)
                from(standaloneSourceSet.output)

                val mainClass = standaloneExtension.mainClass.orNull
                mainClass?.let {
                    manifest { attributes("Main-Class" to it) }
                }
            }

            project.pluginManager.withPlugin("com.gradleup.shadow") {
                project.tasks.register<ShadowJar>("standaloneJar") {
                    group = "standalone"
                    archiveClassifier.set("standalone")

                    from(mainSourceSet.output)
                    from(standaloneSourceSet.output)

                    mergeServiceFiles()
                    this.configurations.set(listOf(configurations.getByName("standaloneRuntimeClasspath")))

                    val mainClass = standaloneExtension.mainClass.orNull
                    mainClass?.let {
                        manifest { attributes("Main-Class" to it) }
                    }
                }
            }
        }
    }
}
