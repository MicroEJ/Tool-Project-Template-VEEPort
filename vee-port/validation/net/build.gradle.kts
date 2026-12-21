import com.microej.gradle.plugins.TestMode
import com.microej.gradle.plugins.TestTarget

plugins {
    id("com.microej.gradle.testsuite")
}

microej {
    architectureUsage = System.getProperty("com.microej.architecture.usage") ?: "eval" // or "prod"
    skippedCheckers = "readme,license,changelog"

    // Configuration of the 'Serial to Socket Transmitter' tool, used to redirect the device traces
    // (System.out) to a TCP socket read by the testsuite (see the 'Trace Redirection' section of
    // 'config.properties'). Uncomment and adjust this block when the VEE Port redirects its output
    // traces over a serial port.
    // serialToSocket {
    //     // The COM port the device is connected to. It usually differs from one developer to another,
    //     // so rather than committing it here it can be overridden in a file that is not tracked by Git
    //     // (for example by declaring the 'microej.serialPort' property in '~/.gradle/gradle.properties').
    //     serialPort = "COM0" // Windows: "COMx" - Linux: "/dev/ttyUSBx"
    //     socketPort = 5555   // must match 'microej.testsuite.properties.testsuite.trace.port' in 'config.properties'
    //     baudRate = 115200
    //     dataBits = 8
    //     stopBits = 1
    //     parity = "none"
    // }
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

                implementation(libs.testsuite.net)
                implementation(libs.testsuite.net.openjdk)
                implementation(libs.api.net)

                // Add the following dependency if running the testsuite over Wi-Fi.
                // implementation(libs.net.wifi.testsuite)
            }

            targets {
                all {
                    testTask.configure {
                        filter {
                            includeTestsMatching("Test*")
                            excludeTestsMatching("*AllTestClasses")
                            excludeTestsMatching("*SingleTest*")
                            // do not embed inner classes as test classes
                            excludeTestsMatching("*$*")
                            // do not pass standalone tests, only group tests
                            excludeTestsMatching("com.microej.net.test.standalone*")
                        }
                    }
                }
            }
        }
    }
}