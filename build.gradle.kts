import java.text.SimpleDateFormat
import java.util.Date

plugins {
    `java-library`
}

repositories {
    mavenCentral()
    maven { url = uri("https://hub.spigotmc.org/nexus/content/repositories/snapshots/") }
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
val pluginVersion: String = project.findProperty("pluginVersion") as? String ?: "1.0.0"
val buildDate: String = SimpleDateFormat("yyyyMMdd").format(Date())

tasks.jar {
    archiveBaseName.set(pluginName)
    archiveVersion.set("api-$pluginVersion-$buildDate")
    archiveClassifier.set("")
    outputs.upToDateWhen { false }
}
