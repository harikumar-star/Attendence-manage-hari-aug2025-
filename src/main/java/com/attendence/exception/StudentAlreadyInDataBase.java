package com.attendence.exception;

public class StudentAlreadyInDataBase  extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public StudentAlreadyInDataBase(String name)
	{
		super(name);
	}
}
