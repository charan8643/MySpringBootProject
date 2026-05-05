package com.project.mini2.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.project.mini2.Entity.User;
import com.project.mini2.Repository.UserRepository;

@Service
public class UserService {
	
	private final UserRepository userRepository;
	
		public UserService (UserRepository userRepository) {
			this.userRepository =userRepository;
		}
		
		public User saveUser(User user) {
			return userRepository.save(user);
		}
		
		public List<User> getAllUsers(){
			return userRepository.findAll();
		}
		
		public User getUserById(int id) {
			return userRepository.getById(id);
		}

		public Optional<User> findById(int id) {
			
			return userRepository.findById(id);
		}

}
