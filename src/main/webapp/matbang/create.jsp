<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Thêm mặt bằng</title>
</head>
<body>

<h2>Thêm mặt bằng</h2>

<form action="${pageContext.request.contextPath}/matbang?action=create" method="post">
    ID: <input type="number" name="id"><br>
    Tên: <input type="text" name="ten"><br>
    Diện tích: <input type="number" step="0.1" name="dienTich"><br>
    Giá: <input type="number" step="0.1" name="gia"><br>
    <button type="submit">Lưu</button>
</form>

<a href="${pageContext.request.contextPath}/matbang">Quay lại</a>


</body>
</html>
