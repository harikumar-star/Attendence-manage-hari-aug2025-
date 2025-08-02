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
    <h1>FACULTY MANAGEMENT</h1>
    <form action="/admin/addFaculty" method="post">
        <!-- Name Field -->
        <div class="form-group">
            <label for="name">Name:</label>
            <input type="text" id="name" name="name" value="${faculty.name}" required>
        </div>
        
        <!-- Email Field -->
        <div class="form-group">
            <label for="email">Email:</label>
            <input type="email" id="email" name="email" value="${faculty.email}" required>
        </div>
        
        <!-- Phone Field -->
        <div class="form-group">
            <label for="phone">Phone:</label>
            <input type="text" id="phone" name="phone" value="${faculty.phone}" required>
        </div>
        
        <!-- Department Field -->
        <div class="form-group">
            <label for="department">Department:</label>
            <select id="department" name="department" required>
                <option value="">--Select Department--</option>
                <option value="ComputerScience" ${faculty.department == 'ComputerScience' ? 'selected' : ''}>Computer Science</option>
                <option value="Mathematics" ${faculty.department == 'Mathematics' ? 'selected' : ''}>Mathematics</option>
            </select>
        </div>
        
        <!-- Submit Button -->
        <div class="form-group">
            <button type="submit">Submit</button>
        </div>
    </form>

    <!-- Separate Form for Deleting Faculty -->
    <p style="color: red;">${error1}</p>
    <h2>DELETE FACULTY</h2>
    <form action="/admin/deleteFaculty" method="post">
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