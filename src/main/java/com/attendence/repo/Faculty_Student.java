package com.attendence.repo;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

@Repository
public interface Faculty_Student {

	List<Map<String, Object>> getfacultyStudent();
}
