package dao.impl;

import java.util.List;

import config.JpaConfig;
import dao.IUserDao;
import enitty.User;
import jakarta.persistence.EntityManager;

public class UserDao implements IUserDao{

	EntityManager em = null;
	
	@Override
	public void insert(User user) {
		em = JpaConfig.em();
		try {
			em.getTransaction().begin();
			em.persist(user);
			em.getTransaction().commit();
		} catch (Exception e) {
			e.printStackTrace();
			em.getTransaction().rollback();
		} finally {
			em.close();
		}
	}

	@Override
	public User checkExistEmail(String email) {
		em = JpaConfig.em();
		try {
			List<User> users = em.createQuery("SELECT u FROM User u WHERE u.email = :email", User.class)
					.setParameter("email", email)
					.getResultList();
			return users.isEmpty() ? null : users.get(0);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			em.close();
		}
		return null;
	}
	
	@Override
	public User findByEmail(String email) {
		em = JpaConfig.em();
		try {
			List<User> users = em.createQuery("SELECT u FROM User u WHERE u.email = :email", User.class)
					.setParameter("email", email)
					.getResultList();
			return users.isEmpty() ? null : users.get(0);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			em.close();
		}
		return null;
	}
	

}
