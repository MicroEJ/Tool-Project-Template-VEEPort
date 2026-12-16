// Build: 7E4D1F7C
plugins {
    id("com.microej.gradle.veeport") version libs.versions.microej.sdk
}

microej {
    skippedCheckers = "readme"
    additionalFilesDir.set(rootProject.layout.projectDirectory)
}

dependencies {
    microejArchitecture(libs.architecture)

    // Only UI, FS, NET, SSL and Crypto are installed by default.
    // Comment/uncomment the packs and the Foundation Libraries depending on your needs.
    // If the UI pack is removed, do not forget to remove the related
    // dependencies and configuration in the Front Panel project.
    // The FS Foundation Library is configured in the FS section of the configuration.properties file.
    microejPack(libs.pack.ui.architecture)
    microejPack(libs.api.fs)
    // SSL needs NET and Crypto.
    microejPack(libs.api.net)
    microejPack(libs.api.ssl)
    microejPack(libs.api.crypto)
    // api(libs.api.microai)
    // microejPack(libs.pack.audio)
    // microejPack(libs.pack.bluetooth)
    // microejPack(libs.pack.device)
    // microejPack(libs.pack.ecom.network)
    // microejPack(libs.pack.ecom.wifi)
    // microejPack(libs.api.event)
    // microejPack(libs.pack.gnss)
    // microejPack(libs.api.serial)
    // microejPack(libs.pack.vg)
    // microejPack(libs.pack.watchdog.timer)

    microejFrontPanel(project(":vee-port:front-panel"))

    microejMock(project(":vee-port:mock"))

    microejTool(project(":vee-port:image-generator"))
}
