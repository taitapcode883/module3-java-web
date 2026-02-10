<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Danh sách mặt bằng</title>
</head>
<body>

<h2>Danh sách mặt bằng</h2>

<a href="matbang?action=create">Thêm mới</a>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Tên</th>
        <th>Diện tích</th>
        <th>Giá</th>
        <th>Hành động</th>
    </tr>

    <c:forEach var="mb" items="${list}">
        <tr>
            <td>${mb.id}</td>
            <td>${mb.ten}</td>
            <td>${mb.dienTich}</td>
            <td>${mb.gia}</td>
            <td>
                <a href="matbang?action=delete&id=${mb.id}"
                   onclick="return confirm('Xóa?')">Xóa</a>
            </td>
        </tr>
    </c:forEach>

</table>

</body>
</html>
