package com.spring.exercise4;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Exercise 4: Creating and Configuring a Maven Project
 * 
 * This exercise demonstrates:
 * 1. Maven project structure
 * 2. Maven pom.xml configuration
 * 3. Spring dependency management
 * 4. Maven plugins for compilation, testing, and packaging
 * 5. Maven build lifecycle
 */
public class Application {

  public static void main(String[] args) {
    System.out.println("\n========== Exercise 4: Maven Project Configuration ==========\n");

    System.out.println("Key Maven Concepts:");
    System.out.println("1. POM (Project Object Model) - describes the project");
    System.out.println("2. Dependencies - libraries needed by the project");
    System.out.println("3. Plugins - tools for building, testing, packaging");
    System.out.println("4. Build Lifecycle - compile, test, package, install, deploy");
    System.out.println("5. Repositories - where Maven downloads dependencies");

    System.out.println("\nMaven Build Lifecycle Phases:");
    System.out.println("1. validate - validate the project is correct");
    System.out.println("2. compile - compile the source code");
    System.out.println("3. test - test the compiled source code");
    System.out.println("4. package - package the compiled code into JAR");
    System.out.println("5. install - install the package into local repository");
    System.out.println("6. deploy - copy the package to remote repository");

    System.out.println("\nCommon Maven Commands:");
    System.out.println("- mvn clean - delete build directory");
    System.out.println("- mvn compile - compile source code");
    System.out.println("- mvn test - run tests");
    System.out.println("- mvn package - create JAR file");
    System.out.println("- mvn install - install JAR to local repository");
    System.out.println("- mvn clean package - clean and package the project");

    System.out.println("\nProject Structure:");
    System.out.println("my-project/");
    System.out.println("├── pom.xml (Maven configuration)");
    System.out.println("├── src/");
    System.out.println("│   ├── main/");
    System.out.println("│   │   ├── java/ (source code)");
    System.out.println("│   │   └── resources/ (configuration files)");
    System.out.println("│   └── test/");
    System.out.println("│       └── java/ (test code)");
    System.out.println("└── target/ (build output)");

    System.out.println("\nSpring Dependencies in pom.xml:");
    System.out.println("- spring-context - Spring context and DI container");
    System.out.println("- spring-aop - Spring AOP framework");
    System.out.println("- spring-test - Testing utilities");

    System.out.println("\n========== Exercise 4 Complete ==========\n");
  }
}
