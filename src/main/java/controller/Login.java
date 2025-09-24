package controller;

import java.io.IOException;

import enitty.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.IUserService;
import service.impl.UserServiceimpl;

/**
 * Servlet implementation class Login
 */
@WebServlet("/login")
public class Login extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Login() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		   if (request.getSession(false) != null && request.getSession(false).getAttribute("account") != null) {
	            response.sendRedirect(request.getContextPath() + "/watting");
	            return;
	        }

	        // Kiểm tra cookie "account"
//	        Cookie[] cookies = request.getCookies();
//	        if (cookies != null) {
//	            for (Cookie c : cookies) {
//	                if ("account".equals(c.getName())) {
//	                    String email = c.getValue();
//	                    IUserService userService = new UserServiceimpl();
//	                    User user = userService.findByEmail(email); // cần có hàm này trong service
//	                    if (user != null) {
//	                        request.getSession(true).setAttribute("account", user);
//	                        response.sendRedirect(request.getContextPath() + "/watting");
//	                        return;
//	                    }
//	                }
//	            }
//	        }

	        // Nếu có lỗi thì gửi lại
	        String error = request.getParameter("error");
	        if (error != null) {
	            request.setAttribute("error", error);
	        }

	        request.getRequestDispatcher("/views/login.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		IUserService userService = new UserServiceimpl();
	    String email = request.getParameter("email");
	    String password = request.getParameter("password");

	    var user = userService.Login(email, password);
	    if (user != null) {
	       // Tạo session
	        request.getSession(true).setAttribute("account", user);

	        // Tạo cookie lưu email (hoặc userId)
	        Cookie cookie = new Cookie("account", user.getEmail());
	        cookie.setMaxAge(60 * 60 * 24); // tồn tại 1 ngày
	        cookie.setHttpOnly(true);
	        cookie.setPath("/"); // áp dụng cho toàn bộ ứng dụng, giúp cookie được gửi đúng cách và	
	        // bảo mật hơn
	        response.addCookie(cookie);

	        // Redirect sau khi đăng nhập thành công
	        response.sendRedirect(request.getContextPath() + "/watting");
	    } else {
	        // Redirect kèm thông báo lỗi
	        response.sendRedirect(request.getContextPath()
	                + "/login?error=Login failed. Please check your email and password.");
	    }
	}

}
