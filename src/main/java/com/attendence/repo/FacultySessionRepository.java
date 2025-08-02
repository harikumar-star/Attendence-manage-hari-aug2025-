package com.attendence.repo;

import org.springframework.stereotype.Repository;

import com.attendence.model.FacultySession;

@Repository
public interface FacultySessionRepository {
	FacultySession findBySessionId(String sessionId);
	
	public int insertFacultySessionDetails(FacultySession faculty);
	
}