# Exercise 4: Creating and Configuring a Maven Project

## What You'll Learn

- Understanding Maven project structure
- Configuring pom.xml for Spring projects
- Managing dependencies effectively
- Using Maven plugins
- Understanding Maven build lifecycle

## Maven Concepts

### POM.xml Structure

- **modelVersion** - POM version (always 4.0.0)
- **groupId** - Organization identifier (e.g., com.spring)
- **artifactId** - Project name (e.g., my-app)
- **version** - Project version (e.g., 1.0.0)
- **dependencies** - Required libraries
- **build** - Build configuration and plugins

### Dependency Management

- Declare dependencies in pom.xml
- Maven automatically downloads and manages versions
- Transitive dependencies handled automatically

### Common Plugins

- maven-compiler-plugin - Compiles Java code
- maven-surefire-plugin - Runs JUnit tests
- maven-jar-plugin - Creates JAR files
- maven-assembly-plugin - Creates executable JARs

## Maven Lifecycle Phases

1. **validate** - Validate project
2. **compile** - Compile source code
3. **test** - Run unit tests
4. **package** - Create JAR/WAR
5. **install** - Install to local repository
6. **deploy** - Upload to remote repository

## Run Commands

```bash
mvn clean compile        # Compile code
mvn test                 # Run tests
mvn package              # Create JAR
mvn clean package        # Clean and package
mvn install              # Install locally
```
