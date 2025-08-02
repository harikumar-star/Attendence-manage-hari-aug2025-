package com.attendence.repo;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

@Repository
public interface StudentQuiz {

	public  List<Map<String, String>> getQuestions(String departName);
	
}
