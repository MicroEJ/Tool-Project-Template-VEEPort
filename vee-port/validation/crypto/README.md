<!-- Build: 7E4D1F7C -->
# Crypto Test Suite

This folder contains a ready-to-use project for testing Crypto implementations on a device.
This Test Suite will typically test signature algorithms implementation, certificate creation, random data generation...

## Specifications

- Tested Foundation Library: [Crypto](https://repository.microej.com/modules/ej/api/crypto/)
- Test Suite Module: [com.microej.pack.crypto#crypto-testsuite](https://repository.microej.com/modules/com/microej/pack/crypto/crypto-testsuite/)

The Test Suite module has the version of the Crypto Foundation Library (`ej.api:crypto`) of the tested VEE Port.
The `crypto` version of the [libs.versions.toml](../../../gradle/libs.versions.toml) file sets the version of the library and of the Test Suite module.

Please refer to [VEE Port Qualification Test Suite Versioning](https://docs.microej.com/en/latest/VEEPortingGuide/veePortQualification.html#test-suite-versioning)
to determine the Crypto Test Suite module version.

A VEE Port that uses the NET Pack (`com.microej.pack.net:net-pack`) provides the Security Foundation Library (`ej.api:security`) instead, and uses the former Test Suite module `com.microej.pack.net:security-1_7-testsuite`.

## Requirements

- See VEE Port Test Suites [documentation](../README.md).
- The options of the external key store tests are in the `validation/microej-testsuite-common.properties` file.
  Set them to match the key store of the device.

## Usage

- Follow the configuration and execution steps described in VEE Port Test Suites [documentation](../README.md).

## Test Suite Source Code Navigation

See VEE Port Test Suites [documentation](../README.md).

## Troubleshooting

See VEE Port Test Suites [documentation](../README.md).
