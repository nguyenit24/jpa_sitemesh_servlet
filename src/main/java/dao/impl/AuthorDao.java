package dao.impl;

import config.JpaConfig;
import enitty.Author;
import jakarta.persistence.EntityManager;

public class AuthorDao {
	
	public void insert(Author author) {
		EntityManager em = JpaConfig.em();
		try {
			em.getTransaction().begin();
			em.persist(author);
			em.getTransaction().commit();
		} catch (Exception e) {
			e.printStackTrace();
			em.getTransaction().rollback();
		} finally {
			em.close();
		}
	}
	
	public Author findById(int id) {
		EntityManager em = JpaConfig.em();
		Author author = null;
		try {
			author = em.find(Author.class, id);
		} finally {
			em.close();
		}
		return author;
	}
	public Author findByName(String name) {
		EntityManager em = JpaConfig.em();
		Author author = null;
		try {
			author = em.createQuery("SELECT a FROM Author a WHERE a.author_name = :name", Author.class)
					.setParameter("name", name)
					.getSingleResult();
		} catch (Exception e) {
			
			return author;
		} finally {
			em.close();
		}
		return author;
	}
}
