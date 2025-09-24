<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Chỉnh sửa Sách</title>
    <style>
        td { padding: 6px; }
        input[type="text"], input[type="number"], input[type="date"], textarea { width: 300px; }
        img.cover-img { max-width: 120px; max-height: 180px; display: block; margin-bottom: 8px; }
    </style>
</head>
<body>
    <h2>Chỉnh sửa Sách</h2>
    <form action="${pageContext.request.contextPath}/admin/books/edit" method="post" enctype="multipart/form-data">
        <input  name="id" value="${book.bookid}" readonly="readonly"/>
        <table>
            <tr>
                <td>Tiêu đề:</td>
                <td><input type="text" name="title" value="${book.title}" required /></td>
            </tr>
            <tr>
                <td>Ảnh bìa hiện tại:</td>
                <td>
                    <c:if test="${not empty book.coverimage}">
                        <img class="cover-img" src="${pageContext.request.contextPath}/image?fname=${book.coverimage}" alt="Ảnh bìa" />
                    </c:if>
                </td>
            </tr>
            <tr>
                <td>Chọn ảnh bìa mới:</td>
                <td>
                    <input type="file" name="coverimage" accept="image/*" />
                    <br><small>Nếu không chọn sẽ giữ ảnh cũ</small>
                </td>
            </tr>
            <tr>
                <td>ISBN:</td>
                <td><input type="text" name="isbn" value="${book.isbn}" required /></td>
            </tr>
            <tr>
                <td>Tác giả:</td>
                <td>
                    <input type="text" name="author_name"
                        value="<c:forEach var='a' items='${book.authors}' varStatus='loop'>${a.author_name}<c:if test='${!loop.last}'>, </c:if></c:forEach>" 
                        placeholder="Nhập tên tác giả, cách nhau bằng dấu phẩy" required />
                </td>
            </tr>
            <tr>
                <td>Nhà xuất bản:</td>
                <td><input type="text" name="publisher" value="${book.publisher}" required /></td>
            </tr>
            <tr>
                <td>Giá tiền:</td>
                <td><input type="number" step="0.01" name="price" value="${book.price}" required /></td>
            </tr>
            <tr>
                <td>Mô tả:</td>
                <td><textarea name="description" rows="3" required>${book.description}</textarea></td>
            </tr>
            <tr>
                <td>Ngày xuất bản:</td>
                <td><input type="date" name="publishdate" value="${book.publishdate}" required /></td>
            </tr>
            <tr>
                <td>Số lượng:</td>
                <td><input type="number" name="quantity" value="${book.quantity}" min="1" required /></td>
            </tr>
        </table>
        <button type="submit">Cập nhật</button>
        <a href="${pageContext.request.contextPath}/admin/books">Quay lại danh sách</a>
    </form>
</body>
</html>