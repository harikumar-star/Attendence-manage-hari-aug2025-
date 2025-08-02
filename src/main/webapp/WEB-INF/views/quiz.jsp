<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Quiz</title>
</head>
<body>
    <h2>Quiz</h2>
    <form action="submitQuiz" method="post">
     <input type="hidden" name="selectedDepartment" value="${selectedDepartment}">
        <c:forEach var="question" items="${questions}">
            <div>
                <p><b>${question.question}</b></p>
                <input type="radio" name="${question.id}" value="${question.option1}"> ${question.option1}<br>
                <input type="radio" name="${question.id}" value="${question.option2}"> ${question.option2}<br>
                <input type="radio" name="${question.id}" value="${question.option3}"> ${question.option3}<br>
                <input type="radio" name="${question.id}" value="${question.option4}"> ${question.option4}<br>
            </div>
            <hr>
        </c:forEach>
        <input type="submit" value="Submit">
    </form>
</body>
</html>