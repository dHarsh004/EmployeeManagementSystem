package com.MainApp.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MainApp.Entity.User;
import com.MainApp.Repository.UserRepository;

@Service
public class UserService {
	@Autowired
	UserRepository uRepo;
	
	public String addUser(User u) {
		Optional<User> op = uRepo.findById(u.getUsername());
		if(op.isPresent()) {
			return "Account creation failed.";
		} else {
			uRepo.save(u);
			return "Account creation successful.";
		}
	}
	
	public String checkUser(String name, String pass) {
		User u = uRepo.findByUsernameAndPassword(name, pass);
		if(u == null) {
			return "Invalid credentials.";
		} else {
			return "User exists";
		}
	}
	
	public User getUser(String name) {
		return uRepo.findById(name).get();
	}
	
}
