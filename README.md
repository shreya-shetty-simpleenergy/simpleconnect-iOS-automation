# SimpleConnect iOS Automation

Appium and TestNG automation for the SimpleConnect iOS application.

## Prerequisites

- Java 17
- Maven
- Appium 2 with the XCUITest driver
- Xcode and an available iOS simulator or device

## Runtime configuration

Device identifiers, phone numbers, OTPs, and other environment-specific values must not be committed to the repository. Supply them as Java system properties or environment variables.

Property names are converted to uppercase environment-variable names with dots replaced by underscores. For example:

| Property | Environment variable |
|---|---|
| `platformVersion` | `PLATFORMVERSION` |
| `deviceName` | `DEVICENAME` |
| `udid` | `UDID` |
| `valid.phone` | `VALID_PHONE` |
| `valid.otp` | `VALID_OTP` |

Example:

```bash
export UDID="your-device-udid"
export VALID_PHONE="your-test-phone"
export VALID_OTP="your-test-otp"
mvn test
```

Java system properties take priority over environment variables and `config.properties`:

```bash
mvn test -Dudid="your-device-udid" -Dvalid.phone="your-test-phone"
```

## Test suites

The default Maven configuration runs `testng.xml`. Run a feature suite with:

```bash
mvn test -Dsurefire.suiteXmlFiles=testng-navigation.xml
```

Test reports are generated under `test-output/`.
