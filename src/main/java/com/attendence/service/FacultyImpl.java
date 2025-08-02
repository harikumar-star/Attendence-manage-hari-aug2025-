package com.attendence.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.attendence.DbConnection.ConnectionPool;
import com.attendence.exception.UserNotFoundException;
import com.attendence.model.Faculty;
import com.attendence.repo.FacultyRepo;

@Service
public class FacultyImpl implements FacultyRepo {

	@Autowired
	private ConnectionPool connectionPool;

	private PreparedStatement pstmt;

	private ResultSet rs;

	@Value("${deletebyEmail}")
	private String deletebyEmail;

	public int insertAttendance(List<Map<String, String>> attendanceList) {
		
		System.out.println("Attendence List ==="+attendanceList);
	    String sqlCheck = "SELECT COUNT(*) FROM attendance WHERE  attendance_date = ?";
	    String sqlInsert = "INSERT INTO attendance (faculty_token, student_token, faculty_email, student_email, department, status, attendance_date) VALUES (?, ?, ?, ?, ?, ?, ?)";

	    int insertedCount = 0;

	    try (Connection conn = connectionPool.getConnection();
	         PreparedStatement checkStmt = conn.prepareStatement(sqlCheck);
	         PreparedStatement insertStmt = conn.prepareStatement(sqlInsert)) {

	        for (Map<String, String> record : attendanceList) {
	            String facultyToken = record.get("faculty_token");
	            String studentToken = record.get("stu_token");
	            String currentDate = record.get("currentDate");

	            // Step 1: Check if record already exists
	           
	            checkStmt.setString(1, currentDate);

	            try (ResultSet rs = checkStmt.executeQuery()) {
	                if (rs.next() && rs.getInt(1) > 0) {
	                    System.out.println("Skipping duplicate: " + record);
	                    continue; // Skip duplicate
	                }
	            }

	            // Step 2: Insert only if not duplicate
	            insertStmt.setString(1, facultyToken);
	            insertStmt.setString(2, studentToken);
	            insertStmt.setString(3, record.get("faculty_email"));
	            insertStmt.setString(4, record.get("student_email"));
	            insertStmt.setString(5, record.get("department"));
	            insertStmt.setString(6, record.get("status"));
	            insertStmt.setString(7, currentDate);
	            insertStmt.addBatch(); // Add to batch
	        }

	        // Step 3: Execute batch insert
	        int[] insertedCounts = insertStmt.executeBatch();
	        insertedCount = insertedCounts.length;
	        System.out.println("Batch insert completed. Rows inserted: " + insertedCount);

	    } catch (SQLException | InterruptedException e) {
	        e.printStackTrace();
	    }

	    return insertedCount;
	}
	public List<Object[]> getAssignedStudentandFaculty(String facemail) {

		String sql = "SELECT * FROM faculty_student WHERE facemail = ?";
		List<Object[]> assignedStuFac = new LinkedList<>();

		try (Connection conn = connectionPool.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

			// Set the parameter value before executing the query
			pstmt.setString(1, facemail);

			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {
					Object[] row = new Object[9]; // Create an Object array for each row (8 fields)
					row[0] = rs.getInt("id");
					row[1] = rs.getString("faculty_name");
					row[2] = rs.getString("faculty_department");
					row[3] = rs.getString("faculty_token");
					row[4] = rs.getString("student_name");
					row[5] = rs.getString("student_email");
					row[6] = rs.getString("stu_token");
					row[7] = rs.getInt("stu_fac_Token");
					row[8] = rs.getString("facemail");

					assignedStuFac.add(row);
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} catch (InterruptedException e1) {
			e1.printStackTrace();
		}

		return assignedStuFac;
	}

	public int checkFacultytoLogin(String email, String department) {
		// SQL query to check if email and password match
		String selectQuery = "SELECT email,department FROM faculty WHERE email = ? and department=?";

		try (Connection conn = connectionPool.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(selectQuery)) {

			pstmt.setString(1, email);
			pstmt.setString(2, department);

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
		return 0; // Email or password did not match
	}

	public List<Faculty> getAllFaculty() {
		// TODO Auto-generated method stub
		String getfacultyQuery = "SELECT * FROM faculty ORDER BY id ASC";
		List<Faculty> facultyList = new ArrayList<>();
		try (Connection conn = connectionPool.getConnection();
				PreparedStatement getFacultypstmt = conn.prepareStatement(getfacultyQuery)) {

			ResultSet resultSet = getFacultypstmt.executeQuery();

			while (resultSet.next()) {
				int id = resultSet.getInt(1);
				String name = resultSet.getString(2);
				String email = resultSet.getString(3);
				String phone = resultSet.getString(4);
				String department = resultSet.getString(5);
				int facToken = resultSet.getInt(6);

				Faculty facultyListConstructor = new Faculty(name, email, phone, department, facToken);
				facultyList.add(facultyListConstructor);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return facultyList;
	}

	// DELETE FACULTY
	public boolean deleteFacultyByEmail(String email) {

		System.out.println(deletebyEmail + email);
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

	// INSERT FACULTY
	@Override
	public int insertFaculty(Faculty faculty) {

		String selectQueryFindByEmail = "SELECT email FROM faculty WHERE email = ?";
		String insertFacultyinDb = "INSERT INTO faculty (name, email, phone, department,factoken) VALUES (?, ?, ?, ?,?)";

		try (Connection conn = connectionPool.getConnection()) { // Try-with-resources for Connection
			try (PreparedStatement pstmtSelect = conn.prepareStatement(selectQueryFindByEmail)) { // Separate
																									// PreparedStatement
				pstmtSelect.setString(1, faculty.getEmail());
				try (ResultSet rs = pstmtSelect.executeQuery()) { // Try-with-resources for ResultSet
					if (rs.next()) {

						throw new UserNotFoundException(
								"Faculty already exists with email: " + faculty.getEmail() + "");
					}
				} // rs is automatically closed here
			} // pstmtSelect is automatically closed here

			try (PreparedStatement pstmtInsert = conn.prepareStatement(insertFacultyinDb)) { // Separate
																								// PreparedStatement
				pstmtInsert.setString(1, faculty.getName());
				pstmtInsert.setString(2, faculty.getEmail());
				pstmtInsert.setString(3, faculty.getPhone());
				pstmtInsert.setString(4, faculty.getDepartment());

				Random random = new Random();
				int randomNumber = random.nextInt(3) + 100;
				System.out.println("Random number (100-102): " + randomNumber);

				faculty.setFacToken(randomNumber);
				pstmtInsert.setInt(5, faculty.getFacToken());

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
