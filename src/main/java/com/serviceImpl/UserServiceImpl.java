package com.serviceImpl;

import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.dto.LoginDTO;
import com.dto.UserDTO;
import com.entity.Role;
import com.entity.User;
import com.repository.RoleRepository;
import com.repository.UserRepository;

import com.service.UserService;

@Service
public class UserServiceImpl implements UserService{
	
    @Autowired private UserRepository userRepo;
    @Autowired private RoleRepository roleRepo;

	@Override
	public void register(UserDTO dto) {
		Role role = roleRepo.findByName("USER")
                .orElseThrow(() -> new RuntimeException("Role not found"));

        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setRoles(Set.of(role));

        userRepo.save(user);
	}

	@Override
	public String login(LoginDTO dto) {

	    User user = userRepo.findByEmail(dto.getEmail())
	    		.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
//
//	    if (!user.getPassword().equals(dto.getPassword())) {
//	        throw new RuntimeException("Invalid credentials");
//	    }

		
		if (!user.getPassword().equals(dto.getPassword())) {
		    throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials");
		}
		
	    return "Login successful";
	}
	@Override
	public List<User> getAllUsers() {
		return userRepo.findAll();
	}

	@Override
	public void updateUserRole(Long userId, String roleName) {
		 User user = userRepo.findById(userId)
	                .orElseThrow(() -> new RuntimeException("User not found"));

	        Role role = roleRepo.findByName(roleName)
	                .orElseThrow(() -> new RuntimeException("Role not found"));

	        user.setRoles(Set.of(role));
	        userRepo.save(user);
	    }
		
	}


