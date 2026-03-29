package com.rohit.main.services;

import com.rohit.main.entities.User;

public interface UserService {
	public boolean registerUser(User user);

	public User loginUser(String email, String password);
}
