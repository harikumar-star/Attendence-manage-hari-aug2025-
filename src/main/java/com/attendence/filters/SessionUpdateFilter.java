package com.attendence.filters;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.attendence.repo.StudentSessionRepo;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Component
@WebFilter("/*") // Applies to all requests // f12 - > application ->SSID for cookie
public class SessionUpdateFilter implements Filter {

	@Autowired
	StudentSessionRepo stuRepo;

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		// TODO Auto-generated method stub
		HttpServletRequest httpRequest = (HttpServletRequest) request;
		HttpSession session = httpRequest.getSession(false);

		if (session != null) {

			System.out.println("User Attribute: " + session.getAttribute("stuEmail"));

			String stuEmail = (String) session.getAttribute("stuEmail");
			System.out.println("The Filter Email ====" + stuEmail);
			String status = stuRepo.checkEmailInSessionTable(stuEmail);
			System.out.println("The Status ==>" + status);
		} else {
			System.out.println("No active session found!");
		}

		chain.doFilter(request, response);
	}

}
