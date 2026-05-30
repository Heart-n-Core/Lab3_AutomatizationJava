plugins {
    id("java-gradle-plugin")
    id("maven-publish")
}

group = "ukma.automatization"

repositories {
    mavenCentral()
}

gradlePlugin {
    plugins {
        create("tab4j") {
            id = "ukma.automatization.tab4j"
            implementationClass = "ukma.automatization.Tab4jPlugin"
        }
    }
}