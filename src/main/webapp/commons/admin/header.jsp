<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<header>
    <nav>
        <ul>
            <c:url value='/admin/home' var='homeUrl'/>
            <c:url value='/admin/products' var='productsUrl'/>
            <c:url value='/login' var='loginUrl'/>
            <c:url value='/admin' var='adminUrl'/>
            <li><a href="${homeUrl}">Trang Chủ</a></li>
            <li><a href="${productsUrl}">Sản phẩm</a></li>
            <li><a href="${loginUrl}">Đăng nhập</a></li>
            <li><a href="${adminUrl}">Trang quản trị</a></li>
        </ul>
    </nav>
</header>