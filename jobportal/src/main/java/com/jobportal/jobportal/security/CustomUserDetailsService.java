package com.jobportal.jobportal.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.jobportal.jobportal.entity.User;
import com.jobportal.jobportal.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService{

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username)throws UsernameNotFoundException{

        User user = userRepository.findByEmail(username)
             .orElseThrow(() -> new UsernameNotFoundException("user not found"));

             return new CustomUserDetails(user);
    }
    
}
