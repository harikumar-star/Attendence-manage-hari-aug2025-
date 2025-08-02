package com.attendence.repo;

import org.springframework.stereotype.Repository;

import com.attendence.model.StudentSession;

@Repository
public interface StudentSessionRepo {

	public String checkEmailInSessionTable(String stuEmail);

	public int insertStudentSessionDetailsFirstTime(StudentSession stuSession);

}
