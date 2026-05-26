# Selenium Bugs Form Automation

Automatización end-to-end del formulario `https://qa-practice.netlify.app/bugs-form` aplicando Page Object Model + Page Factory + Fluent Interface.

## Información del aspirante

| Campo | Valor |
|---|---|
| Nombre completo | Juan Diego Medina Pulido |
| Correo | juandiegomedina.088@gmail.com |
| Teléfono | 3102715535 |
| Cargo | Automation QA |
| Repositorio | https://github.com/JuanMedina2403/Pruebasoftesting |

## Herramientas

| Herramienta | Versión | Uso |
|---|---|---|
| Java JDK | 17 | Lenguaje de programación |
| Apache Maven | 3.9+ | Build y gestión del ciclo de vida |
| Selenium WebDriver | 4.21.0 | Automatización del navegador |
| Google Chrome / Mozilla Firefox | última estable | Navegadores soportados |
| IntelliJ IDEA / VS Code | — | IDE recomendado (opcional) |

## Gestor de dependencias

**Apache Maven** (declarado en `pom.xml`). Resuelve y descarga de Maven Central todas las librerías al ejecutar cualquier `mvn ...`.

## Librerías empleadas

| Librería | Versión | Propósito |
|---|---|---|
| `selenium-java` | 4.21.0 | API de Selenium WebDriver |
| `webdrivermanager` (Bonigarcia) | 5.8.0 | Descarga y gestión automática de drivers |
| `testng` | 7.10.2 | Runner de pruebas, DataProviders, Listeners |
| `extentreports` | 5.1.2 | Reportes HTML interactivos con screenshots |
| `assertj-core` | 3.26.0 | Asserts fluidos y legibles |
| `slf4j-api` | 2.0.13 | API estándar de logging |
| `logback-classic` | 1.5.6 | Implementación de logging (consola + archivo) |
| `jackson-databind` | 2.17.1 | Lectura de datos de prueba en JSON |

## Forma de ejecución

Desde la raíz del proyecto:

```bash
mvn clean test
```

Opciones adicionales:

```bash
mvn clean test -Dbrowser=firefox
mvn clean test -Dheadless=true
mvn clean test -Dbrowser=chrome -Dheadless=true
```

## Salidas generadas

- Reporte HTML: `target/extent-reports/extent-report_<timestamp>.html`
- Screenshots: `target/screenshots/`
- Logs: `target/logs/automation.log`

## Estructura del proyecto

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
