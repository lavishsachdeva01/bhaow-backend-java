package com.dog.bhaow.service;

import java.util.Map;

import com.dog.bhaow.dto.UserDto;

public interface UserService {

	Map<String, Object> register(UserDto userDto);

	Map<String, Object> login(UserDto loginDto);

}
