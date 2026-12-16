plugins {
    kotlin("jvm") version "1.9.24"
    id("app.revanced.patcher") version "1.0.0"
}

repositories {
    mavenCentral()
    maven("https://jitpack.io")
}

dependencies {
    implementation("app.revanced:revanced-patcher:19.3.1")
    implementation("app.revanced:revanced-patches:4.0.0")
}

kotlin {
    jvmToolchain(17)
}
