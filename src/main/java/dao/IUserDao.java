package dao;

import enitty.User;

public interface IUserDao {
	void insert(User user);
	User checkExistEmail(String email);
	User findByEmail(String email);
}
