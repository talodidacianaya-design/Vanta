
plugins {
    id("net.fabricmc.fabric-loom") version "1.20-SNAPSHOT"
    `maven-publish`
}

group = "fr.vanta"
version = "1.1.0"

base {
    archivesName.set("Vanta")
}

repositories {
    mavenCentral()
}

dependencies {
    minecraft("com.mojang:minecraft:26.4")
    implementation("net.fabricmc:fabric-loader:0.20.1")
    implementation("net.fabricmc.fabric-api:fabric-api:0.170.0+26.4.1")
}

tasks.withType<JavaCompile>().configureEach {
    options.release.set(25)
}

java {
    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
    withSourcesJar()
}
