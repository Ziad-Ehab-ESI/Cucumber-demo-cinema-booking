# Cinema Booking: a Cucumber demo

A small cinema booking module in Java, tested with **Cucumber** (behaviour-driven development).
It was built for the Verification and Validation tool-expert project. It shows how to write tests in plain English (Gherkin), connect them to Java code, run them and read the results. The tests also apply three course techniques: equivalence partitioning and boundary value analysis, a decision table, and state transition testing.

> \*\*One test fails on purpose.\*\* The code contains a planted boundary defect (a 65-year-old is charged the full adult price), so the demo can show a failing test, its defect report and the fix. See \[The planted defect](#the-planted-defect).

\---

## Reproduce the demo (about 10 minutes)

### 1\. Prerequisites

|Tool|Version|Check with|
|-|-|-|
|JDK|21 or newer|`java -version`|
|Apache Maven|3.9 or newer|`mvn -v`|
|Git|any|`git --version`|

An IDE is optional. Everything runs from the command line.

### 2\. Get the code

```
git clone https://github.com/Ziad-Ehab-ESI/Cucumber-demo-cinema-booking
cd cinema-booking
```

### 3\. Run the tests

```
mvn test
```

The first run downloads the libraries, which can take a minute or two.

**Expected result:**

```
Tests run: 34, Failures: 1, Errors: 0, Skipped: 0
BUILD FAILURE
```

The one failure is **"A customer aged 65 pays 70.00"**: *expected <70.0> but was <100.0>*. That is the planted defect, not a problem with your setup.

### 4\. Open the HTML report

Open `target/cucumber-report.html` in a browser. It shows every scenario in plain English, with green or red steps. Click **FAILED** to see only the failing one.

### 5\. See the fixed version

```
git checkout fixed
mvn test
```

**Expected result:** `Tests run: 34, Failures: 0` and `BUILD SUCCESS`. Go back with `git checkout main`.

\---

## Running in an IDE

* **Eclipse:** *File → Import → Maven → Existing Maven Projects*, select the folder, then right-click `RunCucumberTest` → *Run As → JUnit Test*.
* **IntelliJ IDEA:** *File → Open*, select the folder (it is detected as a Maven project), then run `RunCucumberTest`.

## Project structure

```
cinema-booking/
├── pom.xml                                   build setup and libraries
├── docs/
│   ├── defect-report-001.md                  the defect the tests found
│   ├── cucumber-report-before-fix.html       HTML report with the defect (97%)
│   └── cucumber-report-after-fix.html        HTML report after the fix (100%)
└── src/
    ├── main/java/com/cinema/                 the system under test
    │   ├── PriceCalculator.java              ticket prices and discounts (rules in the top comment)
    │   ├── Booking.java                      one booking and its actions
    │   └── BookingStatus.java                the booking states
    └── test/
        ├── java/com/cinema/
        │   ├── RunCucumberTest.java          the runner (starts Cucumber through JUnit)
        │   └── steps/                        step definitions (the "glue")
        │       ├── TicketPricingSteps.java
        │       └── BookingSteps.java
        └── resources/features/               the tests, in Gherkin
            ├── ticket\_pricing.feature
            ├── discounts.feature
            └── booking\_lifecycle.feature
```

## The tests

|Feature file|What it tests|Technique|Tests|
|-|-|-|-|
|`ticket\_pricing.feature`|Price by age, valid and invalid ages|Equivalence partitioning + boundary value analysis|13|
|`discounts.feature`|Student and matinee discounts, the 25% cap|Decision table|8|
|`booking\_lifecycle.feature`|Paying, using and cancelling a booking|State transition testing|13|

**Run a subset with tags**, for example only the boundary values:

```
mvn test -Dcucumber.filter.tags="@bva"
```

(In PowerShell, quote the whole argument: `mvn test "-Dcucumber.filter.tags=@bva"`.)

## The planted defect

In `PriceCalculator.agePrice`, the senior check reads `age > SENIOR\_AGE` instead of `age >= SENIOR\_AGE`. The specification says customers aged **65 to 120** pay the senior price (70.00), but a 65-year-old is charged 100.00.

The equivalence-partitioning test for seniors (age 90) passes. Only the boundary value 65 exposes the defect. The full write-up is in [`docs/defect-report-001.md`](docs/defect-report-001.md), and the fix is on the `fixed` branch.

## Versions used

Cucumber-JVM 8.1.0 · JUnit 6.1.3 · Jackson 3.3.0 · Maven Surefire 3.5.4 · compiled for Java 21

## Troubleshooting

|Symptom|Fix|
|-|-|
|`'java'` or `'mvn' is not recognized`|Install the tool and add it to PATH, then open a **new** terminal|
|"No POM in this directory"|Run `mvn` inside the `cinema-booking` folder|
|`release version 21 not supported`|Maven is using an older JDK: point `JAVA\_HOME` at JDK 21 or newer|
|"Cucumber needs a JSON library to write reports"|`jackson-databind` is missing from `pom.xml` (it is included here)|
|`Tests run: 0`|The runner class name must end in `Test`; feature files must be in `src/test/resources/features`|

## Use of AI

We used an AI assistant, Claude (Anthropic), during this project. It guided our setup step by step, and drafted the system under test, the feature files and step definitions, the presentation slides and a first draft of our report. We ran all tests ourselves, solved the issues that came up on our machines, and reviewed the code.

## Sources

* Cucumber documentation: https://cucumber.io/docs
* Cucumber-JVM: https://github.com/cucumber/cucumber-jvm
* JUnit user guide: https://junit.org
* Apache Maven: https://maven.apache.org

## Team

Ziad Ehab  ·  Marwan Abd El-moniem  ·  Omar El-Adham


