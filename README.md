# Selenium Bugs Form Automation

Automatización end-to-end del formulario `https://qa-practice.netlify.app/bugs-form` con Java 17, Selenium 4 y TestNG, aplicando Page Object Model + Page Factory + Fluent Interface.

## Aspirante

- **Nombre:** Juan Diego Medina Pulido
- **Correo:** juandiegomedina.088@gmail.com
- **Teléfono:** 3102715535

## Stack

Java 17 · Maven · Selenium 4.21 · WebDriverManager · TestNG 7.10 · ExtentReports 5 · AssertJ · SLF4J + Logback · Jackson.

## Prerrequisitos

- JDK 17
- Maven 3.9+
- Chrome y/o Firefox

## Ejecución

```bash
mvn clean test
mvn clean test -Dbrowser=firefox
mvn clean test -Dheadless=true
```

## Salidas

- Reporte HTML: `target/extent-reports/`
- Screenshots en fallo: `target/screenshots/`
- Logs: `target/logs/automation.log`

## Estructura

```
src/
├── main/java/com/qa/automation/
│   ├── config/      ConfigReader
│   ├── driver/      DriverFactory, DriverManager
│   ├── pages/       BasePage, BugsFormPage
│   ├── models/      Applicant
│   ├── utils/       WaitUtils, ScreenshotUtils
│   └── reports/     ExtentManager
├── main/resources/  config.properties, logback.xml
└── test/
    ├── java/com/qa/automation/
    │   ├── base/        BaseTest
    │   ├── data/        ApplicantDataProvider
    │   ├── listeners/   TestListener
    │   └── tests/       BugsFormSubmissionTest
    └── resources/testdata/applicant.json
```
