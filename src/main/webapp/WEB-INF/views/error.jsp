<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<html>
<head>
<title>Error Page</title>
</head>
<body>
	<h2 style="color: red;">Error Occurred</h2>
	<p>User Error Message ${usererror}</p>
	<p>Status Code: ${responsestatus}</p>
	<p>Error Message: ${errorMessage}</p>
	<a href="/">Go Back</a>
</body>
</html>