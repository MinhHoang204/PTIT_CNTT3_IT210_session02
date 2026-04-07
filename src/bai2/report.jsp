<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Student Report</title>
</head>
<body>

<h2>Student Report</h2>

<table border="1">
    <tr>
        <th>Name</th>
        <th>Score</th>
        <th>Status</th>
    </tr>

    <!-- Duyệt danh sách bằng JSTL -->
    <c:forEach var="student" items="${studentList}">
        <tr>
            <!-- Chống XSS -->
            <td><c:out value="${student.name}" /></td>
            <td><c:out value="${student.score}" /></td>

            <!-- Điều kiện -->
            <td>
                <c:choose>
                    <c:when test="${student.score >= 5}">
                        Pass
                    </c:when>
                    <c:otherwise>
                        Fail
                    </c:otherwise>
                </c:choose>
            </td>
        </tr>
    </c:forEach>

</table>

<!-- In tham số từ request (có escape) -->
<p>
    Search keyword:
    <c:out value="${param.name}" />
</p>

<%-- Đây là comment nội bộ, không gửi về client --%>

</body>
</html>