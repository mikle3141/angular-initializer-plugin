plugins {
    id("java")
    id("org.jetbrains.intellij") version "1.13.3"
}

group = "com.yourcompany"
version = "1.0.0"

repositories {
    mavenCentral()
}

intellij {
    version.set("2022.3.3")
    type.set("IC") // Community Edition
    plugins.set(listOf("java"))
}

tasks {
    patchPluginXml {
        sinceBuild.set("203")
        untilBuild.set("233.*")
    }

    signPlugin {
        certificateChain.set(System.getenv("CERTIFICATE_CHAIN"))
        privateKey.set(System.getenv("PRIVATE_KEY"))
        password.set(System.getenv("PRIVATE_KEY_PASSWORD"))
    }

    publishPlugin {
        token.set(System.getenv("PUBLISH_TOKEN"))
    }
}
