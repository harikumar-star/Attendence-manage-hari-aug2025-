<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Quiz Results</title>
</head>
<body>
    <h2>Your Results</h2>
    <p><b>Final Score: ${score} / ${totalQuestions}</b></p>

    <table border="1">
        <tr>
            <th>Question ID</th>
            <th>Your Answer</th>
            <th>Correct Answer</th>
            <th>Result</th>
        </tr>
        <c:forEach var="entry" items="${userResponses}">
            <tr>
                <td>${entry.key}</td>
                <td>${entry.value}</td>
                <td>${correctAnswers[entry.key]}</td>
                <td>
                    <c:choose>
                        <c:when test="${entry.value == correctAnswers[entry.key]}">
                            ✅ Correct
                        </c:when>
                        <c:otherwise>
                            ❌ Incorrect
                        </c:otherwise>
                    </c:choose>
                </td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>