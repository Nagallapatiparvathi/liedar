pluginManagement {
    repositories {
        gradlePluginPortal()
        google()
        mavenCentral()
    }
    plugins {
        id("com.android.application") version "8.7.0" apply false
        id("org.jetbrains.kotlin.android") version "2.2.0" apply false
        id("com.google.gms.google-services") version "4.3.15" apply false
    }
}

rootProject.name = "liedar"
include(":app")
