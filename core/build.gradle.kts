plugins {
    id("org.jetbrains.kotlin.jvm")
}

repositories {
    google()
    mavenCentral()
}

dependencies {
    implementation("com.badlogicgames.gdx:gdx:1.13.1")
}

kotlin {
    jvmToolchain(17)
}
