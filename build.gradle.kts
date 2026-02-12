plugins {
    java
}

repositories {
    mavenCentral()
    maven {
        name = "hytale"
        url = uri("https://maven.hytale.com/release")
    }
}
dependencies {
    implementation("com.hypixel.hytale:Server:+")
}

tasks.jar {
    doLast {
        val modsDir = file(System.getProperty("user.home")).resolve("Desktop/hytaleserver/mods")
        modsDir.mkdirs()
        copy {
            from(archiveFile)
            into(modsDir)
        }
    }
}

