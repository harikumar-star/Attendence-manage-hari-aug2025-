package com.attendence.controller;



import java.sql.Timestamp;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.attendence.model.FacultySession;
import com.attendence.repo.FacultySessionRepository;
import com.attendence.service.FacultyImpl;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/faculty")
public class FacultyController {

	FacultyImpl facImpl;

	@Autowired
	private FacultySessionRepository sessionRepository;

	FacultyController(FacultyImpl facImpl) {
		this.facImpl = facImpl;
	}
	private String[] getArray(Map<String, String> formData, String key) {
	    String value = formData.get(key);
	    return (value != null) ? value.split(",") : new String[0]; // Handle single or multiple values
	}

	@PostMapping("/saveAttendence")
	public String saveAttendance(@RequestParam MultiValueMap<String, String> formData, Model model, HttpServletRequest request) {
	    List<Map<String, String>> attendanceList = new ArrayList<>();

	    System.out.println("FormData===" + formData);

	    // Extracting form data correctly
	    List<String> facultyTokens = formData.get("faculty_token[]");
	    List<String> studentTokens = formData.get("stu_token[]");
	    List<String> departments = formData.get("department[]");
	    List<String> facultyEmails = formData.get("faculty_email[]");
	    List<String> studentEmails = formData.get("student_email[]");
	    List<String> currentDates = formData.get("currentDate[]");
	 //   List<String> statuses = formData.get("status[]"); // Extract status as a list
	    
	    // Extract indexed statuses manually
	    List<String> statuses = new ArrayList<>();
	    int index = 0;
	    while (request.getParameter("status[" + index + "]") != null) {
	        statuses.add(request.getParameter("status[" + index + "]"));
	        index++;
	    }

	    System.out.println("Extracted Statuses === " + statuses);
	    System.out.println("Extracted Current Dates === " + currentDates);

	    int successCount = 0;
	    int duplicateCount = 0;

	    if (facultyTokens != null && studentTokens != null && facultyTokens.size() > 0) {
	        for (int i = 0; i < facultyTokens.size(); i++) {
	            if (i < statuses.size()) { // Ensure status exists for the record
	                Map<String, String> record = new HashMap<>();
	                record.put("faculty_token", facultyTokens.get(i));
	                record.put("stu_token", studentTokens.get(i));
	                record.put("faculty_email", facultyEmails.get(i));
	                record.put("student_email", studentEmails.get(i));
	                record.put("department", departments.get(i));
	                record.put("status", statuses.get(i));
	                record.put("currentDate", currentDates.get(i));

	                attendanceList.add(record);
	            }
	        }

	        System.out.println("The Attendance List===" + attendanceList);

	        // Insert all records at once
	        int statusVal = facImpl.insertAttendance(attendanceList);
	        successCount = statusVal;
	        duplicateCount = facultyTokens.size() - successCount;
	    }

	    // Set message for UI
	    if (successCount > 0) {
	        model.addAttribute("error", successCount + " records saved successfully.");
	    } else {
	        model.addAttribute("error", "All data already exists.");
	    }

	    return "attendance";
	}

	@PostMapping("/faculty/markAttendence")
	public String markAttendance(@RequestParam("facultySessionId") String facultySessionId,
			@RequestParam("action") String action, @RequestParam("department") String department,
			@RequestParam(name = "facName") String facName, Model model) {

		ModelAndView modelAndView = new ModelAndView();
		// Print the received session ID and action (for debugging)
		// facName is Email
		System.out.println("Received Faculty Session ID: " + facultySessionId);
		System.out.println("Action: " + action + "=====" + department + "====" + facName);

		// get the faculty_student List<Object>

		List<Object[]> stuFacList = facImpl.getAssignedStudentandFaculty(facName);

		if (stuFacList != null) {
			String facultyName = null;
			for (Object[] s : stuFacList) {
				facultyName = (String) s[1]; // getting the faculty name

			}

			System.out.println("The stacFac list" + stuFacList);
			model.addAttribute("stacFac", stuFacList);
			LocalDate currentDate = LocalDate.now();
			DayOfWeek dayOfWeek = currentDate.getDayOfWeek();
			model.addAttribute("currentDate", currentDate);
			model.addAttribute("day", dayOfWeek);
			model.addAttribute("facName", facultyName);
			modelAndView.setViewName("attendance");
			// You can process the attendance logic here with the facultySessionId

			// Redirect or return a view
			return "attendance"; // Replace with the actual view name you want to render
		}
		return "attendance";

	}

	@PostMapping("/facLogin")
	public ModelAndView checkFacultyForLogin(@RequestParam(name = "facName") String facName,
			@RequestParam(name = "department") String department, HttpServletRequest request, Model model) {
		ModelAndView modelAndView = new ModelAndView();
		int status = facImpl.checkFacultytoLogin(facName, department);
		System.out.println("The Factoken===" + status);

		if (status > 0) {
			// Create or get session
			HttpSession session = request.getSession(true);
			session.setAttribute("facName", facName);
			session.setAttribute("loginTime", LocalDateTime.now());

			// Save session details in the database
			FacultySession facultySession = new FacultySession();
			facultySession.setFacultyName(facName);
			facultySession.setSessionId(session.getId());
			facultySession.setLoginTime(Timestamp.valueOf(LocalDateTime.now())); // Corrected
			facultySession.setLastAccessTime(Timestamp.valueOf(LocalDateTime.now())); // Corrected
			facultySession.setActive(true);
			model.addAttribute("department", department);
			model.addAttribute("facName", facName);
			sessionRepository.insertFacultySessionDetails(facultySession);
			session.setAttribute("facultySessionId", facultySession.getSessionId());

			modelAndView.setViewName("facHomePage");
		} else {
			modelAndView.setViewName("facultyLogin");
			modelAndView.addObject("error", "Faculty Not Available !!!");
		}

		return modelAndView;
	}

	@PostMapping("/login/{id}")
	public String toLoginPage(@PathVariable("id") int id) {
		return "facultyLogin";
	}

}
