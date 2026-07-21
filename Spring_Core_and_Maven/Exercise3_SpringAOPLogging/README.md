# Exercise 3: Implementing Logging with Spring AOP

## Overview

This exercise demonstrates how to implement cross-cutting concerns like logging using Spring AOP (Aspect-Oriented Programming).

## Key Concepts

### What is AOP?

AOP allows you to separate cross-cutting concerns (logging, transaction management, security) from business logic.

### Advice Types

1. **@Before** - Executes before method execution
2. **@After** - Executes after method execution
3. **@AfterReturning** - Executes after successful method execution
4. **@AfterThrowing** - Executes if method throws exception
5. **@Around** - Wraps entire method execution

### Pointcut

Defines which methods the advice should be applied to.
`execution(public * com.spring.exercise3.service.BookService.*(..))`

## Project Structure

- `BookService.java` - Service class with methods to be logged
- `LoggingAspect.java` - Aspect containing advice methods
- `applicationContext.xml` - Spring configuration with AOP enabled
- `AOPLoggingDemo.java` - Demo application

## How to Run

```bash
mvn clean compile exec:java -Dexec.mainClass="com.spring.exercise3.AOPLoggingDemo"
mvn test
```

## What You'll Learn

- Creating aspects with @Aspect annotation
- Implementing different types of advice
- Enabling AspectJ support in Spring
- Using AOP for method execution logging and timing
- How Spring creates proxies for AOP
