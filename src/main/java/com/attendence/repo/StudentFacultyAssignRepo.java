package com.attendence.repo;

import org.springframework.stereotype.Repository;

@Repository
public interface StudentFacultyAssignRepo {

	public int insertStudentToAssigninTable(String facultyName, String facultyDepartment, String facultyToken,
			String studentName, String studentEmail, String stuToken,String facEmail);

}
