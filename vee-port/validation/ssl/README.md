<!-- Build: 7E4D1F7C -->
# SSL Test Suite

This folder contains a ready-to-use project for testing [Secure Socket Layer](https://docs.microej.com/en/latest/VEEPortingGuide/ssl.html) implementations on a device.
This Test Suite will typically test secure sockets using SSL/TLS protocol.

## Specifications

- Tested Foundation Library: [SSL](https://repository.microej.com/modules/ej/api/ssl/)
- Test Suite Modules:
  - [com.microej.pack.net#ssl-testsuite](https://repository.microej.com/modules/com/microej/pack/net/ssl-testsuite/)
  - [com.microej.pack.net#ssl-testsuite-openjdk](https://repository.microej.com/modules/com/microej/pack/net/ssl-testsuite-openjdk/)

The Test Suite modules have the version of the SSL Foundation Library (`ej.api:ssl`) of the tested VEE Port.
The `ssl` version of the [libs.versions.toml](../../../gradle/libs.versions.toml) file sets the version of the library and of both Test Suite modules.

Please refer to [VEE Port Qualification Test Suite Versioning](https://docs.microej.com/en/latest/VEEPortingGuide/veePortQualification.html#test-suite-versioning)
to determine the SSL Test Suite module version.

A VEE Port that uses the NET Pack (`com.microej.pack.net:net-pack`) uses the former Test Suite modules `com.microej.pack.net:net-ssl-2_2-testsuite` and `net-ssl-2_2-testsuite-openjdk`.

## Requirements

- See VEE Port Test Suites [documentation](../README.md).

## Usage

- Follow the configuration and execution steps described in VEE Port Test Suites [documentation](../README.md).

## Test Suite Properties

The NET Test Suite requires specific properties depending on the implementation and test environment.
All the properties described in this section are defined in the file [microej-testsuite-common.properties](validation/microej-testsuite-common.properties)
and prefixed by `microej.java.property.`.

- WiFi SSID and passphrase are set with respectively with the properties `wifi.ssid` and `wifi.passphrase`.

- Application options specific to SSL:

  - `remote.machine.ip`: Set this property with the value of the IP address of the machine that runs the tests.
  - `remoteapp.timeout`: Amount of time (in milliseconds) that the remote test will wait before interrupting its execution.
  - `microej.ssl.testsuite.ssl.stack`: Property to set to `mbedtls` when running tests on VEE Ports with a mbedTLS backend.

## Test Suite Source Code Navigation

See VEE Port Test Suites [documentation](../README.md).

## Troubleshooting

See VEE Port Test Suites [documentation](../README.md).
