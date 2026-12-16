<!-- Build: 7E4D1F7C -->
# Filesystem Test Suite

This folder contains a ready-to-use project for testing [File System](https://docs.microej.com/en/latest/VEEPortingGuide/fs.html) implementations on a device.
This Test Suite will typically test file and directory creation, access permissions, and file content read/write...

## Specifications

- Tested Foundation Library: [FS](https://repository.microej.com/modules/ej/api/fs/)
- Test Suite Modules:
  - [com.microej.pack.fs#fs-testsuite-base](https://repository.microej.com/modules/com/microej/pack/fs/fs-testsuite-base/)
  - [com.microej.pack.fs#fs-testsuite-openjdk](https://repository.microej.com/modules/com/microej/pack/fs/fs-testsuite-openjdk/)

The Test Suite modules have the version of the FS Foundation Library (`ej.api:fs`) of the tested VEE Port.
The `fs` version of the [libs.versions.toml](../../../gradle/libs.versions.toml) file sets the version of the library and of both Test Suite modules.

Refer to [VEE Port Qualification Test Suite Versioning](https://docs.microej.com/en/latest/VEEPortingGuide/veePortQualification.html#test-suite-versioning)
to determine the FS Test Suite module version.

A VEE Port that uses the FS Pack (`com.microej.pack:fs`) uses the former Test Suite module `com.microej.pack.fs:fs-testsuite` 3.x and `fs-testsuite-openjdk` 1.0.1.

## Requirements

- See VEE Port Test Suites [documentation](../README.md).
- The FS section of the `vee-port/configuration.properties` file sets the class and the properties of the file system of the BSP.
  The tests read these properties.
- The FS Abstraction Layer registers each opened file and directory as an SNI native resource (see `LLFS_File_impl.h` and `LLFS_impl.h`).
  The test `TestResources01` checks it.
- The file system supports read-only files. Without them, the `TestSetReadOnly` tests fail.

## Usage

- Follow the configuration and execution steps described in VEE Port Test Suites [documentation](../README.md).
- The tests are JUnit classes, and the project runs them in the `TestMode.MAIN` mode.
  For each test class, the filter of the [build.gradle.kts](build.gradle.kts) file selects the class `_AllTests_<test class>` that the JUnit processor generates.
- To exclude a test class, add its generated class name to the filter, for example `excludeTestsMatching("*._AllTests_TestGeneratedLargeFileAvailable")`.
- To skip one test of a test class, set the option `microej.java.property.tests.<class>.<method>.skip=true` in the `validation/microej-testsuite-common.properties` file.
- The README of each Test Suite module gives its properties and its restrictions.

## Test Suite Source Code Navigation

- See VEE Port Test Suites [documentation](../README.md).

## Troubleshooting

See VEE Port Test Suites [documentation](../README.md).
