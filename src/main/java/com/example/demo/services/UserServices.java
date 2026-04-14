package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepo;

@Service
public class UserServices {

    @Autowired
    private UserRepo repo;

    public User register(User user) {
        return repo.save(user);
    }

    public List<User> getAllUsers() {
        return repo.findAll();
    }

    public User login(String email, String password) {
        return repo.findByEmailAndPassword(email, password);
    }

	public User saveUser(User user) {
		// TODO Auto-generated method stub
		return repo.save(user);
	}
}
