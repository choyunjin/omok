plugins {
    id("java")
}

version = "0.0.0"

repositories {
    mavenCentral()
}

dependencies {
    //
}

tasks.jar {
    manifest {
        attributes["Main-Class"] = "kr.choyunjin.omok.Omok"
    }
}