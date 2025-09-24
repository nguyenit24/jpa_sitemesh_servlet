package service;

import enitty.User;

public interface IUserService{

	void register(User user);

	User Login(String email, String password);
	
	User findByEmail(String email);
	
}
