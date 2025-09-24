package dao.impl;

import java.util.List;

import config.JpaConfig;
import dao.IBooKDao;
import enitty.Book;
import jakarta.persistence.EntityManager;

public class BookDao implements IBooKDao{

	@Override
	public void insert(Book book) {
		EntityManager em = JpaConfig.em();
		try {
			em.getTransaction().begin();
			em.persist(book);
			em.getTransaction().commit();
		} catch (Exception e) {
			e.printStackTrace();
			em.getTransaction().rollback();
		} finally {
			em.close();
		}
	}

	@Override
	public Book findById(int id) {
		EntityManager em = JpaConfig.em();
		try {
			return em.find(Book.class, id);
		} finally {
			em.close();
		}
	}

	@Override
	public void update(Book book) {
		EntityManager em = JpaConfig.em();
		try {
			em.getTransaction().begin();
			em.merge(book);
			em.getTransaction().commit();
		} catch (Exception e) {
			e.printStackTrace();
			em.getTransaction().rollback();
		} finally {
			em.close();
		}
	}

	@Override
	public void delete(int id) {
		EntityManager em = JpaConfig.em();
		try {
			em.getTransaction().begin();
			Book book = em.find(Book.class, id);
			if (book != null) {
				em.remove(book);
			}
			em.getTransaction().commit();
		} catch (Exception e) {
			e.printStackTrace();
			em.getTransaction().rollback();
		} finally {
			em.close();
		}
	}

	@Override
	public List<Book> findAll() {
		EntityManager em = JpaConfig.em();
		try {
			return em.createQuery("SELECT b FROM Book b", Book.class).getResultList();
		} finally {
			em.close();
		}
	}

	@Override
	public List<Book> findAll(int page, int pageSize) {
		EntityManager em = JpaConfig.em();
		try {
			return em.createQuery("SELECT b FROM Book b", Book.class)
				.setFirstResult((page - 1) * pageSize)
				.setMaxResults(pageSize)
				.getResultList();
		} finally {
			em.close();
		}
	}

	@Override
	public long count() {
		EntityManager em = JpaConfig.em();
		try {
			return em.createQuery("SELECT COUNT(b) FROM Book b", Long.class).getSingleResult();
		} finally {
			em.close();
		}
	}
}