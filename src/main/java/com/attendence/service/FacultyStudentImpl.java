package com.attendence.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.attendence.DbConnection.ConnectionPool;
import com.attendence.repo.Faculty_Student;

@Service
public class FacultyStudentImpl implements Faculty_Student {

	@Autowired
	private ConnectionPool connectionPool;

	private PreparedStatement pstmt;

	private ResultSet rs;

	@Override
	public List<Map<String, Object>> getfacultyStudent() {
	    String selectQuery = "SELECT * FROM faculty_student";
	    List<Map<String, Object>> facultyStudents = new ArrayList<>();

	    try (Connection conn = connectionPool.getConnection();
	         PreparedStatement pstmt = conn.prepareStatement(selectQuery);
	         ResultSet resultSet = pstmt.executeQuery()) {

	        while (resultSet.next()) {
	            Map<String, Object> row = new HashMap<>();
	            row.put("faculty_name", resultSet.getString("faculty_name"));
	            row.put("faculty_department", resultSet.getString("faculty_department"));
	            row.put("faculty_token", resultSet.getString("faculty_token"));
	            row.put("student_name", resultSet.getString("student_name"));
	            row.put("student_email", resultSet.getString("student_email"));
	            row.put("stu_token", resultSet.getString("stu_token"));
	            row.put("stu_fac_Token", resultSet.getInt("stu_fac_Token"));
	            row.put("facemail", resultSet.getString("facemail"));

	            facultyStudents.add(row);
	        }

	    } catch (SQLException | InterruptedException e) {
	        e.printStackTrace();
	    }

	    return facultyStudents;
	}

}
