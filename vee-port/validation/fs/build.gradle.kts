import com.microej.gradle.plugins.TestMode
import com.microej.gradle.plugins.TestTarget

plugins {
    id("com.microej.gradle.testsuite")
}

microej {
    architectureUsage = System.getProperty("com.microej.architecture.usage") ?: "eval" // or "prod"
    skippedCheckers = "readme,license,changelog"
}

dependencies {
    // Use a VEE Port included in the same multi-project as this validation application
    testMicroejVee(project(":vee-port"))

    // Use a published version of a VEE Port
    // or a local VEE Port project with includeBuild directive
    // testMicroejVee("com.mycompany:vee-port:1.0.0")

    // Use a built VEE Port (can be used for SDK5 compatibility)
    // In this case, architectureUsage is determined by the VEE Port
    // Use double "\" on Windows
    // testMicroejVee(files("/path/to/vee-port/build/veePort/source"))
}

testing {
    suites {
        val test by getting(JvmTestSuite::class) {
            microej.useMicroejTestEngine(this, TestTarget.EMB, TestMode.MAIN)

            dependencies {
                implementation(project())
                implementation(libs.junit)
                implementation(libs.junit.platform)

                implementation(libs.testsuite.fs)
                implementation(libs.testsuite.fs.openjdk)
                implementation(libs.api.edc)
                implementation(libs.api.bon)
                implementation(libs.api.fs)
            }

            targets {
                all {
                    testTask.configure {
                        filter {
                            // The tests are JUnit classes. In the MAIN mode, run the class that the JUnit processor
                            // generates for each test class: _AllTests_<test class>.
                            includeTestsMatching("*._AllTests_*")
                            // do not embed inner classes as test classes
                            excludeTestsMatching("*$*")

                            // The tests of a file system class that the VEE Port does not use fail.
                            // The VEE Port configuration selects com.microej.fs.Unix by default:
                            // exclude the tests of a Windows file system.
                            excludeTestsMatching("*Windows*")
                            // Exclude a test class with its generated class name, for example:
                            // excludeTestsMatching("*._AllTests_TestGeneratedLargeFileAvailable")
                        }
                    }
                }
            }
        }
    }
}