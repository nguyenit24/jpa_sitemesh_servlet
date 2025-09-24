<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
	<%@ include file="/commons/user/header.jsp" %>
	
	<sitemesh:write property="body"/>
	
	<%@ include file="/commons/footer.jsp" %>
</body>
</html>