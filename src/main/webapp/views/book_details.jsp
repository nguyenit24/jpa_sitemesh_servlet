<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>

<h2 class="mb-4 text-primary border-bottom pb-2">Chi tiết sách</h2>
    
    <div class="row g-4 bg-white shadow-sm p-4 rounded">
        <!-- Ảnh sách -->
        <div class="col-md-4 text-center">
            <img src="${pageContext.request.contextPath}/images/${book.coverimage}" 
                 alt="${book.title}" class="img-fluid rounded border">
        </div>
        
        <!-- Thông tin sách -->
        <div class="col-md-8">
            <p><b>Tiêu đề:</b> ${book.title}</p>
            <p><b>Mã ISBN:</b> ${book.isbn}</p>
            <p><b>Tác giả:</b>
                <c:forEach var="a" items="${book.authors}" varStatus="loop">
                    ${a.author_name}<c:if test="${!loop.last}">, </c:if>
                </c:forEach>
            </p>
            <p><b>Nhà xuất bản:</b> ${book.publisher}</p>
            <p><b>Ngày xuất bản:</b> ${book.publishdate}</p>
            <p><b>Giá:</b> <span class="text-danger fw-bold">${book.price} VNĐ</span></p>
            <p><b>Số lượng:</b> ${book.quantity}</p>
            <p><b>Mô tả:</b> ${book.description}</p>
            
            <!-- Review -->
            <h5 class="mt-4">Đánh giá (${fn:length(book.ratings)})</h5>
            <c:forEach var="r" items="${book.ratings}">
                <div class="border rounded p-2 mb-2">
                    <b>Người đánh giá:</b> ${r.user.fullname} <br> 
                    <b>Bình luận:</b> ${r.review_text} <br>
                    <b>Điểm:</b> <span class="badge bg-success">${r.rating}/5</span>
                </div>
            </c:forEach>

            <!-- Form đánh giá -->
            <form action="${pageContext.request.contextPath}/addRatting" method="post" class="mt-4">
                <input type="hidden" name="bookId" value="${book.bookid}">
                
                <div class="mb-3">
                    <label for="rating" class="form-label">Đánh giá (1-5):</label>
                    <input type="number" id="rating" name="rating" min="1" max="5" required class="form-control">
                </div>
                
                <div class="mb-3">
                    <label for="review_text" class="form-label">Bình luận:</label>
                    <textarea id="review_text" name="review_text" rows="3" class="form-control"></textarea>
                </div>
                
                <button type="submit" class="btn btn-primary">Gửi đánh giá</button>
            </form>
        </div>
    </div>

    <!-- Quay lại -->
    <div class="mt-4">
        <a class="btn btn-success" href="${pageContext.request.contextPath}/home">⬅ Quay lại danh sách</a>
    </div>