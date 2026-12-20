package com.jobportal.jobportal.security;

import java.io.IOException;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@Component
public class LoginSuccessHandler implements AuthenticationSuccessHandler{


     @Override
      public void onAuthenticationSuccess(
         HttpServletRequest request,
         HttpServletResponse response,
         Authentication authentication)
        throws IOException ,ServletException{

             for(GrantedAuthority authority : authentication.getAuthorities()){

                 String role = authority.getAuthority();

                 if(role.equals("ROLE_ADMIN")){
                     response.sendRedirect("/admin");
                     return;
                 }

                 if(role.equals("ROLE_RECRUITER")){
                     response.sendRedirect("/recruiter");
                     return;
                }

                 if(role.equals("ROLE_JOB_SEEKER")){
                     response.sendRedirect("/jobseeker");
                     return;
                }
            }

            response.sendRedirect("/");


         }
           
}
