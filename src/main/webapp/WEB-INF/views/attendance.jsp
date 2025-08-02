<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1" %>
<%@ page import="java.util.List" %>
<%@ page import="java.time.LocalDate" %>

<!DOCTYPE html>
<html>
<head>
    <title>Mark Attendance</title>
</head>
<body>

    <h2>Mark Attendance</h2>
    <p><b>Welcome :</b> <%= request.getAttribute("facName") %></p>
    <p><b>Today is :</b> <%= request.getAttribute("day") %></p>
    <p><b>Current Date :</b> <%= request.getAttribute("currentDate") %></p>

    <form action="/faculty/saveAttendence" method="post">
        <%-- Display error message if present --%>
        <% if (request.getAttribute("error") != null) { %>
            <p style="color: red;"><%= request.getAttribute("error") %></p>
        <% } %>

        <table border="1">
            <thead>
                <tr>
                    <th>Faculty Name</th>
                    <th>Department</th>
                    <th>Faculty Token</th>
                    <th>Faculty Email</th>
                    <th>Student Name</th>
                    <th>Student Email</th>
                    <th>Student Token</th>
                    <th>Status</th>
                    <th>Current Date</th>
                </tr>
            </thead>
            <tbody>
                <%
                List<Object[]> stacFac = (List<Object[]>) request.getAttribute("stacFac");
                LocalDate currentDate = (LocalDate) request.getAttribute("currentDate");

                if (stacFac != null && !stacFac.isEmpty()) {
                    int index = 0; // Index for grouping radio buttons
                
                    for (Object[] row : stacFac) {
                        String facultyToken = (row[3] != null) ? row[3].toString() : "";
                        String studentToken = (row[6] != null) ? row[6].toString() : "";
                        String department = (row[2] != null) ? row[2].toString() : "";
                        String facultyEmail = (row[8] != null) ? row[8].toString() : "";
                        String studentEmail = (row[5] != null) ? row[5].toString() : "";
                        String facultyName = (row[1] != null) ? row[1].toString() : "";
                        String studentName = (row[4] != null) ? row[4].toString() : "";
                %>
                <tr>
                    <td><%= facultyName %></td>
                    <td><%= department %></td>
                    <td><%= facultyToken %></td>
                    <td><%= facultyEmail %></td>
                    <td><%= studentName %></td>
                    <td><%= studentEmail %></td>
                    <td><%= studentToken %></td>
                    
                    <td>
                        <input type="hidden" name="faculty_token[]" value="<%= facultyToken %>">
                        <input type="hidden" name="stu_token[]" value="<%= studentToken %>">
                        <input type="hidden" name="department[]" value="<%= department %>">
                        <input type="hidden" name="faculty_email[]" value="<%= facultyEmail %>">
                        <input type="hidden" name="student_email[]" value="<%= studentEmail %>">
                        <input type="hidden" name="currentDate[]" value="<%= currentDate %>">
                        
                        <input type="radio" name="status[<%= index %>]" value="Present" required> Present
                        <input type="radio" name="status[<%= index %>]" value="Absent" required> Absent
                    </td>
                    <td><%= currentDate %></td>
                </tr>
                <%
                        index++; // Increment index for unique radio button grouping
                    }
                } else {
                %>
                    <tr><td colspan="9" style="text-align: center; color: red;">No data available</td></tr>
                <%
                }
                %>
            </tbody>
        </table>

        <br>
        <button type="submit">Submit Attendance</button>
    </form>

</body>
</html>