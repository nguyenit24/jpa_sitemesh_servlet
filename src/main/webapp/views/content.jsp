<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Danh sách sách</title>
    <style>
        table.book-table {
        text-align: left;
            width: 700px;
            border: 1px solid black;
            border-collapse: collapse;
            margin-bottom: 20px;
        }
        table.book-table td {
            border: 1px solid black;
            padding: 10px;
            vertical-align: top;
        }
        .cover {
            width: 200px;
            text-align: center;
        }
        .cover img {
            width: 150px;
            height: 200px;
            object-fit: cover;
        }
    </style>
</head>
<body>
    <h2>Danh sách sách</h2>

    <c:forEach var="b" items="${books}">
        <table class="book-table" >
            <tr>
                <!-- Cột trái: ảnh bìa -->
                <td class="cover">
                    <img src="images/${b.coverimage}" alt="${b.title}">
                </td>
                <!-- Cột phải: thông tin -->
                <td>
                    <p><b>Tiêu đề:</b> ${b.title}</p>
                    <p><b>Mã isbn:</b> ${b.isbn}</p>
                    <p>
                        <p>
						<b>Tác giả:</b>
						<c:forEach var="a" items="${b.authors}">
						        ${a.author_name}<c:if
								test="${!fn:endsWith(a.author_name, '')}">,</c:if>
						</c:forEach>
					</p>
					</p>
                    <p><b>Publisher:</b> ${b.publisher}</p>
                    <p><b>Publisher_date:</b> ${b.publishdate}</p>
                    <p><b>Quantity:</b> ${b.quantity}</p>
                    <p><b>Review:</b> (${fn:length(b.ratings)})</p>
                </td>
                <td>
                    <a href="${pageContext.request.contextPath}/bookDetails?bookId=${b.bookid}">Xem chi tiết</a>
				<a href="${pageContext.request.contextPath}/delete?bookId=${b.bookid}">Xóa</a>

                </td>
                 
            </tr>
        </table>
    </c:forEach>
</body>
</html>
