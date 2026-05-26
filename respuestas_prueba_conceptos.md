# Prueba de Conceptos — Automatización con Selenium

## 1. ¿Cuál es la definición de automatizar?
- **[X] Realizar de manera automática mediante herramientas software con mínima, incluso sin intervención, del ser humano**
- [X] Que funciona en todo o en parte por sí solo
- [ ] Interacciones clave con el sistema se hacen justo después de un despliegue

> Ambas opciones marcadas son definiciones válidas; la primera es la más completa en contexto de QA.

## 2. ¿Qué permite la automatización de pruebas?
- [X] Repetición de los tests
- [ ] Evita la generación de Suite de regresión automatizada
- [X] Eliminar el desperdicio asociado a la repetición
- [ ] Observar el proceso no los resultados
- [X] Automatizar pruebas manuales que hayan pasado con éxito

## 3. Son casos automatizables
- [X] Regresión de bugs
- [ ] Casos poco repetidos
- [X] Pruebas de la GUI
- [X] De alto riesgo para el negocio

## 4. Selenium IDE es
- [ ] Un entorno de desarrollo integrado para scripts de Selenium
- [ ] Una extensión para Chrome y Firefox
- [ ] Un software que permite grabar, editar y reproducir pruebas web
- **[X] Todas las anteriores**

## 5. Selenium WebDriver permite
- [ ] Ser usada desde otras herramientas de programación
- [ ] Construir scripts de automatización
- [ ] Integrar Selenium a entornos de prueba existentes
- **[X] Todas las anteriores**

## 6. Localizador de elementos cuyo nombre de etiqueta HTML coincide con el valor de búsqueda
- [ ] Id
- [ ] Name
- [ ] Class name
- **[X] Tag name**

## 7. Son tipos de esperas en Selenium Framework
- [X] Explicit wait
- [X] Implicit wait
- [X] Fluent Wait
- [ ] Thread.Sleep

> Thread.Sleep es un método nativo de Java, no una espera de Selenium; su uso es una mala práctica.

## 8. El método para obtener el texto de un elemento web es
- [ ] getContent()
- **[X] getText()**
- [ ] getValue()

## 9. ¿Es posible emplear el método findElement(by) sobre un elemento web?
- **[X] Verdadero**
- [ ] Falso

> Sí, permite búsquedas anidadas dentro del contexto de otro WebElement.

## 10. ¿Cuál código escribirá "Capacitación en Automatización" en el campo resaltado?
- [ ] driver.findElement(By.name("fname")).sendText("Capacitación en Automatización");
- **[X] driver.findElement(By.name("fname")).sendKeys("Capacitación en Automatización");**
- [ ] driver.findElement(By.name("fname")),sendKeys("Capacitación en Automatización");

## 11. ¿Cuál código dará doble clic en el campo resaltado?
- **[X] driver.findElement(By.name("fname")).click(); driver.findElement(By.name("fname")).click();**
- [ ] driver.findElement(By.name("fname")).click(2);
- [ ] driver.findElement(By.name("fname")).doubleClick();

> Ninguna opción usa la forma idiomática (`new Actions(driver).doubleClick(element).perform()`). Entre las dadas, dos clicks consecutivos es la única ejecutable.
