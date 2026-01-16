<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>회원가입</title>
</head>
<body>
<h2>회원가입</h2>
<form method="post" action="${pageContext.request.contextPath}/register">
    <label>아이디: <input type="text" name="username" required /></label><br />
    <label>비밀번호: <input type="password" name="password" required /></label><br />
    <input type="submit" value="회원가입" />
</form>
<c:if test="${not empty error}">
    <p style="color:red;">${error}</p>
</c:if>
<p><a href="${pageContext.request.contextPath}/login">로그인하기</a></p>
</body>
</html>
