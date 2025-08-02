package com.attendence.model;

import java.sql.Timestamp;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class FacultySession {

	private String facultyName;
	private String sessionId;
	private Timestamp loginTime;
	private Timestamp lastAccessTime;
	private boolean isActive;

}
