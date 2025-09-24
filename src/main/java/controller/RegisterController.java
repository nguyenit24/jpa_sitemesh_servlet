package controller;

import java.io.IOException;
import java.sql.Date;

import enitty.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.IUserService;
import service.impl.UserServiceimpl;

/**
 * Servlet implementation class RegisterController
 */
@WebServlet("/register")
public class RegisterController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RegisterController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.getRequestDispatcher("/views/register.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String fullname = request.getParameter("fullname");
        String phoneStr = request.getParameter("phone");
        String email = request.getParameter("email");
        String passwd = request.getParameter("passwd");
        
        int phone = 0;
        try {
            phone = Integer.parseInt(phoneStr);
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Số điện thoại không hợp lệ!");
            request.getRequestDispatcher("/views/register.jsp").forward(request, response);
            return;
        }
        
        boolean isAdmin = request.getParameter("is_admin") != null;
        
        User user = new User();
        user.setFullname(fullname);
        user.setPhone(phone);
        user.setEmail(email);
        user.setPasswd(passwd);
        Date date = new Date(System.currentTimeMillis());
        user.setSignupdate( date);   // ngày đăng ký = hôm nay
        user.setLast_login(date);         // chưa đăng nhập
        user.setIs_admin(isAdmin);        // mặc định false, trừ khi chọn

        IUserService userService = new UserServiceimpl();
        userService.register(user);

        response.sendRedirect(request.getContextPath() + "/login");
	}

}
