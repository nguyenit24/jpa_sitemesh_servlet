<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Thêm Sách Mới</title>
    <style>
        td { padding: 6px; }
        input[type="text"], input[type="number"], input[type="date"], textarea { width: 300px; }
    </style>
</head>
<body>
    <h2>Thêm Sách Mới</h2>
    <form action="${pageContext.request.contextPath}/admin/books/create" method="post" enctype="multipart/form-data">
        <table>
            <tr>
                <td>Tiêu đề:</td>
                <td><input type="text" name="title" required /></td>
            </tr>
            <tr>
                <td>Ảnh bìa:</td>
                <td><input type="file" name="coverimage" accept="image/*" /></td>
            </tr>
            <tr>
                <td>ISBN:</td>
                <td><input type="text" name="isbn" required /></td>
            </tr>
            <tr>
                <td>Tác giả:</td>
                <td>
                    <input type="text" name="author_name" placeholder="Nhập tên tác giả, cách nhau bằng dấu phẩy" required />
                </td>
            </tr>
            <tr>
                <td>Nhà xuất bản:</td>
                <td><input type="text" name="publisher" required /></td>
            </tr>
            <tr>
                <td>Giá tiền:</td>
                <td><input type="number" step="0.01" name="price" required /></td>
            </tr>
            <tr>
                <td>Mô tả:</td>
                <td><textarea name="description" rows="3" required></textarea></td>
            </tr>
            <tr>
                <td>Ngày xuất bản:</td>
                <td><input type="date" name="publishdate" required /></td>
            </tr>
            <tr>
                <td>Số lượng:</td>
                <td><input type="number" name="quantity" min="1" required /></td>
            </tr>
        </table>
        <button type="submit">Lưu</button>
        <a href="${pageContext.request.contextPath}/admin/books">Quay lại danh sách</a>
    </form>
</body>
</html>