plugins {
    id("java-toolchain")
    id("minecraft")
    id("ide")
    id("repositories")
    id("publishing")
    id("test")
}

dependencies {
    compileOnlyApi(libs.annotations)

    api(deobf.of(libs.codeChickenLib)) {
        isTransitive = false
    }
    api(deobf.of(libs.modularUI)) {
        isTransitive = false
    }
    implementation(deobf.of(libs.forgelin))
    implementation(deobf.of(libs.groovyScript)) {
        isTransitive = false
    }
    implementation(deobf.of(libs.craftTweaker)) {
        exclude("com.google.code.gson", "gson")
        exclude("org.ow2.asm", "asm-debug-all")
    }

    implementation(deobf.of(files("libs/morphismlib-1.12.2-1.0.0.jar")))
    implementation(deobf.of(files("libs/gregtech-1.12.2-master-#2901.jar")))
    implementation(deobf.of(files("libs/gtlitecore-1.0.0.jar")))

    implementation(deobf.of(libs.appliedEnergistics))
    implementation(deobf.of(libs.connectedTexturesMod))
    implementation(deobf.of(libs.jei))
    implementation(deobf.of(libs.theOneProbe))
}

configurations {
    compileOnly {
        // exclude GNU trove, FastUtil is superior and still updated
        exclude(group = "net.sf.trove4j", module = "trove4j")
        // exclude javax.annotation from findbugs, jetbrains annotations are superior
        exclude(group = "com.google.code.findbugs", module = "jsr305")
        // exclude scala as we don't use it for anything and causes import confusion
        exclude(group = "org.scala-lang")
        exclude(group = "org.scala-lang.modules")
        exclude(group = "org.scala-lang.plugins")
    }
}
