plugins {
    kotlin("jvm") version "2.1.21"
}

group = "me.zaksen.se"
version = "1.0.0"

repositories {
    mavenCentral()
}

dependencies {
    implementation("net.minestom:minestom:" + property("minestom_version"))
    implementation("dev.hollowcube:polar:" + property("polar_version"))
    implementation("org.slf4j:slf4j-simple:" + property("slf4j_version"))
    implementation(files( "libs/schem.jar"))
}

kotlin {
    jvmToolchain(21)
}