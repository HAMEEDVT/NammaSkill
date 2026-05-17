// Top-level build file where you can add configuration options common to all sub-projects/modules.
buildscript {
    extra.set("compose_ui_version", "1.5.0")
}

plugins {
    id("com.android.application") version "8.5.2" apply false
    id("org.jetbrains.kotlin.android") version "2.0.21" apply false
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.21" apply false
    id("com.google.dagger.hilt.android") version "2.51.1" apply false
    id("com.google.gms.google-services") version "4.4.4" apply false
}
