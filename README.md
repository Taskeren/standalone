# Standalone Plugin

A Gradle plugin to add a `standalone` source set and it's configurations for projects that contains both library and
CLI.

You will have your library code in the main source set, and CLI-related code in the standalone source set.
Use `standaloneXXX` to add dependencies, like `standaloneImplementation`.

You can also use `standalone { mainClass = "foo" }` to set the main class of your CLI program.

Finally, use `standaloneJar` to assemble the CLI program (requires shadow plugin). `standaloneJarThin` is used to check
which sources are included. (excluding dependencies)

Check out [**test**](/test) as an example.
