plugins {
        `kotlin-dsl`
    }

repositories {
        mavenCentral()
    }

dependencies{
        implementation("com.diffplug.spotless:spotless-lib-extra:4.12.0")
        implementation("org.eclipse.jgit:org.eclipse.jgit:8.0.0.202612020050-r")
    }
