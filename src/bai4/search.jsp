<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<html>
<head>
    <title>Kết quả tìm kiếm</title>
    <style>
        .red { color: red; }
        .orange { color: orange; }
        .green { color: green; }
        .badge { font-weight: bold; color: green; }
        .disabled {
            pointer-events: none;
            color: gray;
            text-decoration: none;
        }
    </style>
</head>
<body>

<!-- ================= HEADER ================= -->

<h2>
    Kết quả tìm kiếm cho:
    <c:out value="${keyword}" />
</h2>

<p>
    Tìm thấy ${fn:length(events)} sự kiện
</p>

<c:if test="${empty events}">
    <p>Không tìm thấy sự kiện nào phù hợp.</p>
</c:if>

<!-- ================= TABLE ================= -->

<c:if test="${not empty events}">
    <table border="1">
        <tr>
            <th>STT</th>
            <th>Tên sự kiện</th>
            <th>Ngày tổ chức</th>
            <th>Giá vé</th>
            <th>Vé còn lại</th>
            <th>Thao tác</th>
        </tr>

        <c:forEach var="event" items="${events}" varStatus="status">
            <tr>
                <!-- STT -->
                <td>${status.count}</td>

                <!-- Tên sự kiện (XSS SAFE) -->
                <td>
                    <c:out value="${event.name}" />
                </td>

                <!-- Ngày -->
                <td>${event.date}</td>

                <!-- Giá -->
                <td>
                    <c:choose>
                        <c:when test="${event.price == 0}">
                            <span class="badge">MIỄN PHÍ</span>
                        </c:when>
                        <c:otherwise>
                            <fmt:formatNumber value="${event.price}" type="number" />
                        </c:otherwise>
                    </c:choose>
                </td>

                <!-- Vé còn -->
                <td>
                    <c:choose>
                        <c:when test="${event.remainingTickets == 0}">
                            <span class="red">HẾT VÉ</span>
                        </c:when>

                        <c:when test="${event.remainingTickets < 10}">
                            <span class="orange">
                                Sắp hết (còn ${event.remainingTickets} vé)
                            </span>
                        </c:when>

                        <c:otherwise>
                            <span class="green">
                                ${event.remainingTickets}
                            </span>
                        </c:otherwise>
                    </c:choose>
                </td>

                <!-- Action -->
                <td>
                    <c:url var="bookUrl" value="/events/${event.id}/book"/>

                    <c:choose>
                        <c:when test="${event.remainingTickets == 0}">
                            <a href="#" class="disabled">Đặt vé</a>
                        </c:when>
                        <c:otherwise>
                            <a href="${bookUrl}">Đặt vé</a>
                        </c:otherwise>
                    </c:choose>
                </td>

            </tr>
        </c:forEach>
    </table>
</c:if>

<!-- ================= FOOTER ================= -->

<br/>

<!-- Event đầu tiên (guard null) -->
<c:if test="${not empty events}">
    <p>
        Sự kiện đầu tiên:
        ${fn:toUpperCase(events[0].name)}
    </p>
</c:if>

<!-- Độ dài keyword -->
<p>
    Số ký tự từ khóa:
    ${fn:length(keyword)} ký tự
</p>

</body>
</html>