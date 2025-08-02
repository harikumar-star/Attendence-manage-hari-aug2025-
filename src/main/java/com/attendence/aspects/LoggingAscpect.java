package com.attendence.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
public class LoggingAscpect {

	@Before("execution(* com.attendence.service.LoggingAspectsUtility.*(..))") // Pointcut expression
	public void beforeAdvice(JoinPoint joinPoint) {
		System.out.println("Before method execution: " + joinPoint.getSignature().getName());
		// You can access method arguments using joinPoint.getArgs()
	}

	@After("execution(* com.attendence.service.LoggingAspectsUtility.*(..))")
	public void afterAdvice(JoinPoint joinPoint) {
		System.out.println("After method execution: " + joinPoint.getSignature().getName());
		// You can access the returned value (if any) using a @AfterReturning advice
	}

	// After returning advice: Logs the returned value after method executes
	@AfterReturning(pointcut = "doSomething1()", returning = "result")
	public void logAfterReturning(JoinPoint joinPoint, Object result) {
		System.out.println("Method " + joinPoint.getSignature().getName() + " returned: " + result);
	}

	// After throwing advice: Logs exception if method throws an exception
	@AfterThrowing(pointcut = "doSomething2()", throwing = "exception")
	public void logAfterThrowing(JoinPoint joinPoint, Exception exception) {
		System.out.println(
				"Method " + joinPoint.getSignature().getName() + " threw exception: " + exception.getMessage());
	}
	
	
	@After("methodCallingcheck()")
	public void afterAdvice2(JoinPoint joinPoint) {
	    System.out.println("After method execution: " + joinPoint.getSignature().getName());
	}
	
	
}
