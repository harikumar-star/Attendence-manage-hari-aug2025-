package com.attendence.repo;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.attendence.model.Student;

@Repository
public interface StudentRepo {

	public int insertStudent(Student student);
	
	public int checkStudentLogin(String email);
	
	List<Student> getAllStudent();
}
