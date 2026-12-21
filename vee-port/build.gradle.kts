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
    api(libs.pack.ui.architecture)
    api(libs.api.fs)
    // SSL needs NET and Crypto.
    api(libs.api.net)
    api(libs.api.ssl)
    api(libs.api.crypto)
    // api(libs.api.microai)
    // api(libs.pack.audio)
    // api(libs.pack.bluetooth)
    // api(libs.pack.device)
    // api(libs.pack.ecom.network)
    // api(libs.pack.ecom.wifi)
    // api(libs.api.event)
    // api(libs.pack.gnss)
    // api(libs.api.serial)
    // api(libs.pack.vg)
    // api(libs.pack.watchdog.timer)

    microejFrontPanel(project(":vee-port:front-panel"))

    microejMock(project(":vee-port:mock"))

    microejTool(project(":vee-port:image-generator"))
}
