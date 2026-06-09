package cn.elytra.gradle.standalone

import org.gradle.api.model.ObjectFactory
import org.gradle.api.provider.Property
import javax.inject.Inject

abstract class StandaloneExtension(
    @Inject
    val objects: ObjectFactory,
) {
    val mainClass: Property<String> = objects.property(String::class.java)
}
