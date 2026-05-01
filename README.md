- El proyecto se construye parado desde la carpeta StarFighter/ con el comando ./gardlew build
- El programa se corre parado desde la carpeta StarFighter/ con el comando ./gradlew run --console=plain
- Los test BDD (y todos los demás) se ejecutan con ./gradlew test
- Para ver la cobertura se ejecuta ./gradlew jacocoTestReport (Este comando genera un reporte en builds/reports/jacoco/index.html).
- Ignoramos la carpeta view en los reportes de Jacoco porque no nos interesa testear (si la tenemos en cuenta aun asi llegamos a superar 80% en todos los demas modulos).


Tests con Base Choice Coverage y Pairwise Coverage

- Los tests de Recall Power usan Base Choice Coverage y están en "StarFighter/src/test/resources/ar/edu/unrc/dc/runners/starfighter.feature" líneas 262-430 (escenarios T1-T6).
- Los tests de Deploy Drones Power usan Pairwise Coverage y están en "StarFighter/src/test/resources/ar/edu/unrc/dc/runners/starfighter.feature" líneas 481-600 (escenarios T1-T4).
- En esos respectivos lugares están aclaradas las características que se eligen y sus bloques. Así cómo la elección de bloques en cada escenario para lograr la covertura deseada.
