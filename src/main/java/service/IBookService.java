package service;

import java.util.List;

import enitty.Book;

public interface IBookService {	
	void insert(Book book);
	Book findById(int id);
	void update(Book book);
	void delete(int id);
	List<Book> findAll();
	List<Book> findAll(int page, int pageSize);
	long count();
	
}
