package com.pro.service;

import com.pro.model.User;

public interface UserService {
	void registerUser(User user);
	User login(String username, String password);
}
