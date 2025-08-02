package com.attendence.service;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Service;

@Service
public class LoggingAspectsUtility {

	public void doSomething() {
		System.out.println("Inside doSomething method");
	}

	public String doSomethingElse(String input) {
		System.out.println("Inside doSomethingElse method, input: " + input);
		return "Result: " + input;
	}

	public void doSomething1() {
		System.out.println("Inside doSomething method1");
	}
	public void doSomething2() {
		System.out.println("Inside doSomething method2");
	}
	
	public void methodCallingcheck()
	{
		System.out.println("Inside The Method !!");
	}
}
