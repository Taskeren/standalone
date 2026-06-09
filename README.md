# Standalone Plugin

[![](https://jitpack.io/v/Taskeren/standalone.svg)](https://jitpack.io/#Taskeren/standalone)

A Gradle plugin to add a `standalone` source set and it's configurations for projects that contains both library and
CLI.

You will have your library code in the main source set, and CLI-related code in the standalone source set.
Use `standaloneXXX` to add dependencies, like `standaloneImplementation`.

You can also use `standalone { mainClass = "foo" }` to set the main class of your CLI program.

Finally, use `standaloneJar` to assemble the CLI program (requires shadow plugin). `standaloneJarThin` is used to check
which sources are included. (excluding dependencies)

Check out [**test**](/test) as an example.

## Use

You need to add JitPack to the _settings.gradle(.kts)_.

```kts
pluginManagement {
    repositories {
        // ...
        maven("https://jitpack.io")
    }
}
```

And add it the _build.gradle(.kts)_.

[![](https://jitpack.io/v/Taskeren/standalone.svg)](https://jitpack.io/#Taskeren/standalone)

```kts
plugins {
    // ...
    id("com.github.taskeren.standalone") version "THE_VERSION"
    // remember to also add shadow for standaloneJar task.
}
```

## JAR differences

| Classifier                    | Description                                                 | Gradle Task         |
|:------------------------------|:------------------------------------------------------------|:--------------------|
| _No Classifier_               | Classes in _main_ source set **without** any dependencies   |                     |
| `all` (require shadow)        | Classes in _main_ source set **with** dependencies          |                     |
| `standalone-thin`             | Classes in _main_ and _standalone_ **without** dependencies | `standaloneJar`     |
| `standalone` (require shadow) | Classes in _main_ and _standalone_ **with** dependencies    | `standaloneJarThin` |
