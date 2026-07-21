package com.spring.exercise3.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * LoggingAspect - Demonstrates Spring AOP
 * 
 * This aspect logs:
 * 1. Method entry/exit points
 * 2. Method execution time
 * 3. Method arguments
 * 4. Exceptions
 */
@Aspect
public class LoggingAspect {

  private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

  /**
   * Before Advice - Executes before method execution
   * Logs method entry and parameters
   */
  @Before("execution(public * com.spring.exercise3.service.BookService.*(..))")
  public void logBefore(JoinPoint joinPoint) {
    String methodName = joinPoint.getSignature().getName();
    Object[] args = joinPoint.getArgs();

    logger.info("========== METHOD ENTRY ==========");
    logger.info("Method Name: {}", methodName);
    logger.info("Arguments:");
    for (Object arg : args) {
      logger.info("  - {}", arg);
    }
  }

  /**
   * After Advice - Executes after method execution (regardless of result)
   * Logs method exit
   */
  @After("execution(public * com.spring.exercise3.service.BookService.*(..))")
  public void logAfter(JoinPoint joinPoint) {
    String methodName = joinPoint.getSignature().getName();
    logger.info("========== METHOD EXIT ==========");
    logger.info("Method: {} completed", methodName);
  }

  /**
   * After Returning Advice - Executes after successful method execution
   * Logs return value
   */
  @AfterReturning(pointcut = "execution(public * com.spring.exercise3.service.BookService.*(..))", returning = "result")
  public void logAfterReturning(JoinPoint joinPoint, Object result) {
    String methodName = joinPoint.getSignature().getName();
    logger.info("Method: {} returned: {}", methodName, result);
  }

  /**
   * After Throwing Advice - Executes if method throws exception
   * Logs exception details
   */
  @AfterThrowing(pointcut = "execution(public * com.spring.exercise3.service.BookService.*(..))", throwing = "exception")
  public void logAfterThrowing(JoinPoint joinPoint, Throwable exception) {
    String methodName = joinPoint.getSignature().getName();
    logger.error("Exception in method: {}, Error: {}", methodName, exception.getMessage());
  }

  /**
   * Around Advice - Wraps entire method execution
   * Logs execution time (this is a cross-cutting concern)
   */
  @Around("execution(public * com.spring.exercise3.service.BookService.*(..))")
  public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
    String methodName = joinPoint.getSignature().getName();

    long startTime = System.currentTimeMillis();
    logger.info("[TIMER] {} started at {}", methodName, startTime);

    Object result = joinPoint.proceed();

    long endTime = System.currentTimeMillis();
    long executionTime = endTime - startTime;

    logger.info("[TIMER] {} executed in {} ms", methodName, executionTime);

    return result;
  }
}
