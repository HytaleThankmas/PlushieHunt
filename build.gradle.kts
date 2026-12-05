plugins {
    id("gg.ginco.hygradle")
}

version = "1.0.0"

hytale {
    group = "com.melodic"
    name = "PlushieHunt"
    description = "Tracks hidden plushies each player has found through trigger volumes"
    mainClass = "com.melodic.plushiehunt.PlushieHuntPlugin"
    author("MelodicAlbuild")

    bundleDependencies = true
    includesAssetPack = true
}

tasks.named<Jar>("jar") {
    archiveBaseName = "PlushieHunt"
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
}

tasks.withType<JavaCompile>().configureEach {
    options.compilerArgs.add("-Xlint:deprecation")
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}
repositories {
    mavenCentral()
    maven { url = uri("https://gitlab.melodicalbuild.com/api/v4/projects/62/packages/maven") }
}

repositories {
    mavenCentral()
    maven { url = uri("https://jitpack.io") }
    maven { url = uri("https://gitlab.melodicalbuild.com/api/v4/projects/62/packages/maven") }
}

dependencies {
    compileOnly(project(":plugins:thankmas-vault"))
    compileOnly(project(":plugins:thankmas-quests"))
    compileOnly("com.melodicalbuild:clothier:1.1.0")
}
