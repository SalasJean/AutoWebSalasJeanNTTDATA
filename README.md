# AutoWebSalasJeanNTTDATA

Proyecto de automatización de pruebas E2E web sobre la tienda **Demoblaze** (https://www.demoblaze.com/), cubriendo los flujos de registro de usuario, inicio de sesión y compra completa de productos. Desarrollado con Java 17, Maven, Serenity BDD bajo el patrón Screenplay, Cucumber y Selenium WebDriver.

Adjunto mi proyecto hecho con python pytest seleniumwebdriver y allure

https://github.com/SalasJean/nttdata_qa-automation-demoblaze-selenium-bdd.git

Incluye el despliegue del reporte usando github actions en nube

https://salasjean.github.io/nttdata_qa-automation-demoblaze-selenium-bdd/

## Requisitos
- **Java JDK:** 17 o superior.
- **Apache Maven:** 3.9.9 (o compatible con Java 17).
- **Google Chrome:** instalado en el equipo (ChromeDriver se gestiona con `autodownload = true` desde `serenity.conf`).
- Conexión a internet para acceder a Demoblaze para ser especificos para acceder al alert de JavaScript.

## Estructura del Proyecto

```text
AutoWebSalasJeanNTTDATA/
├── pom.xml                                    # Dependencias y configuración de Failsafe/Serenity
├── README.md                                  # Guía del proyecto y cómo ejecutarlo
├── evidencias/                                # Capturas por escenario y alertas JS generadas en ejecución
└── src/
    ├── main/java/org/nttdata/
    │   ├── Pages/                             # Mapeo de Targets por pantalla y modales (Home, Modales, Product, Cart)
    │   ├── Questions/                         # Lectura de alertas JS, URL actual, saludo, carrito y confirmación
    │   ├── Tasks/                             # Acciones de negocio en Screenplay (SignUp, LogIn, Catalog, Cart, Checkout)
    │   └── Utils/                             # Hooks, generación de credenciales, estado de alertas y capturas
    └── test/
        ├── java/org/nttdata/
        │   ├── RunnerTest.java                # Runner de Cucumber para levantar los escenarios con Serenity
        │   └── stepDefinition/                # Mapeo de steps Gherkin (RegistrarUsuario, LoginUser, CompraUsuario)
        └── resources/
            ├── serenity.conf                  # Configuración de Chrome/drivers, capturas y prefijo de usuario
            └── features/
                ├── signup.feature             # Registro de usuario (1 Happy Path + 4 Negative Path)
                ├── login.feature              # Inicio de sesión (1 Happy Path + 5 Negative Path)
                └── purchase.feature           # Catálogo, carrito y compra (1 Happy Path + 3 Negative Path)
```

## Cómo Ejecutar

### 1. Ejecución rápida desde el IDE (`RunnerTest`)
Para correr el proyecto sin usar comandos de terminal:
1. Abre la clase `RunnerTest.java` (en `src/test/java/org/nttdata/RunnerTest.java`).
2. Dale clic al botón de Run al costado de la clase (o clic derecho ➔ `Run 'RunnerTest'`).
3. En la consola y en la pestaña de JUnit verás los 15 casos ejecutándose sobre Chrome y pasando en verde.

*(Nota: si quieres que `Robot` capture también los cuadros nativos de `alert()` en `evidencias/`, ejecuta con la pantalla desbloqueada y la ventana de Chrome visible).*

### 2. Corrida completa limpia y generación del reporte HTML
En este proyecto `maven-surefire-plugin` está deshabilitado (`skipTests = true`) y las pruebas corren en la fase `integration-test` con `maven-failsafe-plugin`, mientras que el reporte consolidado de Serenity se genera en `post-integration-test`.

Para limpiar ejecuciones pasadas, correr los 15 escenarios y generar el reporte HTML en un solo flujo (en PowerShell):

```powershell
Remove-Item -Recurse -Force evidencias -ErrorAction SilentlyContinue
mvn clean post-integration-test
```

*(Tip: si ya ejecutaste los tests desde `RunnerTest` en el IDE y solo quieres generar o actualizar el reporte HTML sin volver a correr las pruebas, ejecuta: `mvn serenity:aggregate`. Si quieres una corrida limpia desde el IDE, borra antes `evidencias` y `target/site/serenity`).*

### 3. Filtrar por tags específicos
Por defecto `RunnerTest.java` tiene `tags = ""` para ejecutar toda la suite (15 casos). Si deseas correr solo un grupo (por ejemplo `@smoke`, `@HappyPath`, `@NegativePath` o `@regression`), cambia el atributo `tags` en `RunnerTest.java` antes de ejecutar.

## Ubicación del Reporte de Serenity y Evidencias
Al terminar la ejecución y la agregación, el reporte HTML de Serenity se genera automáticamente en:

`target/site/serenity/index.html`

Ruta absoluta:

`C:\Users\SALAS\Documents\SpringToolSuite\java-projects\AutoWebSalasJeanNTTDATA\target\site\serenity\index.html`

Además, cada escenario guarda sus capturas clave (inicio, modales, formularios, resultados y alertas nativas JS) dentro de la carpeta:

`evidencias/`

## Cobertura de Casos de Prueba (15 TC)
- **Registro (`signup.feature` — 5 casos):** registro exitoso con credenciales dinámicas (`@HappyPath @smoke`) y validaciones de usuario existente, usuario vacío, contraseña vacía y ambos campos vacíos (`@NegativePath`).
- **Inicio de Sesión (`login.feature` — 6 casos):** login exitoso validando saludo `Welcome <usuario>` y navegación a `index.html` (`@HappyPath @smoke`), más 5 escenarios negativos (`User does not exist.`, `Wrong password.` y campos vacíos).
- **Compra (`purchase.feature` — 4 casos):** flujo E2E completo desde categoría/producto hasta confirmación `Thank you for your purchase!` (`@HappyPath @smoke @regression`) y 3 validaciones negativas por campos obligatorios incompletos en el formulario de orden.

## Decisiones de Diseño
- **Patrón Screenplay y selectores limpios:** Los elementos de UI viven en `Pages/` usando `By.id`, `By.cssSelector`, XPaths relativos con `normalize-space()` y `Target.locatedBy("...{0}...")` para categorías y productos dinámicos, evitando XPaths absolutos o frágiles. Las interacciones con el navegador van en `Tasks/` con esperas explícitas (`WaitUntil` / `WebDriverWait`), la lectura de estado en `Questions/` y las aserciones en `stepDefinition/`.
- **Independencia entre escenarios con credenciales dinámicas:** Para que las pruebas de registro, login y compra no fallen por usuarios repetidos al re-ejecutarse, `CredentialManager` genera un usuario único por corrida a partir de la configuración en `serenity.conf` (`demoblaze.user.prefix` y `demoblaze.user.password`) y lo comparte en sesión. Además, Chrome corre en modo `--incognito` para aislar cada escenario.
- **Manejo de alertas nativas JS y capturas de evidencia:** En Demoblaze varios resultados (registro, errores de login, producto agregado y validación de compra) se muestran con `alert()` nativo de JavaScript, donde Selenium bloquea `TakesScreenshot`. Por eso `ResponseCode` espera la alerta con `ExpectedConditions.alertIsPresent()`, captura el resultado con `ScreenShot.captureAlertScreenshot(...)` en `evidencias/` y coordina con `AcceptAlert` para no romper las capturas por paso de Serenity.
