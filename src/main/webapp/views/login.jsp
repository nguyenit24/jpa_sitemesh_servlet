<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

 <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
 
 <h2 >Đăng Nhập</h2>

    <c:if test="${error != null}">
        <div>${error}</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/login" method="post">

        <div >
            <label >Tài khoản Email</label>
            <input type="text" name="email"  placeholder="Nhập tài khoản email">
        </div>

        <div >
            <label >Mật khẩu</label>
            <input type="password" name="password" placeholder="Nhập mật khẩu">
        </div>
        <button type="submit">Đăng Nhập</button>

        <div >
            <a href="${pageContext.request.contextPath}/register">Tạo tài khoản mới</a>
        </div>
    </form>