import java.text.SimpleDateFormat
import java.util.Date
import org.gradle.api.publish.maven.MavenPublication

plugins {
    `java-library`
    `maven-publish`
}

group = "com.github.yel-LDV"
version = providers.gradleProperty("version").getOrElse("0.1.0-SNAPSHOT")

repositories {
    maven {
        url = uri("https://hub.spigotmc.org/nexus/content/repositories/snapshots/")
        content { includeGroup("org.spigotmc") }
    }
    maven { url = uri("https://maven-central.storage-download.googleapis.com/maven2/") }
}

dependencies {
    compileOnly("org.spigotmc:spigot-api:1.8.8-R0.1-SNAPSHOT") {
        exclude(group = "net.md-5", module = "bungeecord-chat")
    }
}

java {
    toolchain { languageVersion = JavaLanguageVersion.of(8) }
}

val pluginName: String = project.findProperty("pluginName") as? String ?: "BetterEnchants"
val pluginVersion: String = project.findProperty("pluginVersion") as? String ?: project.version.toString()
val buildDate: String = SimpleDateFormat("yyyyMMdd").format(Date())

tasks.jar {
    archiveBaseName.set(pluginName)
    archiveVersion.set("api-$pluginVersion-$buildDate")
    archiveClassifier.set("")
    outputs.upToDateWhen { false }
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
            artifactId = "BetterEnchantsaAPI"
        }
    }
}
