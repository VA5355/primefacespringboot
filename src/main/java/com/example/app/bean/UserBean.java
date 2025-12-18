package com.example.app.bean;

import java.io.Serializable;
import java.util.List;

import javax.faces.view.ViewScoped;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.app.model.User;
import com.example.app.service.UserService;

@Component
@ViewScoped
public class UserBean implements Serializable {

    @Autowired
    private UserService userService;

    private User user = new User();

    public List<User> getUsers() {
        return userService.findAll();
    }

    public User getUser() {
        return user;
    }

    public void save() {
        userService.save(user);
        user = new User();
    }

    public void delete(User u) {
        userService.delete(u);
    }
}
