<!-- Build: 7E4D1F7C -->
# Serial Test Suite

This folder contains a ready-to-use project for testing [Serial Communication](https://docs.microej.com/en/latest/VEEPortingGuide/serialCommunications.html) implementations on a device.
This Test Suite will typically send data on one serial port and receive it on another one.

## Specifications

- Tested Foundation Library: [Serial](https://repository.microej.com/modules/ej/api/serial/)
- Test Suite Module: [com.microej.pack.serial#serial-testsuite](https://repository.microej.com/modules/com/microej/pack/serial/serial-testsuite/)

The Test Suite module has the version of the Serial Foundation Library (`ej.api:serial`) of the tested VEE Port.
The `serial` version of the [libs.versions.toml](../../../gradle/libs.versions.toml) file sets the version of the library and of the Test Suite module.

Please refer to [VEE Port Qualification Test Suite Versioning](https://docs.microej.com/en/latest/VEEPortingGuide/veePortQualification.html#test-suite-versioning)
to determine the Serial Test Suite module version.

## Requirements

- See VEE Port Test Suites [documentation](../README.md).
- The device has two serial ports, connected to each other.
  The transmit line of each port goes to the receive line of the other port.

## Usage

- Enable the Serial Foundation Library in the [build.gradle.kts](../../build.gradle.kts) file of the VEE Port, and this project in the [settings.gradle.kts](../../../settings.gradle.kts) file.
- Set the names and the configuration of the serial ports in the [microej-testsuite-common.properties](validation/microej-testsuite-common.properties) file.
- Follow the configuration and execution steps described in VEE Port Test Suites [documentation](../README.md).
- The README of the Test Suite module gives its properties and its restrictions.

## Test Suite Source Code Navigation

See VEE Port Test Suites [documentation](../README.md).

## Troubleshooting

See VEE Port Test Suites [documentation](../README.md).
