package com.attendence.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.attendence.model.Faculty;
import com.attendence.model.Student;
import com.attendence.repo.StudentFacultyAssignRepo;
import com.attendence.service.AdminUserPassValidation;
import com.attendence.service.FacultyImpl;
import com.attendence.service.LoggingAspectsUtility;
import com.attendence.service.StudentImpl;

@Controller
@RequestMapping("/admin")
public class AdminController {

	AdminUserPassValidation userPass;
	FacultyImpl faImpl;
	StudentImpl stuImpl;
	StudentFacultyAssignRepo stutoFac;

	@Autowired
	LoggingAspectsUtility logs;

	public AdminController(AdminUserPassValidation userPass, FacultyImpl faImpl, StudentImpl stuImpl,
			@Qualifier("stuToFacAssign") StudentFacultyAssignRepo stutoFac) {
		this.userPass = userPass;
		this.faImpl = faImpl;
		this.stuImpl = stuImpl;
		this.stutoFac = stutoFac;
	}

	@PostMapping("/studentToFacultyAssign")
	public String handleSelection(@RequestParam Map<String, String> allParams, Model model) {
	
		ModelAndView modelAndView = new ModelAndView();
		
		// Extract the primary identifiers
		String facultyIdentifier = allParams.get("facultyIdentifier");
		String studentIdentifier = allParams.get("studentIdentifier");

		// Extract additional details dynamically
		String facultyName = allParams.get("facultyName_" + facultyIdentifier);
		String facultyDepartment = allParams.get("facultyDepartment_" + facultyIdentifier);
		String facultyToken = allParams.get("facultyToken_" + facultyIdentifier);
		String facultyEmail = allParams.get("facultyemail_"+facultyIdentifier);

		String studentName = allParams.get("studentName_" + studentIdentifier);
		String studentEmail = allParams.get("studentEmail_" + studentIdentifier);
		String stuToken = allParams.get("studentToken_" + studentIdentifier);

		// Print or process the extracted data
		System.out.println("Faculty Details: " + facultyName + ", " + facultyDepartment + ", Token: " + facultyToken);
		System.out
				.println("Student Details: " + studentName + ", Email: " + studentEmail + " " + "stuToken" + stuToken);

		int status = stutoFac.insertStudentToAssigninTable(facultyName, facultyDepartment, facultyToken, studentName,
				studentEmail, stuToken,facultyEmail);

		if(status >0)
		{
			model.addAttribute("error", "Assign Success");
			return "AssignFaculty";
		}
		
		// Add data to the model to use in the view
		/*
		 * model.addAttribute("facultyName", facultyName);
		 * model.addAttribute("facultyDepartment", facultyDepartment);
		 * model.addAttribute("facultyToken", facultyToken);
		 * model.addAttribute("studentName", studentName);
		 * model.addAttribute("studentEmail", studentEmail);
		 */
		model.addAttribute("error", "Check The Error");
		return "AssignFaculty"; // Name of the JSP or HTML file to display success
	}

	@PostMapping("/deleteStudent")
	public ModelAndView deleteStudent(@RequestParam("email") String email) {
		// Example: Delete faculty record based on email
		ModelAndView modelAndView = new ModelAndView();
		boolean isDeleted = stuImpl.deleteStudentByEmail(email);

		if (isDeleted) {
			modelAndView.addObject("error1", "Deleted SuccessFully");
		} else {
			modelAndView.addObject("error1", "There is Problem in Deletion");
		}

		// Redirect back to the management page
		modelAndView.setViewName("addStudent");
		return modelAndView;
	}

	@PostMapping("/addStudent")
	public ModelAndView addStudent(@ModelAttribute("student") Student student) {
		ModelAndView modelAndView = new ModelAndView();
		int status = stuImpl.insertStudent(student);
		if (status > 0) {
			modelAndView.setViewName("addStudent");
			modelAndView.addObject("error", "Insert Success !!!");
		}
		return modelAndView;
	}

	@PostMapping("/deleteFaculty")
	public ModelAndView deleteFaculty(@RequestParam("email") String email) {
		// Example: Delete faculty record based on email
		ModelAndView modelAndView = new ModelAndView();
		boolean isDeleted = faImpl.deleteFacultyByEmail(email);

		if (isDeleted) {
			modelAndView.addObject("error1", "Deleted SuccessFully");
		} else {
			modelAndView.addObject("error1", "There is Problem in Deletion");
		}

		// Redirect back to the management page
		modelAndView.setViewName("addFaculty");
		return modelAndView;
	}

	@PostMapping("/addFaculty")
	public ModelAndView adminInsert(@ModelAttribute("faculty") Faculty faculty) {
		ModelAndView modelAndView = new ModelAndView();

		int status = faImpl.insertFaculty(faculty);
		if (status > 0) {
			modelAndView.setViewName("addFaculty");
			modelAndView.addObject("error", "Insert Success !!!");
		}

		return modelAndView;
	}

	@PostMapping("/adminLogin")
	public ModelAndView login(@RequestParam(name = "admin") String admin, @RequestParam(name = "pass") String pass) {
		ModelAndView modelAndView = new ModelAndView();

		boolean status = userPass.adminUserPass(admin, pass);

		if (status == true) {
			modelAndView.setViewName("adminMenu");
			modelAndView.addObject("error", "Login SuccessFull!");
		} else {
			modelAndView.setViewName("adminLogin");
			modelAndView.addObject("error", "Invalid username or password!");
		}

		return modelAndView;
	}

	@PostMapping("/login/{id}")
	public String check(@PathVariable("id") int id) {
		return "adminLogin";
	}

}
