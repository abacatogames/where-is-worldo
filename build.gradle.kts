plugins {
    kotlin("jvm") version "2.5.0"
    kotlin("plugin.serialization") version "2.5.0"
    id("io.ktor.plugin") version "3.6.2"
    application
}

group = "com.abacatogames"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("io.ktor:ktor-serialization-kotlinx-json:3.6.2")
    implementation("io.ktor:ktor-server-content-negotiation:3.6.2")
    testImplementation(kotlin("test"))
    implementation("org.jetbrains.kotlinx:kotlinx-html:0.12.0")
    implementation("org.jetbrains.kotlin-wrappers:kotlin-css:2026.12.0")
    implementation("io.ktor:ktor-server-core")
    implementation("io.ktor:ktor-server-netty")
    implementation("io.ktor:ktor-server-html-builder")
    implementation("io.ktor:ktor-server-sessions")
    implementation("io.ktor:ktor-server-caching-headers")
    implementation("io.ktor:ktor-server-di")
    implementation("net.sf.geographiclib:GeographicLib-Java:2.1")
    runtimeOnly("org.slf4j:slf4j-simple:2.0.20")
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(25)
}

application {
    mainClass = "com.abacatogames.WebAppKt"
}

tasks.named<JavaExec>("run") {
    standardInput = System.`in`
    environment("APP_ENCRYPT_KEY", System.getenv("APP_ENCRYPT_KEY") ?: "00112233445566778899aabbccddeeff")
    environment("APP_SIGN_KEY", System.getenv("APP_SIGN_KEY") ?: "6819b57a326945c1968f45236589")
}
