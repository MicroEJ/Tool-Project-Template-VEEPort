plugins {
    id("com.microej.gradle.application") version libs.versions.microej.sdk

    // Uncomment this plugin and the spdxSbom block at the end of this file to generate an SBOM in SPDX format
    // See https://docs.microej.com/en/latest/SDK6UserGuide/generateSbom.html
    //id("org.spdx.sbom") version "0.12.0"
}

microej {
    skippedCheckers = "readme,changelog,license,nullanalysis"
}

microej {
    applicationEntryPoint = "com.mycompany.myapplication.Main"
    architectureUsage = System.getProperty("com.microej.architecture.usage") ?: "eval" // or "prod"
}

dependencies {
    implementation(libs.api.edc)
    implementation(libs.api.bon)
    // Remove the API dependency when you remove the related pack
    implementation(libs.api.microui)
    implementation(libs.api.fs)
    implementation(libs.api.net)
    implementation(libs.api.ssl)
    microejVee(project(":vee-port"))
}

testing {
    suites {
        val test by getting(JvmTestSuite::class) {
            microej.useMicroejTestEngine(this)

            dependencies {
                implementation(project())
                implementation(libs.api.edc)
                implementation(libs.api.bon)
                implementation(libs.junit)
            }
        }
    }
}

//Uncomment this block and the org.spdx.sbom plugin above to generate an SBOM in SPDX format,
//then run "./gradlew spdxSbom". The SBOM files are written under "build/spdx/".
//See https://docs.microej.com/en/latest/SDK6UserGuide/generateSbom.html
//spdxSbom {
//    targets {
//        create("release") {
//            configurations.set(listOf("microejSbomClasspath"))
//
//            document {
//                name.set("My Product SBOM")
//                namespace.set("https://my.company.org/spdx/")
//                creator.set("Organization: My Company")
//                packageSupplier.set("Organization: My Company")
//            }
//
//            // Uncomment the line below to ignore SDK 5 modules
//            //ignoreNonMavenDependencies.set(true)
//        }
//    }
//}
