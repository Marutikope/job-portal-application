package com.jobportal.jobportal.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.jobportal.jobportal.entity.User;
import com.jobportal.jobportal.repository.UserRepository;

@Service
public class UserService {
   
   /* @Autowired
   private UserRepository userRepository;

   public User saveUser(User user){
    return userRepository.save(user);


   }*/

   @Autowired
   private UserRepository userRepository;

   @Autowired
   private PasswordEncoder passwordEncoder;

   public User saveUser(User user){

    user.setPassword(passwordEncoder.encode(user.getPassword()));

    return userRepository.save(user);
   }
    
}
