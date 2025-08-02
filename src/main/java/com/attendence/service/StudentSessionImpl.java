package com.attendence.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.attendence.DbConnection.ConnectionPool;
import com.attendence.model.StudentSession;
import com.attendence.repo.StudentSessionRepo;

@Service
public class StudentSessionImpl implements StudentSessionRepo {

	@Autowired
	private ConnectionPool connectionPool;

	private PreparedStatement pstmt;

	private ResultSet rs;
	
	@Override
	public int insertStudentSessionDetailsFirstTime(StudentSession stuSession) {
		 String insertSessionQuery = "INSERT INTO student_session (student_email, session_id, login_time, last_access_time, is_active) VALUES (?, ?, ?, ?, ?)";

		    try (Connection conn = connectionPool.getConnection();
		         PreparedStatement pstmtInsert = conn.prepareStatement(insertSessionQuery)) {

		        // Insert data into database
		        pstmtInsert.setString(1, stuSession.getStuName());
		        pstmtInsert.setString(2, stuSession.getSessionId());
		        pstmtInsert.setTimestamp(3, stuSession.getLoginTime());
		        pstmtInsert.setTimestamp(4, stuSession.getLastAccessTime());
		        pstmtInsert.setBoolean(5, stuSession.isActive());

		        int rowsInserted = pstmtInsert.executeUpdate();
		        return rowsInserted > 0 ? 1 : 0; // Return 1 if inserted successfully, else 0

			} catch (SQLException | InterruptedException e) {
		        e.printStackTrace();
		    }
		    return 0; // Return 0 if ins
	}

	@Override
	public String checkEmailInSessionTable(String stuEmail) {
		String checkQuery = "SELECT session_id FROM student_session WHERE student_email = ?";
		String updateQuery = "UPDATE student_session SET login_time = ?, last_access_time = ?, is_active = ? WHERE session_id = ?";

		try (Connection connection = connectionPool.getConnection();
				PreparedStatement checkStmt = connection.prepareStatement(checkQuery)) {

			// Check if student_email exists
			checkStmt.setString(1, stuEmail);
			try (ResultSet rs = checkStmt.executeQuery()) {
				if (rs.next()) {
					String sessionId = rs.getString("session_id");

					// If session_id exists, update the session details
					try (PreparedStatement updateStmt = connection.prepareStatement(updateQuery)) {
						updateStmt.setTimestamp(1, new Timestamp(System.currentTimeMillis())); // Login time
						updateStmt.setTimestamp(2, new Timestamp(System.currentTimeMillis())); // Last access time
						updateStmt.setBoolean(3, true); // Assuming session is active
						updateStmt.setString(4, sessionId); // Use existing session_id

						int rowsUpdated = updateStmt.executeUpdate();
						if (rowsUpdated > 0) {
							System.out.println("Student session updated successfully!");
						}
					}

					return sessionId; // Return session_id after updating
				}
			}

		} catch (SQLException | InterruptedException e) {
			e.printStackTrace();
		}

		return null; // Return null if session not found
	}

	
}
