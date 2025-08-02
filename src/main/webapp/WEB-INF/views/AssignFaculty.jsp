<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>Assign Student to Faculty</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
        }

        label {
            font-weight: bold;
        }

        select {
            width: 400px;
            padding: 5px;
            margin: 10px 0;
        }

        button {
            padding: 10px 20px;
            font-size: 16px;
            background-color: #4CAF50;
            color: white;
            border: none;
            cursor: pointer;
            border-radius: 5px;
        }

        button:hover {
            background-color: #45a049;
        }

        .form-container {
            max-width: 600px;
            margin: 0 auto;
            padding: 20px;
            border: 1px solid #ddd;
            border-radius: 10px;
            background-color: #f9f9f9;
        }

        h1 {
            text-align: center;
            color: #333;
        }
    </style>
</head>
<body>
    <div class="form-container">
     <p style="color: red;">${error}</p>
        <h1>Assign Student to Faculty</h1>

        <form action="/admin/studentToFacultyAssign" method="post">
          <!-- Faculty Selection -->
    <label for="faculty">Select Faculty:</label>
    <select id="faculty" name="facultyIdentifier" required>
        <c:forEach var="faculty" items="${faculty}">
            <option value="${faculty.email}">
                Faculty Email : ${faculty.email} ,Faculty Name: ${faculty.name}, Department: ${faculty.department}, Employee Token: ${faculty.facToken}
            </option>
        </c:forEach>
    </select>
    <br><br>

    <!-- Hidden inputs for faculty details -->
    <c:forEach var="faculty" items="${faculty}">
        <input type="hidden" name="facultyName_${faculty.email}" value="${faculty.name}" />
        <input type="hidden" name="facultyDepartment_${faculty.email}" value="${faculty.department}" />
        <input type="hidden" name="facultyToken_${faculty.email}" value="${faculty.facToken}" />
         <input type="hidden" name="facultyemail_${faculty.email}" value="${faculty.email}" />
    </c:forEach>

    <!-- Student Selection -->
    <label for="student">Select Student:</label>
    <select id="student" name="studentIdentifier" required>
        <c:forEach var="student" items="${student}">
            <option value="${student.roll_number}">
                ${student.stuName} Roll Number: ${student.roll_number}, stuToken: ${student.stuToken}
                
            </option>
        </c:forEach>
    </select>
    <br><br>

    <!-- Hidden inputs for student details -->
    <c:forEach var="student" items="${student}">
        <input type="hidden" name="studentName_${student.roll_number}" value="${student.stuName}" />
        <input type="hidden" name="studentEmail_${student.roll_number}" value="${student.email}" />
        <input type="hidden" name="studentToken_${student.roll_number}" value="${student.stuToken}" />
    </c:forEach>

    <button type="submit">Submit</button>
</form>
    </div>
</body>
</html>