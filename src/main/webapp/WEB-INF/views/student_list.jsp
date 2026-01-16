<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="container mt-4">
    <h2>학생 목록</h2>
    <a href="form" class="btn btn-primary mb-3">+ 학생 추가</a>
    <table class="table table-bordered">
        <thead>
            <tr><th>ID</th><th>이름</th><th>이메일</th><th>작업</th></tr>
        </thead>
        <tbody>
            <c:forEach var="s" items="${students}">
                <tr>
                    <td>${s.id}</td>
                    <td>${s.name}</td>
                    <td>${s.email}</td>
                    <td>
                        <a href="form?id=${s.id}" class="btn btn-sm btn-warning">수정</a>
                        <a href="delete?id=${s.id}" class="btn btn-sm btn-danger">삭제</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>
