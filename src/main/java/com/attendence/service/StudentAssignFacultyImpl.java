package com.attendence.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.attendence.DbConnection.ConnectionPool;
import com.attendence.exception.StudentAlreadyInDataBase;
import com.attendence.exception.UserNotFoundException;
import com.attendence.repo.StudentFacultyAssignRepo;

@Service
@Qualifier("stuToFacAssign")
public class StudentAssignFacultyImpl implements StudentFacultyAssignRepo {

	@Autowired
	private ConnectionPool connectionPool;

	private PreparedStatement pstmt;

	private ResultSet rs;

	@Override
	public int insertStudentToAssigninTable(String facultyName, String facultyDepartment, String facultyToken,
			String studentName, String studentEmail, String stuToken,String facEmail) {

		try (Connection conn = connectionPool.getConnection()) { // Try-with-resources for Connection
			try (PreparedStatement pstmtSelect = conn.prepareStatement("SELECT * FROM faculty_student WHERE faculty_name = ? AND faculty_department = ? AND faculty_token = ? AND student_name = ? AND student_email = ? AND stu_token = ? AND facEmail = ?")) { // Separate
				// PreparedStatement
				pstmtSelect.setString(1, facultyName);
				pstmtSelect.setString(2, facultyDepartment);
				pstmtSelect.setString(3, facultyToken);
				pstmtSelect.setString(4, studentName);
				pstmtSelect.setString(5, studentEmail);
				pstmtSelect.setString(6, stuToken);
				pstmtSelect.setString(7, facEmail);
			
				
				
				try (ResultSet rs = pstmtSelect.executeQuery()) { // Try-with-resources for ResultSet
					if (rs.next()) {

						throw new StudentAlreadyInDataBase(
								"Student Already Assigned With the Faculty Record Found in DB: ");
					}
				} // rs is automatically closed here
			} // pst

			
			String sql = "INSERT INTO faculty_student (faculty_name, faculty_department, faculty_token, student_name, student_email, stu_token,stu_fac_Token,facEmail) VALUES (?, ?, ?, ?, ?, ?,?,?)";

			try (PreparedStatement pstmtInsert = conn.prepareStatement(sql)) { // Separate
				// PreparedStatement
				pstmtInsert.setString(1, facultyName);
				pstmtInsert.setString(2, facultyDepartment);
				pstmtInsert.setString(3, facultyToken);
				pstmtInsert.setString(4, studentName);
				pstmtInsert.setString(5, studentEmail);
				pstmtInsert.setString(6, stuToken);

				Random random = new Random();
				int randomNumber = random.nextInt(3) + 100;
				System.out.println("Random number (100-102): " + randomNumber);

				pstmtInsert.setInt(7, randomNumber);
				pstmtInsert.setString(8, facEmail);

				int rowsInserted = pstmtInsert.executeUpdate();

				return rowsInserted > 0 ? 1 : 0; // Simplified return

			} // pstmtInsert is automatically closed here
		} catch (SQLException |

				InterruptedException e) { // Catch both exceptions
			e.printStackTrace(); // Or, better, use a logger!
			Thread.currentThread().interrupt(); // Re-interrupt the thread
			return 0; // Or throw a custom exception
		} // c

	}

}
