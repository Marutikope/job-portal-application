package com.jobportal.jobportal.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.jobportal.jobportal.security.CustomUserDetailsService;
import com.jobportal.jobportal.security.LoginSuccessHandler;



@Configuration
public class SecurityConfig {

    /*@Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)throws Exception{

        http
        .csrf(csrf -> csrf.disable())

        .authorizeHttpRequests(auth -> auth
         .requestMatchers("/users/save").permitAll()
         .anyRequest().permitAll()
        )

        .httpBasic(Customizer.withDefaults());

        return http.build();

    }*/

   /* private final CustomUserDetailsService userDetailsService;

    public SecurityConfig(CustomUserDetailsService userDetailsService){
        this.userDetailsService = userDetailsService;
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }*/

    /*@Bean
    public AuthenticationProvider authenticationProvider(){

       // DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
          DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());

        return provider;
    }*/
    /*@Bean
    public AuthenticationProvider authenticationProvider() {

    DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);

    provider.setPasswordEncoder(passwordEncoder());

    return provider;
}*/

   /*  @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{

        http
         .csrf(csrf -> csrf.disable())

         .authorizeHttpRequests(auth -> auth
         .requestMatchers(
            "/register",
            "/users/save",
            "/login",
            "/css/**",
            "/js/**")
         .permitAll()
         .anyRequest()
         .authenticated()

         )
         
         .formLogin(form -> form
          .loginPage("/login")
          .usernameParameter("email")
          .passwordParameter("password")
          .defaultSuccessUrl("/",true)
          .permitAll()
         )

         .logout(logout -> logout

         .logoutSuccessUrl("/login?logout")
         .permitAll()
         
         )

         .httpBasic(Customizer.withDefaults());

         return http.build();
    }*/

  /*  private final CustomUserDetailsService userDetailsService;
   private final LoginSuccessHandler loginSuccessHandler;

   public SecurityConfig(CustomUserDetailsService userDetailsService2,LoginSuccessHandler loginSuccessHandler){

    this.userDetailsService = userDetailsService;
    this.loginSuccessHandler = loginSuccessHandler;

   }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)throws Exception{

        http
          .csrf(csrf -> csrf.disable())

          .authorizeHttpRequests(auth -> auth
           
          .requestMatchers(

             "/registers",
             "/users/save",
             "/login"
          ).permitAll()

          .requestMatchers("/admin/**").hasRole("ADMIN")
          .requestMatchers("/recruiter/**").hasRole("RECRUITER")
          .requestMatchers("/jobseeker/**").hasRole("JOB_SEEKER")
           .anyRequest().authenticated()
          )
          .formLogin(form -> form
          .loginPage("/login")
          .usernameParameter("email")
          .passwordParameter("password")
          .defaultSuccessUrl("loginSuccessHandler",true)
          .permitAll()
          )

          .logout(logout -> logout
          .logoutSuccessUrl("/login?logout")
          .permitAll()

          );

          return http.build();

    }*/
        private final CustomUserDetailsService userDetailsService;
    private final LoginSuccessHandler loginSuccessHandler;

    public SecurityConfig(CustomUserDetailsService userDetailsService,
                          LoginSuccessHandler loginSuccessHandler) {

        this.userDetailsService = userDetailsService;
        this.loginSuccessHandler = loginSuccessHandler;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(userDetailsService);

        provider.setPasswordEncoder(passwordEncoder());

        return provider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .authorizeHttpRequests(auth -> auth

                .requestMatchers(
                        "/register",
                        "/users/save",
                        "/login",
                        "/css/**",
                        "/js/**"
                ).permitAll()

                .requestMatchers("/admin/**").hasRole("ADMIN")

                .requestMatchers("/recruiter/**").hasRole("RECRUITER")

                .requestMatchers("/jobseeker/**").hasRole("JOB_SEEKER")

                .anyRequest().authenticated()
            )

            .formLogin(form -> form

                .loginPage("/login")
                .usernameParameter("email")
                .passwordParameter("password")
                .successHandler(loginSuccessHandler)
                .permitAll()

            )

            .logout(logout -> logout

                .logoutSuccessUrl("/login?logout")
                .permitAll()

            );

        return http.build();
    }

    
}
