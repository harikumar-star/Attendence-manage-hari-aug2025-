package com.attendence.service;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.attendence.repo.StudentQuiz;

@Service
public class StudentQuizImpl implements StudentQuiz {

	@Override
	public List<Map<String, String>> getQuestions(String departName) {
		List<Map<String, String>> questionList = new ArrayList<>();

		// Define file path
		String folderPath = "C:\\test\\";
		String filePath = folderPath + departName + ".txt";

		// Check if file exists
		File file = new File(filePath);
		if (!file.exists()) {
			System.out.println("QUIZ NOT ASSIGNED NOT FOUND: " + filePath);
			return questionList;
		}

		// Read the file and store questions with options
		try (BufferedReader br = new BufferedReader(new FileReader(file))) {
			String line;
			boolean isFirstLine = true; // To skip the header

			while ((line = br.readLine()) != null) {
				if (isFirstLine) {
					isFirstLine = false;
					continue; // Skip the first line (header)
				}

				String[] parts = line.split("\\|");

				// Ensure the correct format before processing
				if (parts.length >= 6) {
					Map<String, String> questionData = new HashMap<>();
					questionData.put("id", parts[0]);
					questionData.put("question", parts[1]);
					questionData.put("option1", parts[2]);
					questionData.put("option2", parts[3]);
					questionData.put("option3", parts[4]);
					questionData.put("option4", parts[5]);
					questionData.put("answer", parts[6]); // Correct answer

					questionList.add(questionData);
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

		return questionList;
	}

}
