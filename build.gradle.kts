@'
plugins {
    kotlin("jvm") version "1.9.24"
}

repositories {
    mavenCentral()
    maven("https://jitpack.io")
}

dependencies {
    implementation("app.revanced:revanced-patcher:19.3.1")
}

kotlin {
    jvmToolchain(17)
}
'@ | Set-Content "build.gradle.kts" -Encoding UTF8
