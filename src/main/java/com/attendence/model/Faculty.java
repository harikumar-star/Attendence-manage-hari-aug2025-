package com.attendence.model;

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
public class Faculty {

	private String name;
	private String email;
	private String phone;
	private String department;
	private int facToken;
	
	

}
