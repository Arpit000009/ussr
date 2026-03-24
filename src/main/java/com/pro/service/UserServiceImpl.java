package com.pro.service;

import com.pro.dao.UserDAO;
import com.pro.dao.UserDAOImpl;
import com.pro.model.User;

public class UserServiceImpl implements UserService{
	
	private UserDAO userDAO = new UserDAOImpl();
	
	@Override
	public void registerUser(User user) {
		// TODO Auto-generated method stub
		userDAO.registerUser(user);
		
	}


    @Override
    public User login(String username, String password) {

        return userDAO.login(username, password);
    }

}
