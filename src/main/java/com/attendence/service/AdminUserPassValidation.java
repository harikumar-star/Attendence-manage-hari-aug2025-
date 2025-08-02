package com.attendence.service;

import org.springframework.stereotype.Service;

@Service
public class AdminUserPassValidation {

	public boolean adminUserPass(String admin, String pass) {
		// both has values
		// only string values
		if (admin.equalsIgnoreCase("admin") && pass.equalsIgnoreCase("pass")) {
		return true;
		}
		return false;
	}

}
