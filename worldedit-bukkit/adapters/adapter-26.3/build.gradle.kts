import io.papermc.paperweight.userdev.PaperweightUserDependenciesExtension

plugins {
    id("buildlogic.adapter")
}

// workaround LeafPile providing wrong snakeyaml version
configurations.named("testRuntimeClasspath") {
    exclude(group = "org.yaml", module = "snakeyaml")
}

dependencies {
    // https://artifactory.papermc.io/ui/native/universe/io/papermc/paper/dev-bundle/
    the<PaperweightUserDependenciesExtension>().paperDevBundle("26.3.build.135-beta") // Happy-HG fork: pinned; later 26.3 dev bundles add FluidState.is(Fluid), which Paper 26.3 b135 lacks
    testRuntimeOnly(libs.snakeyaml) {
        because("Keep adapter tests on Bukkit's SnakeYaml while excluding LeafPile's conflicting transitive version")
    }
}
