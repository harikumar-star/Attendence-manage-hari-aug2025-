package com.attendence.controller;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.attendence.model.StudentSession;
import com.attendence.repo.Faculty_Student;
import com.attendence.service.StudentImpl;
import com.attendence.service.StudentSessionImpl;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/student")
public class StudentController {
	
	@Autowired
	Faculty_Student facStu;

	StudentImpl stuImpl;
	StudentSessionImpl stuSessionImpl;

	public StudentController(StudentImpl stuImpl, StudentSessionImpl stuSessionImpl) {
		// TODO Auto-generated constructor stub
		this.stuImpl = stuImpl;
		this.stuSessionImpl = stuSessionImpl;
	}

	@PostMapping("/stuLogin")
	public ModelAndView checkFacultyForLogin(@RequestParam(name = "stuEmail") String stuEmail,
			HttpServletRequest request, Model model) {
		ModelAndView modelAndView = new ModelAndView();
		int status = stuImpl.checkStudentLogin(stuEmail);
		
		List<Map<String, Object>> facultyStudents = facStu.getfacultyStudent();
		
		List<Map<String, Object>> matchingStudents = facultyStudents.stream()
			    .filter(student -> stuEmail.equals(student.get("student_email")))
			    .collect(Collectors.toList()); 
		
		System.out.println("The List of "+matchingStudents);
		
		model.addAttribute("list", matchingStudents);

		// get the list of faculty_student pass email find the department

		if (status > 0) {
			// Create or get session
			HttpSession oldSession = request.getSession(false);
			if (oldSession != null) {
				oldSession.invalidate();
			}

			HttpSession session = request.getSession(true);
			session.setAttribute("stuEmail", stuEmail);
			session.setAttribute("loginTime", LocalDateTime.now());

			String getSessionIdFromTable = stuSessionImpl.checkEmailInSessionTable(stuEmail);

			if (getSessionIdFromTable != null) {
				session.setAttribute("stuSessionId", getSessionIdFromTable);
				System.out.println("The Session Id Retrived From StudentSession Table==" + getSessionIdFromTable);
				modelAndView.setViewName("StudentHomePage");
				return modelAndView;

			}

			// Save session details in the database
			StudentSession stuSession = new StudentSession();
			stuSession.setStuName(stuEmail);
			stuSession.setSessionId(session.getId());
			stuSession.setLoginTime(Timestamp.valueOf(LocalDateTime.now())); // Corrected
			stuSession.setLastAccessTime(Timestamp.valueOf(LocalDateTime.now())); // Corrected
			stuSession.setActive(true);

			int insertSessioninTable = stuSessionImpl.insertStudentSessionDetailsFirstTime(stuSession);
			if (insertSessioninTable > 0) {
				session.setAttribute("stuSessionId", stuSession.getSessionId());
				modelAndView.setViewName("StudentHomePage");
			}

			// sessionRepository.insertFacultySessionDetails(facultySession);

		} else {

			System.out.println("Error");
			// modelAndView.setViewName("facultyLogin");
			modelAndView.addObject("error", "Student Not Available !!!");
		}

		return modelAndView;
	}

	@PostMapping("/login/{id}")
	public String toLogin(@PathVariable("id") int id) {
		return "studentLogin";
	}

}
