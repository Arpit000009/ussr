package com.pro.dao;

import com.pro.model.User;

public interface UserDAO {
	void registerUser(User user);
	public User login(String username, String password);
}
