package dao;

import java.util.List;

import enitty.Book;

import jakarta.persistence.EntityManager;

public interface IBooKDao {
	EntityManager em = null;
	void insert(Book book);
	Book findById(int id);
	void update(Book book);
	void delete(int id);
	List<Book> findAll();
	List<Book> findAll(int page, int pageSize);
	long count();
}