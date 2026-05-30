plugins {
    id("java")
    id("application")
    id("ukma.automatization.tab4j")
}

group = "ukma.automatization"

repositories {
    mavenCentral()
}

application {
    mainClass.set("ukma.automatization.HangmanGame")
}

tasks.named<JavaExec>("run") {
    dependsOn("checkResources")
    dependsOn("checkTabbing")
    standardInput = System.`in`
}

tasks.register("checkResources") {
    doLast {
        val required = listOf(
            "hangman.txt",
            "words.txt"
        )

        val missing = required.filter { name ->
            !file("src/main/resources/$name").exists()
        }
        if (missing.isNotEmpty()) {
            throw GradleException("Missing resource files: $missing")
        }

        println("Required resource files still here.")
    }
}

tasks.named<ukma.automatization.CheckTabbingTask>("checkTabbing") {
    indentSize.set(2)
}

tasks.named<ukma.automatization.FixTabbingTask>("fixTabbing") {
    indentSize.set(2)
}