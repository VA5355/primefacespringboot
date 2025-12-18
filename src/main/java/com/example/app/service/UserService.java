package com.example.app.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.example.app.model.User;

@Service
public class UserService {

    private final List<User> users = new ArrayList<>();

    public List<User> findAll() {
        return users;
    }

    public void save(User user) {
        users.add(user);
    }

    public void delete(User user) {
        users.remove(user);
    }
    public User authenticate( String id ,String name ) {
    	User r  =  new User();
    	 r.setEmail("guest@prime.com");
    	 r.setId((long )new Random().nextInt()*4);
    	 r.setName(name);
    	return r; 
    }
}
