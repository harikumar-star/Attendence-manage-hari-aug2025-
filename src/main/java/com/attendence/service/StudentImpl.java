package com.attendence.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.attendence.DbConnection.ConnectionPool;
import com.attendence.exception.UserNotFoundException;
import com.attendence.model.Faculty;
import com.attendence.model.Student;
import com.attendence.repo.StudentRepo;

@Service
public class StudentImpl implements StudentRepo {
	@Autowired
	private ConnectionPool connectionPool;

	private PreparedStatement pstmt;

	private ResultSet rs;

	@Override
	public int checkStudentLogin(String email) {
		// TODO Auto-generated method stub
		// SQL query to check if email and password match
		String selectQuery = "SELECT email FROM student WHERE email = ?";

		try (Connection conn = connectionPool.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(selectQuery)) {

			pstmt.setString(1, email);

			// Using password in the query

			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next()) {

					return 1; // Email & password matched
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return -1; // Indicating a database error
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		return 0; // Ema
	}

	@Override
	public List<Student> getAllStudent() {

		String getStudentQuery = "SELECT * FROM student ORDER BY id ASC";
		List<Student> studentList = new ArrayList<>();
		try (Connection conn = connectionPool.getConnection();
				PreparedStatement getstupstmt = conn.prepareStatement(getStudentQuery)) {

			ResultSet resultSet = getstupstmt.executeQuery();

			while (resultSet.next()) {
				int id = resultSet.getInt(1);
				String name = resultSet.getString(2);
				String roll_number = resultSet.getString(3);
				String email = resultSet.getString(4);
				int facToken = resultSet.getInt(5);

				Student student = new Student(name, roll_number, email, facToken);
				studentList.add(student);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return studentList;
	}

	// DELETE STUDENT
	public boolean deleteStudentByEmail(String email) {

		String deletebyEmail = "DELETE FROM STUDENT WHERE email = ?";
		try (Connection conn = connectionPool.getConnection();
				PreparedStatement stmt = conn.prepareStatement(deletebyEmail)) {

			// Set the email parameter dynamically
			stmt.setString(1, email);

			// Execute the delete query
			int rowsAffected = stmt.executeUpdate();

			// Check if a record was deleted
			if (rowsAffected > 0) {
				System.out.println(rowsAffected + " record(s) deleted.");
				return true;
			} else {
				System.out.println("No record found with email: " + email);
				return false;
			}
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public int insertStudent(Student student) {

		String selectQueryFindByEmail = "SELECT email FROM student WHERE email = ?";
		String insertStudentinDb = "INSERT INTO student (name, roll_number, email,stuToken) VALUES (?, ?, ?,?)";

		try (Connection conn = connectionPool.getConnection()) { // Try-with-resources for Connection
			try (PreparedStatement pstmtSelect = conn.prepareStatement(selectQueryFindByEmail)) { // Separate
																									// PreparedStatement
				pstmtSelect.setString(1, student.getEmail());
				try (ResultSet rs = pstmtSelect.executeQuery()) { // Try-with-resources for ResultSet
					if (rs.next()) {

						throw new UserNotFoundException(
								"Faculty already exists with email: " + student.getEmail() + "");
					}
				} // rs is automatically closed here
			} // pstmtSelect is automatically closed here

			try (PreparedStatement pstmtInsert = conn.prepareStatement(insertStudentinDb)) { // Separate
																								// PreparedStatement
				pstmtInsert.setString(1, student.getStuName());
				pstmtInsert.setString(2, student.getRoll_number());
				pstmtInsert.setString(3, student.getEmail());

				Random random = new Random();
				int randomNumber = random.nextInt(3) + 100;
				System.out.println("Random number (100-102): " + randomNumber);

				student.setStuToken(randomNumber);
				pstmtInsert.setInt(4, student.getStuToken());

				int rowsInserted = pstmtInsert.executeUpdate();

				return rowsInserted > 0 ? 1 : 0; // Simplified return

			} // pstmtInsert is automatically closed here
		} catch (SQLException | InterruptedException e) { // Catch both exceptions
			e.printStackTrace(); // Or, better, use a logger!
			Thread.currentThread().interrupt(); // Re-interrupt the thread
			return 0; // Or throw a custom exception
		} // conn is automatically closed here

	}

}
