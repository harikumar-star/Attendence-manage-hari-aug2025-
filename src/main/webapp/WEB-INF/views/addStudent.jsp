<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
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

input[type="submit"] {
	background-color: #4CAF50;
	color: white;
	border: none;
	cursor: pointer;
}

input[type="submit"]:hover {
	background-color: #45a049;
}
</style>
<body>
	<!-- Display error message if present -->
	
<div class="form-container">
    <p style="color: red;">${error}</p>
    <h1>ADD STUDENT</h1>
    <form action="/admin/addStudent" method="post">
        <!-- Name Field -->
        <div class="form-group">
            <label for="name">Name:</label>
            <input type="text" id="name" name="stuName" value="${student.stuName}" required>
        </div>
        
        <!-- Email Field -->
        <div class="form-group">
            <label for="email">Roll-Number:</label>
            <input type="text" id="email" name="roll_number" value="${student.roll_number}" required>
       
        </div>
        
        <!-- Phone Field -->
        <div class="form-group">
            <label for="phone">Email:</label>
            <input type="email" id="phone" name="email" value="${student.email}" required>
        </div>
        
        
        <!-- Submit Button -->
        <div class="form-group">
            <button type="submit">Submit</button>
        </div>
    </form>

    <!-- Separate Form for Deleting Faculty -->
    <p style="color: red;">${error1}</p>
    <h2>DELETE STUDENT</h2>
    <form action="/admin/deleteStudent" method="post">
        <!-- Email Field for Deletion -->
        <div class="form-group">
            <label for="deleteEmail">Email:</label>
            <input type="email" id="deleteEmail" name="email" placeholder="Enter email to delete" required>
        </div>

        <!-- Delete Button -->
        <div class="form-group">
            <button type="submit" onclick="return confirm('Are you sure you want to delete this record?')">Delete</button>
        </div>
    </form>
    <br>
    <a href="javascript:void(0);"
			onclick="submitPostRequest('/student/login/3')">
			<button>Back</button>
		</a>
</div>
</body>
</html>