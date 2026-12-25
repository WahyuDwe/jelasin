dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }
    // An included build does not see the root catalog, so point to the same file.
    versionCatalogs {
        create("libs") { from(files("../gradle/libs.versions.toml")) }
    }
}

rootProject.name = "build-logic"
