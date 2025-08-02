<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="java.time.LocalDateTime, java.time.format.DateTimeFormatter, java.time.DayOfWeek" %>

<%
    // Java 8 Date and Time API
    LocalDateTime now = LocalDateTime.now();
    DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    String currentDateTime = now.format(dateTimeFormatter);
    String currentDay = now.getDayOfWeek().toString(); // Gets day in uppercase (e.g., MONDAY)
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Attendance Management</title>
<style>
body {
	font-family: Arial, sans-serif;
	background-color: #f2f2f2;
	display: flex;
	justify-content: center;
	align-items: center;
	height: 100vh;
	margin: 0;
	flex-direction: column;
	position: relative;
}

.header-info {
	position: absolute;
	top: 20px;
	right: 30px;
	text-align: right;
	color: #333;
	font-size: 14px;
	font-weight: bold;
	background-color: #ffffff;
	padding: 10px;
	border-radius: 5px;
	box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
}

.form-container {
	background-color: #ffffff;
	padding: 20px;
	border-radius: 8px;
	box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
	width: 400px;
	text-align: center;
}

h2 {
	color: #333333;
}

label {
	font-size: 16px;
	color: #555555;
	display: block;
	margin-bottom: 8px;
	cursor: pointer;
	text-align: left;
}

input[type="radio"] {
	margin-right: 10px;
}

input[type="submit"] {
	background-color: #4CAF50;
	color: white;
	border: none;
	cursor: pointer;
	width: 100%;
	padding: 10px;
	border-radius: 4px;
	font-size: 16px;
	margin-top: 15px;
}

input[type="submit"]:hover {
	background-color: #45a049;
}
</style>
</head>
<body>

	<!-- Faculty Name, Date, Time, and Day in a Properly Aligned Box -->
	<div class="header-info">
		<c:if test="${not empty list}">
			Faculty: <c:out value="${list[0].faculty_name}" /><br>
		</c:if>
		Date: <%= currentDateTime %><br>
		Day: <%= currentDay.substring(0,1) + currentDay.substring(1).toLowerCase() %> <!-- Converts MONDAY to Monday -->
	</div>

	<div class="form-container">
		<h2>Student Home</h2>
		<form action="/studentQuiz/processQuiz" method="post">
			<!-- Iterate over the list to create dynamic radio buttons -->
			<c:forEach var="student" items="${list}">
				<label>
					<input type="radio" name="faculty_department" value="${student.faculty_department}" required>
					Take ${student.faculty_department} Quiz
				</label>
			</c:forEach>

			<!-- Submit button -->
			<input type="submit" value="Submit">
		</form>
	</div>

</body>
</html>