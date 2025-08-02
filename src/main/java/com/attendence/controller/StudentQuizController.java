package com.attendence.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.attendence.service.StudentQuizImpl;

@Controller
@RequestMapping("/studentQuiz")
public class StudentQuizController {

	@Autowired
	StudentQuizImpl stuQuizImpl;

	@PostMapping("/submitQuiz")
	public String submitQuiz(@RequestParam Map<String, String> userAnswers, Model model,
			@RequestParam("selectedDepartment") String selectedDepartment) {
		List<Map<String, String>> questions = stuQuizImpl.getQuestions(selectedDepartment);

		int score = 0;
		Map<String, String> correctAnswers = new HashMap<>();
		Map<String, String> userResponses = new HashMap<>();

		for (Map<String, String> question : questions) {
			String questionId = question.get("id");
			String correctAnswer = question.get("answer"); // Correct answer from file
			correctAnswers.put(questionId, correctAnswer);

			String userAnswer = userAnswers.get(questionId);
			if (userAnswer != null && userAnswer.equals(correctAnswer)) {
				score++; // Increase score if answer is correct
			}
			userResponses.put(questionId, userAnswer);
		}

		model.addAttribute("score", score);
		model.addAttribute("totalQuestions", questions.size());
		model.addAttribute("userResponses", userResponses);
		model.addAttribute("correctAnswers", correctAnswers);
		return "result"; // Redirect to result.jsp
	}

	@PostMapping("/processQuiz")
	public String processForm(@RequestParam("faculty_department") String selectedDepartment, Model model) {
		System.out.println("User selected: " + selectedDepartment); // Debugging log

		List<Map<String, String>> questions = stuQuizImpl.getQuestions(selectedDepartment);

		// Add the selected department to the model
		model.addAttribute("selectedDepartment", selectedDepartment);
		model.addAttribute("questions", questions);
		
		ModelAndView modelAndView = new ModelAndView();
		
		// Forward to a result page (you can change this to your required page)
		return "quiz";
	}

}
