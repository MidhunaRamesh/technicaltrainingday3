package com.example.studentcrud.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
public class SecurityConfig {
 @Bean
 public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
  http.csrf(csrf->csrf.disable())
   .authorizeHttpRequests(auth->auth.requestMatchers("/h2-console/**").permitAll().anyRequest().authenticated())
   .httpBasic(Customizer.withDefaults());
  http.headers(headers->headers.frameOptions(frame->frame.sameOrigin()));
  return http.build();
 }
 @Bean
 public UserDetailsService userDetailsService(PasswordEncoder encoder){
  UserDetails user=User.builder().username("admin").password(encoder.encode("admin123")).roles("USER").build();
  return new InMemoryUserDetailsManager(user);
 }
 @Bean public PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
}