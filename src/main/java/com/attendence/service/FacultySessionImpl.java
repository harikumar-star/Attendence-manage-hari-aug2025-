package com.attendence.service;

import java.security.Timestamp;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.attendence.DbConnection.ConnectionPool;
import com.attendence.model.FacultySession;
import com.attendence.repo.FacultySessionRepository;

@Service
public class FacultySessionImpl implements FacultySessionRepository {

	@Autowired
	private ConnectionPool connectionPool;

	private PreparedStatement pstmt;

	private ResultSet rs;

	@Override
	public FacultySession findBySessionId(String sessionId) {
		// TODO Auto-generated method stub
		return null;
	}

	public int insertFacultySessionDetails(FacultySession facultySession) {
	    String checkQuery = "SELECT session_id FROM faculty_sessions WHERE session_id = ?";
	    String updateQuery = "UPDATE faculty_sessions SET faculty_name = ?, login_time = ?, last_access_time = ?, is_active = ? WHERE session_id = ?";
	    String insertQuery = "INSERT INTO faculty_sessions (faculty_name, session_id, login_time, last_access_time, is_active) VALUES (?, ?, ?, ?, ?)";

	    try (Connection connection = connectionPool.getConnection();
	         PreparedStatement checkStmt = connection.prepareStatement(checkQuery)) {

	        // Check if session_id already exists
	        checkStmt.setString(1, facultySession.getSessionId());
	        try (ResultSet rs = checkStmt.executeQuery()) {
	            if (rs.next()) {
	                // If session_id exists, update it
	                try (PreparedStatement updateStmt = connection.prepareStatement(updateQuery)) {
	                    updateStmt.setString(1, facultySession.getFacultyName());
	                    updateStmt.setTimestamp(2, facultySession.getLoginTime());
	                    updateStmt.setTimestamp(3, facultySession.getLastAccessTime());
	                    updateStmt.setBoolean(4, facultySession.isActive());
	                    updateStmt.setString(5, facultySession.getSessionId());

	                    int rowsUpdated = updateStmt.executeUpdate();
	                    if (rowsUpdated > 0) {
	                        System.out.println("Faculty session updated successfully!");
	                    }
	                    return rowsUpdated; // Return the number of rows updated
	                }
	            } else {
	                // If session_id doesn't exist, insert a new session
	                try (PreparedStatement insertStmt = connection.prepareStatement(insertQuery)) {
	                    insertStmt.setString(1, facultySession.getFacultyName());
	                    insertStmt.setString(2, facultySession.getSessionId());
	                    insertStmt.setTimestamp(3, facultySession.getLoginTime());
	                    insertStmt.setTimestamp(4, facultySession.getLastAccessTime());
	                    insertStmt.setBoolean(5, facultySession.isActive());

	                    int rowsInserted = insertStmt.executeUpdate();
	                    if (rowsInserted > 0) {
	                        System.out.println("Faculty session saved successfully!");
	                    }
	                    return rowsInserted; // Return the number of rows inserted
	                }
	            }
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    } catch (InterruptedException e1) {
	        e1.printStackTrace();
	    }

	    return 0; // Return 0 in case of failure
	}
}
