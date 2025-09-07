package com.dog.bhaow.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dog.bhaow.dto.UserDto;
import com.dog.bhaow.entity.User;
import com.dog.bhaow.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService{

	@Autowired
    private UserRepository userRepository;

	@Override
	public Map<String, Object> register(UserDto userDto) {
		Map<String, Object> response = new HashMap<>();

        if (userRepository.findByEmail(userDto.getEmail()).isPresent()) {
            response.put("status", "error");
            response.put("message", "Email already exists");
            return response;
        }

        User user = new User();
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword()); 
        userRepository.save(user);

        response.put("status", "success");
        response.put("message", "User registered successfully");
        return response;
	}

	@Override
	public Map<String, Object> login(UserDto loginDto) {
		Map<String, Object> response = new HashMap<>();

        return userRepository.findByEmail(loginDto.getEmail())
                .filter(u -> u.getPassword().equals(loginDto.getPassword()))
                .map(u -> {
                    response.put("status", "success");
                    response.put("message", "Login successful");
                    return response;
                })
                .orElseGet(() -> {
                    response.put("status", "error");
                    response.put("message", "Invalid email or password");
                    return response;
                });
	}

}
