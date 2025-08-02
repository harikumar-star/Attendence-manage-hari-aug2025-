package com.attendence.repo;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.attendence.model.Faculty;

@Repository
public interface FacultyRepo {

	public int insertFaculty(Faculty faculty);

	List<Faculty> getAllFaculty();
	
	
	//Faculty related interface
	
	public int checkFacultytoLogin(String name,String department);
	
	


}
