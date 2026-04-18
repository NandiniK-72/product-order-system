package com.service;

import java.util.List;

import com.dto.LoginDTO;
import com.dto.UserDTO;
import com.entity.User;

public interface UserService {

	 void register(UserDTO dto);

	    String login(LoginDTO dto);

	    List<User> getAllUsers();

	    void updateUserRole(Long userId, String roleName);
}
