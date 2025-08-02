package com.attendence.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.attendence.model.Faculty;
import com.attendence.model.Student;
import com.attendence.service.FacultyImpl;
import com.attendence.service.LoggingAspectsUtility;
import com.attendence.service.StudentImpl;

@Controller
@RequestMapping("/pageProcess")
public class ProcessPageController {

	@Autowired
	LoggingAspectsUtility logs;

	FacultyImpl facImpl;
	StudentImpl stuImpl;

	public ProcessPageController(FacultyImpl facImpl, StudentImpl stuImpl) {
		// TODO Auto-generated constructor stub
		this.facImpl = facImpl;
		this.stuImpl = stuImpl;
	}

	@PostMapping("/processForm")
	public ModelAndView handleFormSubmission(@RequestParam("action") String action, Model model) {

		ModelAndView modelAndView = new ModelAndView();

		String message;

		// Handle different actions
		switch (action) {
		case "addFaculty":
			message = "You selected: Add Faculty";
			// Add logic for adding faculty
			model.addAttribute("message", message);
			modelAndView.setViewName("addFaculty");
			break;
		case "addStudent":
			message = "You selected: Add Student";
			model.addAttribute("message", message);
			modelAndView.setViewName("addStudent");
			break;
		case "viewStudent":
			message = "You selected: View Student";
			// Add logic for viewing student
			break;
		case "viewFaculty":
			message = "You selected: View Faculty";
			// Add logic for viewing faculty
			break;

		case "assignFaculty":
			message = "You selected: View AssignFaculty";
			model.addAttribute("message", message);
			Student students = new Student();

			List<Faculty> faculty = facImpl.getAllFaculty();
			List<Student> student = stuImpl.getAllStudent();

			// System.out.println(student);
			model.addAttribute("faculty", faculty);
			model.addAttribute("student", student);

			System.out.println(faculty);
			System.out.println(student);
			// get the student and faculty detail
			modelAndView.setViewName("AssignFaculty");
			break;
		default:
			message = "Invalid action selected!";
		}

		// Pass the message to the view

		return modelAndView; // Return the name of the JSP page to render
	}
}
