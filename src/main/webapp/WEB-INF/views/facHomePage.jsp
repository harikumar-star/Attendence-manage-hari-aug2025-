<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
	
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Attendance Management</title>
</head>
<style>
body {
	font-family: Arial, sans-serif;
	background-color: #f2f2f2;
	display: flex;
	justify-content: center;
	align-items: center;
	height: 100vh;
	margin: 0;
}

.form-container {
	background-color: #ffffff;
	padding: 20px;
	border-radius: 8px;
	box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
	width: 300px;
}

h2 {
	text-align: center;
	color: #333333;
}

label {
	font-size: 16px;
	color: #555555;
	display: block;
	margin-bottom: 8px;
}

input {
	width: 100%;
	padding: 10px;
	margin-bottom: 20px;
	border: 1px solid #ccc;
	border-radius: 4px;
	font-size: 14px;
}

input[type="radio"] {
	width: auto;
	margin-right: 10px;
}

input[type="submit"] {
	background-color: #4CAF50;
	color: white;
	border: none;
	cursor: pointer;
	width: 100%;
}

input[type="submit"]:hover {
	background-color: #45a049;
}
</style> 
<body>
	<div class="form-container">
		<h2>Faculty HomePage</h2>
		<form action="/faculty/faculty/markAttendence" method="post">
			<!-- Radio buttons for options -->
			<label>
			 <!-- Hidden field to store faculty session ID -->
            <input type="hidden" name="facultySessionId" value="${sessionScope.facultySessionId}">
               <input type="hidden" name="department" value="${department}">
                  <input type="hidden" name="facName" value="${facName}">
                 
                   <input type="hidden" name="tokenFac" value="${tokenFac}">
				<input type="radio" name="action" value="markAttendence" required>
				Mark Attendence To Student
			</label>
			<!-- Submit button -->
			<input type="submit" value="Submit">
		</form>
	</div>
</body>
</html>