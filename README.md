# Colegio Notas PRO (Spring Boot, Java 21)
- Boot 3.5.6, MySQL, JPA, Thymeleaf, Security, Validation
- Funciones: CRUD Estudiantes/Profesores/Rectores/Materias/Roles + **Calificaciones**
- Flujo: **Profesor califica**, **Rector verifica**, aprobado si `score >= 70`.
- Login/Register con usuarios en **BD** (BCrypt).

## Correr
1. Configura `src/main/resources/application.properties` con tus credenciales MySQL.
2. `mvn -U clean package`
3. `mvn spring-boot:run`
4. Abre `/login` → Regístrate → inicia sesión.
5. Crea materias, profesores, estudiantes. Luego usa **Calificaciones** para registrar notas.
6. Para verificar, entra como usuario con rol **RECTOR** o **ADMIN**.

## Notas
- `pom.xml` incluye `maven-compiler-plugin` con `<parameters>true</parameters>` para evitar el error de nombres de parámetros.
- Vistas sin `th:replace` (cada página auto-contenida).
