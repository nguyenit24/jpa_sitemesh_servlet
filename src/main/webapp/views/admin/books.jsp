<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<!DOCTYPE html>
<table>
	<thead>
		<tr>
			<th>ID</th>
			<th>Tiêu đề</th>
			<th>Image</th>
			<th>ISBN</th>
			<th>Tac gia</th>
			<th>Publisher</th>
			<th>Actions</th>
		</tr>
	</thead>
	<tbody>
		<c:forEach var="b" items="${books}">
			<tr>
				<td>${b.bookid}</td>
				<td>${b.title}</td>
				<td><img width="200px" src="${pageContext.request.contextPath}/image?fname=${b.coverimage}"/></td>
				<td>${b.isbn}</td>
				<td>
					<c:forEach var="a" items="${b.authors}">
						        ${a.author_name}
						        <c:if test="${!fn:endsWith(a.author_name, '')}">,</c:if>
					</c:forEach>
				</td>
				<td>${b.publisher}</td>
				<td><a href="books/view?id=${b.bookid}">Xem</a> <a
					href="books/edit?id=${b.bookid}">Sửa</a> <a
					href="books/delete?id=${b.bookid}" onclick="return confirm('Xóa?')">Xóa</a>
				</td>
			</tr>
		</c:forEach>
	</tbody>
</table>

<a href="${pageContext.request.contextPath}/admin/books/create">Thêm mới</a>
<br />
<!-- Phân trang -->
<div>
    <c:if test="${totalPages > 0}">
        <c:forEach var="i" begin="1" end="${totalPages}">
            <c:choose>
                <c:when test="${i == page}">
                    <strong>${i}</strong>
                </c:when>
                <c:otherwise>
                    <a href="books?page=${i}">${i}</a>
                </c:otherwise>
            </c:choose>
            &nbsp;
        </c:forEach>
    </c:if>
 </div>