package controller;

import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;

import dao.impl.AuthorDao;
import enitty.Author;
import enitty.Book;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import service.IBookService;
import service.impl.BookService;

/**
 * Servlet implementation class AdminController
 */
@MultipartConfig(fileSizeThreshold = 1024 * 1024 * 2, // 2MB
		maxFileSize = 1024 * 1024 * 10, // 10MB
		maxRequestSize = 1024 * 1024 * 50)
@WebServlet(urlPatterns = { "/admin/home", "/admin/books", "/admin/books/create", "/admin/books/edit",
		"/admin/books/delete", "/admin/books/view" })
public class AdminController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public AdminController() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		IBookService bookService = new BookService();
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");
		String uri = request.getRequestURI();
		if (uri.endsWith("books") || uri.endsWith("home")) {
			int page = 1;
			int pageSize = 2;
			if (request.getParameter("page") != null) {
				page = Integer.parseInt(request.getParameter("page"));
			}
			List<Book> books = bookService.findAll(page, pageSize);
			long count = bookService.count();
			long totalPage = (long) Math.ceil((double) count / pageSize);
			request.setAttribute("books", books);
			request.setAttribute("totalPages", totalPage);
			request.setAttribute("page", page);
			request.getRequestDispatcher("/views/admin/books.jsp").forward(request, response);
		} else if (uri.contains("create")) {
			request.getRequestDispatcher("/views/admin/create_book.jsp").forward(request, response);
		} else if (uri.contains("edit")) {
			String bookid = request.getParameter("id");
			Book book = bookService.findById(Integer.parseInt(bookid));
			request.setAttribute("book", book);
			request.getRequestDispatcher("/views/admin/edit.jsp").forward(request, response);
		} else if (uri.contains("delete")) {
			String bookid = request.getParameter("id");
			bookService.delete(Integer.parseInt(bookid));
			response.sendRedirect(request.getContextPath() + "/admin/books");
		} else if (uri.contains("view")) {
			String bookid = request.getParameter("id");
			Book book = bookService.findById(Integer.parseInt(bookid));
			request.setAttribute("book", book);
			request.getRequestDispatcher("/views/admin/view_book.jsp").forward(request, response);
		} else {
			request.getRequestDispatcher("/views/admin/home.jsp").forward(request, response);
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		IBookService bookService = new BookService();
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");
		String uri = request.getRequestURI();

		if (uri.contains("create")) {
			String title = request.getParameter("title");
			String authorNames = request.getParameter("author_name");
			String publisher = request.getParameter("publisher");
			String isbnStr = request.getParameter("isbn");
			String priceStr = request.getParameter("price");
			String description = request.getParameter("description");
			String publishdate = request.getParameter("publishdate");
			String quantityStr = request.getParameter("quantity");
			String coverimage = "1.jpg"; // Xử lý upload file nếu cần
			// ghi hết biến bằng System.out.println để debug
			System.out.println("Title: " + title);
			System.out.println("Author Names: " + authorNames);
			System.out.println("Publisher: " + publisher);
			System.out.println("ISBN: " + isbnStr);
			System.out.println("Price: " + priceStr);
			System.out.println("Description: " + description);
			System.out.println("Publish Date: " + publishdate);
			System.out.println("Quantity: " + quantityStr);
			System.out.println("Cover Image: " + coverimage);

			// Kiểm tra null, empty cho các tham số
			if (title == null || publisher == null || isbnStr == null || priceStr == null || description == null
					|| publishdate == null || quantityStr == null || authorNames == null) {
				response.sendRedirect(request.getContextPath() + "/admin/books/create?error=missing");
				return;
			}

			int isbn = Integer.parseInt(isbnStr.trim());
			double price = Double.parseDouble(priceStr.trim());
			int quantity = Integer.parseInt(quantityStr.trim());

			// Xử lý nhiều tác giả
			HashSet<Author> authorSet = new HashSet<>();
			if (authorNames != null && !authorNames.trim().isEmpty()) {
				String[] authorArr = authorNames.split(",");
				AuthorDao authorDao = new AuthorDao();
				for (String name : authorArr) {
					String trimmedName = name.trim();
					if (!trimmedName.isEmpty()) {
						Author authorEntity = authorDao.findByName(trimmedName);
						if (authorEntity == null) {
							authorEntity = new Author();
							authorEntity.setAuthor_name(trimmedName);

							authorDao.insert(authorEntity);
							authorEntity = authorDao.findByName(trimmedName); // Đảm bảo lấy entity đã có id
						}
						authorSet.add(authorEntity);
					}
				}
			}

			Book book = new Book();
			book.setTitle(title);
			book.setAuthors(authorSet);
			book.setPublisher(publisher);
			book.setIsbn(isbn);
			book.setPrice(price);
			book.setCoverimage(coverimage);
			book.setDescription(description);
			book.setPublishdate(publishdate);
			book.setQuantity(quantity);

			String fname = "";
			String uploadPath = "D:/upload";
			File uploadDir = new File(uploadPath);
			if (!uploadDir.exists()) {
				uploadDir.mkdir();
			}
			try {
				Part part = request.getPart("coverimage");
				if (part != null && part.getSize() > 0) {
					fname = part.getSubmittedFileName();
					int index = fname.lastIndexOf(".");
					String ext = fname.substring(index);
					fname = System.currentTimeMillis() + ext;
					part.write(uploadPath + File.separator + fname);
					System.out.print(fname);
					book.setCoverimage(fname);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}

			// Lưu vào DB
			bookService.insert(book);
			response.sendRedirect(request.getContextPath() + "/admin/books");
		} else if (uri.contains("edit")) {
			String bookIdStr = request.getParameter("id");
			if (bookIdStr == null) {
			    response.sendRedirect(request.getContextPath() + "/admin/books?error=missing_id");
			    return;
			}
			int bookId = Integer.parseInt(bookIdStr);

			// Lấy dữ liệu đầu vào
			String title = request.getParameter("title");
			String authorNames = request.getParameter("author_name");
			String publisher = request.getParameter("publisher");
			String isbnStr = request.getParameter("isbn");
			String priceStr = request.getParameter("price");
			String description = request.getParameter("description");
			String publishdate = request.getParameter("publishdate");
			String quantityStr = request.getParameter("quantity");

			// Debug các biến
			System.out.println("Book ID: abcd" + bookId);
			System.out.println("Title: " + title);
			System.out.println("Author Names: " + authorNames);
			System.out.println("Publisher: " + publisher);
			System.out.println("ISBN: " + isbnStr);
			System.out.println("Price: " + priceStr);
			System.out.println("Description: " + description);
			System.out.println("Publish Date: " + publishdate);
			System.out.println("Quantity: " + quantityStr);

			// Kiểm tra null, empty cho các tham số
			if (title == null || publisher == null || isbnStr == null || priceStr == null || description == null
			        || publishdate == null || quantityStr == null || authorNames == null) {
			    response.sendRedirect(request.getContextPath() + "/admin/books/edit?id=" + bookId + "&error=missing");
			    return;
			}

			int isbn = Integer.parseInt(isbnStr.trim());
			double price = Double.parseDouble(priceStr.trim());
			int quantity = Integer.parseInt(quantityStr.trim());

			// Xử lý nhiều tác giả
			HashSet<Author> authorSet = new HashSet<>();
			if (authorNames != null && !authorNames.trim().isEmpty()) {
			    String[] authorArr = authorNames.split(",");
			    AuthorDao authorDao = new AuthorDao();
			    for (String name : authorArr) {
			        String trimmedName = name.trim();
			        if (!trimmedName.isEmpty()) {
			            Author authorEntity = authorDao.findByName(trimmedName);
			            if (authorEntity == null) {
			                authorEntity = new Author();
			                authorEntity.setAuthor_name(trimmedName);

			                authorDao.insert(authorEntity);
			                authorEntity = authorDao.findByName(trimmedName); // Đảm bảo lấy entity đã có id
			            }
			            authorSet.add(authorEntity);
			        }
			    }
			}

			// Lấy thông tin sách hiện tại từ DB
			Book book = bookService.findById(bookId);
			if (book == null) {
			    response.sendRedirect(request.getContextPath() + "/admin/books?error=not_found");
			    return;
			}

			book.setTitle(title);
			book.setAuthors(authorSet);
			book.setPublisher(publisher);
			book.setIsbn(isbn);
			book.setPrice(price);
			book.setDescription(description);
			book.setPublishdate(publishdate);
			book.setQuantity(quantity);

			// Xử lý upload file ảnh mới (nếu có)
			String fname = book.getCoverimage(); // giữ tên ảnh cũ nếu không upload mới
			String uploadPath = "D:/upload";
			File uploadDir = new File(uploadPath);
			if (!uploadDir.exists()) {
			    uploadDir.mkdir();
			}
			try {
			    Part part = request.getPart("coverimage"); // input name="coverimage"
			    if (part != null && part.getSize() > 0) {
			        fname = part.getSubmittedFileName();
			        int index = fname.lastIndexOf(".");
			        String ext = fname.substring(index);
			        fname = System.currentTimeMillis() + ext; // Đổi tên file cho khỏi trùng
			        part.write(uploadPath + File.separator + fname);
			        System.out.println("Updated image file: " + fname);
			        book.setCoverimage(fname); // Lưu tên file mới
			    }
			} catch (Exception e) {
			    e.printStackTrace();
			}

			bookService.update(book);
			response.sendRedirect(request.getContextPath() + "/admin/books");
		} else if (uri.contains("delete")) {
			int bookid = Integer.parseInt(request.getParameter("id"));
			bookService.delete(bookid);
			response.sendRedirect(request.getContextPath() + "/admin/books");
		}
		else {
			response.sendRedirect(request.getContextPath() + "/admin/home");
		}
	}

}
