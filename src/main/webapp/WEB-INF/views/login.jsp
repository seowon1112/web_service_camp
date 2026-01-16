<!-- /WEB-INF/views/login.jsp -->
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Login</title>
</head>
<body>
<h2>Login</h2>
<form method="post" action="/login">
    <label>Username: <input type="text" name="username" /></label><br />
    <label>Password: <input type="password" name="password" /></label><br />
    <input type="submit" value="Login" />
</form>

<c:if test="${not empty error}">
    <p style="color:red;">${error}</p>
</c:if>

<hr>
<p>아직 회원이 아니신가요? <a href="${pageContext.request.contextPath}/register">회원가입</a></p>

</body>
</html>
