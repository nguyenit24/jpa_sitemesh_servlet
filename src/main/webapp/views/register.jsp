<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<h2>Đăng ký tài khoản</h2>
    <form action="<%= request.getContextPath() %>/register" method="post">
        <label for="fullname">Họ và tên:</label><br>
        <input type="text" id="fullname" name="fullname" required><br><br>

        <label for="phone">Số điện thoại:</label><br>
        <input type="text" id="phone" name="phone" required><br><br>

        <label for="email">Email:</label><br>
        <input type="email" id="email" name="email" required><br><br>

        <label for="passwd">Mật khẩu:</label><br>
        <input type="password" id="passwd" name="passwd" required><br><br>

        <!-- Checkbox is_admin -->
        <label>
            <input type="checkbox" name="is_admin" value="true">
            Là admin
        </label><br><br>

        <input type="submit" value="Đăng ký">
    </form>

    <p>Đã có tài khoản? <a href="<%= request.getContextPath() %>/login">Đăng nhập</a></p>