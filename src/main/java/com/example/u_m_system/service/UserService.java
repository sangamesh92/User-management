package com.example.u_m_system.service;

import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.u_m_system.entity.User;
import com.example.u_m_system.exception.UserNotFoundByIdException;
import com.example.u_m_system.repository.UserRepository;

@Service
public class UserService {
	
	private final UserRepository userRepository;

	
	public UserService(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
	}


	public User saveUser(User user) {
		return userRepository.save(user);
	}


	public User findUserById(int userId) {
		return userRepository.findById(userId).orElseThrow(() -> new UserNotFoundByIdException("User not found"));
	}

	public User deleteUser(int userId) {
		return userRepository.findById(userId).map(user ->{
			userRepository.delete(user);
			return user;
		}).orElseThrow(() -> new UserNotFoundByIdException("User not found"));
	}


	public User updateUser(User user) {
		Optional <User> optional = userRepository.findById(user.getUserId());
		
		if(optional.isPresent()) {
			return userRepository.save(user);
		}else {
			throw new UserNotFoundByIdException("User not found");
		}
	}

}
