# Selenium Java Cucumber BDD Framework

[![BDD Tests](https://github.com/salman-118114/selenium-java-cucumber-bdd-framework/actions/workflows/tests.yml/badge.svg)](https://github.com/salman-118114/selenium-java-cucumber-bdd-framework/actions/workflows/tests.yml)
![Java](https://img.shields.io/badge/Java-17-007396?logo=openjdk&logoColor=white)
![Selenium](https://img.shields.io/badge/Selenium-4.55-43B02A?logo=selenium&logoColor=white)
![Cucumber](https://img.shields.io/badge/Cucumber-7-23D96C?logo=cucumber&logoColor=white)
![Tests](https://img.shields.io/badge/scenarios-20%20passing-brightgreen)

**Live report:** https://salman-118114.github.io/selenium-java-cucumber-bdd-framework/

A behaviour-driven UI test framework built with **Selenium 4**, **Java 17**, **Cucumber (Gherkin)** and **TestNG**,
using the **Page Object Model**. It tests the public [The Internet](https://the-internet.herokuapp.com) practice site:
login and logout, form controls, dynamic content, JavaScript alerts, nested frames and a sortable data table.

It is an open-source demo of how I set up BDD automation: readable feature files that a product owner can review,
thin step definitions, page objects that hold all locators, and a CI pipeline that publishes a living report.

## What it shows

| Area | How it's done |
|---|---|
| **BDD / Gherkin** | Features with `Background`, `Scenario Outline` + `Examples`, and Cucumber **data tables** |
| **Page Object Model** | One class per page in `pages/`, all extending `BasePage` |
| **Explicit waits** | `WebDriverWait` + `ExpectedConditions` only: no `Thread.sleep`, no implicit waits |
| **Parallel runs** | TestNG `@DataProvider(parallel = true)` with a **ThreadLocal** WebDriver per scenario |
| **Tags** | `@smoke`, `@regression`, `@negative` and per-feature tags, selectable from Maven or CI |
| **Cross-browser** | `-Dbrowser=chrome|firefox|edge`, drivers resolved by Selenium Manager |
| **Config** | `config.properties`, overridable by `-D` system properties or environment variables |
| **Failure evidence** | Screenshot attached to the report on any failed step (`@AfterStep` hook) |
| **Reporting** | Cucumber HTML report (published to GitHub Pages), JSON, JUnit XML and a rerun file |
| **CI/CD** | GitHub Actions: headless Chrome on every push and PR, weekly schedule, manual run by tag |

## Test coverage (20 scenarios)

| Feature | Scenarios |
|---|---|
| `login.feature` | Valid login · logout · invalid password / username / empty fields (outline) |
| `form_controls.feature` | Default checkbox state · toggle checkboxes · dropdown options (outline) · key presses (outline) |
| `dynamic_content.feature` | Hidden element loads · element rendered after load · add/remove elements at runtime |
| `alerts_frames.feature` | Accept alert · dismiss confirm · answer prompt · read nested frames |
| `data_tables.feature` | Sort by last name · look up amounts due from a Gherkin data table |

## Project structure

```
selenium-java-cucumber-bdd-framework/
├── .github/workflows/tests.yml          # CI: run, summarise, publish report to Pages
├── pom.xml
└── src/test/
    ├── java/io/github/salman/bdd/
    │   ├── config/Config.java           # properties + -D + env overrides
    │   ├── driver/DriverFactory.java    # ThreadLocal WebDriver, Chrome/Firefox/Edge
    │   ├── pages/                       # Page Object Model
    │   ├── steps/                       # step definitions + hooks
    │   └── runners/TestRunner.java      # Cucumber + TestNG, parallel scenarios
    └── resources/
        ├── features/*.feature           # Gherkin specs
        └── config.properties
```

## Running it

```bash
mvn test                                            # all scenarios, headless Chrome, 4 threads
mvn test -Dcucumber.filter.tags="@smoke"            # smoke only
mvn test -Dcucumber.filter.tags="@regression and not @negative"
mvn test -Dheadless=false -Dthreads=1               # watch it run
mvn test -Dbrowser=firefox                          # another browser
BASE_URL=https://staging.example.com mvn test       # another environment
```

The report is written to `target/cucumber-report/index.html`.

## Report

![Cucumber HTML report](docs/report-screenshot.png)

## Tech stack

Java 17 · Selenium 4 · Cucumber 7 · TestNG · AssertJ · Maven · GitHub Actions · GitHub Pages

---

**Author:** Mohammed Salman Khan Pathan, QA Automation Engineer (Selenium, Playwright, API and AI/LLM testing)
