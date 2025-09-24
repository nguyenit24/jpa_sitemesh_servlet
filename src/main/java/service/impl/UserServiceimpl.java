package service.impl;

import dao.IUserDao;
import dao.impl.UserDao;
import enitty.User;
import service.IUserService;

@SuppressWarnings("unused")
public class UserServiceimpl implements IUserService{
	private IUserDao userDao = new UserDao();
	
	@Override
	public User Login(String email, String password) {
		User user = userDao.checkExistEmail(email);
		if(user != null && user.getPasswd().equals(password)) {
			return user;
		}
		return null;
	}
	
	@Override
	public void register(User user) {
		userDao.insert(user);
	}

	@Override
	public User findByEmail(String email) {
		return userDao.findByEmail(email);
	}
}
