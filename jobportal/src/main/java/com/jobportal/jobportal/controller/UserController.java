package com.jobportal.jobportal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.jobportal.jobportal.entity.User;
import com.jobportal.jobportal.service.UserService;

/*@Controller
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/save")
    public User saveUser(@RequestBody User user){
        return userService.saveUser(user);
    }
 
    /*@Controller
public class UserController{


    @Autowired
    private UserService userService;
    public String saveUser(@ModelAttribute User user){

        userService.saveUser(user);

        return "redirect:/register";
    }*/

@Controller
@RequestMapping("/users")
public class UserController{

    @Autowired
    private UserService userService;

    @PostMapping("/save")
    public String saveUser(@ModelAttribute User user){

        userService.saveUser(user);

        return "redirect:/register";
    }
}

