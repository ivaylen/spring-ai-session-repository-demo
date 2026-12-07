# Spring AI Session Repository Demo

A Spring Boot project for experimenting with the Spring AI Session API and persisting conversation sessions with JDBC. The project includes Spring AI's Ollama and JDBC session starters, plus the PostgreSQL driver. It currently provides the application skeleton for the demo.

## Build

Use JDK 25. From the repository root, enter the `session` directory and compile the application and test sources with the Maven Wrapper.

**Windows (PowerShell)**

```powershell
cd session
.\mvnw.cmd test-compile
```

**macOS or Linux**

```bash
cd session
./mvnw test-compile
```

The project uses Spring Boot 4.2.0 and Spring AI 2.1.0. See the [Maven configuration](session/pom.xml) for the full dependency list.

## IntelliJ IDEA

Import `session/pom.xml` as a Maven project and select JDK 25 as the project SDK. If Maven import fails with `No implementation for ArtifactHandlerManager was bound`, open **Settings → Build, Execution, Deployment → Build Tools → Maven**, set **Maven home path** to **Bundled (Maven 3)**, and select **Reload All Maven Projects** in the Maven tool window.
