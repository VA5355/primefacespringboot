 package com.example.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@SuppressWarnings("deprecation")
@EnableWebSecurity
public class SecurityConfig /*extends WebSecurityConfigurerAdapter*/ {

   /* protected void configure(HttpSecurity http) throws Exception {

        http
          .authorizeHttpRequests()
            .antMatchers("/login.xhtml", "/javax.faces.resource/**").permitAll()
            .antMatchers("/admin/**").hasRole("Administrator")
            .anyRequest().authenticated()
          .and()
            .formLogin()
              .loginPage("/login.xhtml")
              .loginProcessingUrl("/j_security_check")
              .defaultSuccessUrl("/users.xhtml", true)
              .failureUrl("/login.xhtml?error=true")
          .and()
            .logout()
              .logoutUrl("/logout")
              .logoutSuccessUrl("/login.xhtml")
          .and()
            .csrf().disable();
    }*/
	// Configure security filter chain
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http 
           .csrf(csrf -> csrf.disable()) 

            .authorizeHttpRequests(authorize -> authorize  
             .antMatchers("/api/users/authenticate"
             		, "/javax.faces.resource/**").permitAll()
                .antMatchers("/login.xhtml","/products.xhtml","/users.xhtml", "/css/**").permitAll() // Allow access to login page and static resources
                .anyRequest().authenticated() // Secure all other requests
            )
            .formLogin(form -> form
                .loginPage("/login.xhtml") // Specify your custom login page URL
                .defaultSuccessUrl("/") // Redirect to home page on successful login
                .failureUrl("/loginError.xhtml?error=true") // Redirect to login page with error on failure
                .permitAll()
            )
            .logout(logout -> logout
                .permitAll());
        return http.build();
    }
    
    // Define an in-memory user for demonstration (replace with a custom UserDetailsService for production)
    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails user = User.builder()
            .username("user")
            .password(passwordEncoder().encode("password"))
            .roles("USER")
            .build();
        return new InMemoryUserDetailsManager(user);
    }

    // Define a password encoder
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
} 