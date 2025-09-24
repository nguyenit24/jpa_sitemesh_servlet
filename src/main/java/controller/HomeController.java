package controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import service.IBookService;
import service.impl.BookService;

/**
 * Servlet implementation class HomeController
 */
@WebServlet(urlPatterns = {"/home","/user/home", "/bookDetails"})
public class HomeController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public HomeController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		if (session == null || session.getAttribute("account") == null) {
			response.sendRedirect(request.getContextPath() + "/login");
			return;
		}
		String url = request.getRequestURI();
		
		if(url.contains("/bookDetails")) {
			String bookid = request.getParameter("bookId");
			IBookService bookService = new BookService();
			request.setAttribute("book", bookService.findById(Integer.parseInt(bookid)));
			request.getRequestDispatcher("/views/book_details.jsp").forward(request, response);
			return;
		} else if(url.contains("/home")) {
			IBookService bookService = new BookService();
			request.setAttribute("books", bookService.findAll());
			request.getRequestDispatcher("/views/content.jsp").forward(request, response);
			return;
		}
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
