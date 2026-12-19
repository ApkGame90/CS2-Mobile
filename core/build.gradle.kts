plugins {
    id("org.jetbrains.kotlin.jvm")
}

dependencies {
    implementation("com.badlogicgames.gdx:gdx:1.13.1")
}

kotlin {
    jvmToolchain(17)
}
