plugins {
    `kotlin-dsl`
}

gradlePlugin {
    plugins {
        register("telegramBuildPlugin") {
            id = "org.telegram.build-plugin"
            implementationClass = "org.telegram.plugin.TelegramBuildPlugin"
        }
        register("telegramBuildAppPlugin") {
            id = "org.telegram.build-app-plugin"
            implementationClass = "org.telegram.plugin.TelegramBuildAppPlugin"
        }
<<<<<<< HEAD
||||||| 21f7d109
        register("testGenerator") {
            id = "test-generator"
            implementationClass = "com.example.TestGeneratorPlugin"
        }
=======
        register("tlgen") {
            id = "org.telegram.tlgen"
            implementationClass = "org.telegram.tlgen.TlgenPlugin"
        }
        register("tlMethods") {
            id = "org.telegram.tl-methods"
            implementationClass = "org.telegram.tlgen.TlMethodsPlugin"
        }
        register("schemeTests") {
            id = "org.telegram.scheme-tests"
            implementationClass = "org.telegram.schemetests.SchemeTestsPlugin"
        }
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d
    }
}

repositories {
    google()
    mavenCentral()
    gradlePluginPortal()
}
<<<<<<< HEAD
||||||| 21f7d109
/*
val checkEmojiKeyboard by tasks.registering(GenerateSchemeTask::class) {

}
*/
tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
    compilerOptions {
        languageVersion.set(org.jetbrains.kotlin.gradle.dsl.KotlinVersion.KOTLIN_1_9)
        apiVersion.set(org.jetbrains.kotlin.gradle.dsl.KotlinVersion.KOTLIN_1_9)
    }
    incremental = false
}
=======
tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
    incremental = false
}
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d

dependencies {
    implementation(gradleApi())
<<<<<<< HEAD
    implementation("com.android.tools.build:gradle:9.1.1")
    implementation("com.android.tools:sdk-common:32.1.1")
    implementation("com.google.code.gson:gson:2.15.0")
}
||||||| 21f7d109
    implementation("com.android.tools.build:gradle:8.13.2")

    implementation("com.squareup.moshi:moshi:1.15.0")
    implementation("com.squareup.moshi:moshi-kotlin:1.15.0")
    implementation("com.github.javaparser:javaparser-core:3.25.4")
    implementation("com.squareup:kotlinpoet:1.15.0")
    implementation("com.google.code.gson:gson:2.11.0")
}
=======
    implementation("com.android.tools.build:gradle:9.5.2")

    implementation("com.squareup.moshi:moshi:1.15.0")
    implementation("com.squareup.moshi:moshi-kotlin:1.15.0")
    implementation("com.github.javaparser:javaparser-core:3.25.4")
    implementation("com.squareup:kotlinpoet:1.15.0")
    implementation("com.google.code.gson:gson:2.11.0")
}
// Dev entry point for the TL code generator, runs without configuring the Android build:
// ./gradlew -p buildSrc tlgenDev -PtlgenArgs="analyze"
tasks.register<JavaExec>("tlgenDev") {
    classpath = sourceSets["main"].runtimeClasspath
    mainClass.set("org.telegram.tlgen.TlgenCliKt")
    workingDir = rootDir.parentFile
    args = (project.findProperty("tlgenArgs") as String? ?: "").split(" ").filter { it.isNotBlank() }
    maxHeapSize = "4g"
}
>>>>>>> 6121048fa20114a8a44534ffad0758a5587be63d
