# Backend development

This module is a Java 21 / Spring Boot application built with Maven. The Maven
Wrapper is included, so a separate Maven installation is not required.

## Prerequisites

- JDK 21. Check with `java -version`.
- PostgreSQL running locally.
- A PostgreSQL database and login for the application.

The application uses PostgreSQL, JPA, and Flyway. Its context-load test starts
the application context and therefore needs a reachable database with valid
credentials.

## Configure the database

The backend reads `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD`. For local
development, `backend/.env` is loaded by Spring Boot. The file is ignored by
Git; keep real credentials there and never commit them.

Create or update `backend/.env` with your local PostgreSQL connection details:

```properties
DB_URL=jdbc:postgresql://localhost:5432/personal_os
DB_USERNAME=personal_os_app
DB_PASSWORD=replace_with_the_real_password
```

Use plain values without surrounding quotes. Spring imports this file as
properties, so quotes may become part of the username or password. Do not put
real credentials in this guide, `application.properties`, or any committed
file.

The default database URL in `application.properties` is
`jdbc:postgresql://localhost:5432/personal_os`. Override it with `DB_URL` if
your PostgreSQL host, port, or database name differs.

Alternatively, provide these three variables through your operating system or
the IDE's run configuration. Environment variables take precedence over values
from `.env`.

## Run from PowerShell

Run commands from the backend directory. From the repository root:

```powershell
cd .\backend
```

Then check the Java version and run the tests:

```powershell
java -version
.\mvnw.cmd clean test
```

Build the application package:

```powershell
.\mvnw.cmd clean package
```

Start the application for development:

```powershell
.\mvnw.cmd spring-boot:run
```

The packaged JAR is written under `target`. Start it with:

```powershell
java -jar .\target\personal-os-backend-0.0.1-SNAPSHOT.jar
```

If PowerShell says `.\mvnw.cmd` is not recognized, check that the current
directory is `personal-os\backend`. The wrapper is not in the repository root.

## Run from IntelliJ IDEA

1. Open the `personal-os` repository, then ensure `backend/pom.xml` is imported
   as a Maven project.
2. Set `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` in the run configuration's
   **Environment variables** field, or use `backend/.env`.
3. If the repository root is the IntelliJ project, set the run configuration's
   **Working directory** to `$PROJECT_DIR$/backend`. This lets Spring find
   `backend/.env`. If `backend` itself is the project, `$PROJECT_DIR$` is the
   correct working directory.
4. Run `clean`, `test`, or `package` from the Maven tool window. For the app,
   run `PersonalOsBackendApplication`.

## Troubleshooting

### Maven `clean` fails to delete a directory under `target\classes`

On Windows, a running Java process, IDE language server, or cloud-sync client
can keep compiled class files open while Maven tries to remove `target`. This
is especially likely when the repository is inside a OneDrive-synced folder.
Stop the running backend and test/debug sessions, pause OneDrive syncing, then
close or restart IDEs that have imported this module (including their Java
language servers). Retry `.\mvnw.cmd clean test` from the backend directory.
For a durable fix, keep active development repositories outside cloud-synced
folders, for example `C:\dev\personal-os`. Avoid terminating unrelated Java
processes.

### `Failed to determine a suitable driver class`

Spring could not configure a datasource. Confirm `DB_URL`, `DB_USERNAME`, and
`DB_PASSWORD` are set and that the PostgreSQL JDBC dependency is present on the
backend runtime classpath. Ensure the `.env` file is in the backend working
directory and that its property names match exactly.

### `password authentication failed`

The database was reached, but PostgreSQL rejected the supplied credentials.
Check the username and password against the PostgreSQL role and make sure that
role can connect to the configured database. If the error shows a username
surrounded by quotes, remove the quotes from `.env` or the IDE environment
variable value.

### `Unable to find a @SpringBootConfiguration`

The test runner cannot see the Spring Boot application class. Confirm the
application and test are in the same package tree (`com.personal.os` in this
project), and that IntelliJ is running tests from the backend Maven module.
Try `.\mvnw.cmd clean test` from `backend` to rebuild from scratch. If the
application class is on the test classpath but automatic discovery still
fails, set the test annotation explicitly:

```java
@SpringBootTest(classes = PersonalOsBackendApplication.class)
```

### `psql` is not recognized

PowerShell cannot find the PostgreSQL command-line client. It may not be
installed or its `bin` directory may not be on `PATH`; this alone does not
confirm whether the PostgreSQL server is installed or running. You can also
manage a local PostgreSQL server and database through pgAdmin.

## Production secrets

Use the deployment platform's secret manager or protected runtime environment
variables for production credentials. The local `.env` file is for development
only; do not copy it into a production image or commit it to Git.
