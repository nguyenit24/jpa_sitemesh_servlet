package service.impl;

import java.util.List;

import dao.IBooKDao;
import dao.impl.BookDao;
import enitty.Book;
import service.IBookService;

public class BookService implements IBookService{
	private IBooKDao bookDao = new BookDao();

	@Override
	public void insert(Book book) {
		// TODO Auto-generated method stub
			bookDao.insert(book);
	}

	@Override
	public Book findById(int id) {
		
		return bookDao.findById(id);
	}

	@Override
	public void update(Book book) {
		bookDao.update(book);
		
	}

	@Override
	public void delete(int id) {
		bookDao.delete(id);
	}

	@Override
	public List<Book> findAll() {
		return bookDao.findAll();
	}

	@Override
	public List<Book> findAll(int page, int pageSize) {
		return bookDao.findAll(page, pageSize);
	}

	@Override
	public long count() {
		return bookDao.count();
	}
	
	

}
