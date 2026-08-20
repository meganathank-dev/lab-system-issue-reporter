package com.labcare.config;

import com.labcare.service.CustomUserDetailsService;
import org.springframework.context.annotation.*;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration @EnableMethodSecurity
public class SecurityConfig {
 @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder(12);}
 @Bean DaoAuthenticationProvider authenticationProvider(CustomUserDetailsService service,PasswordEncoder encoder){DaoAuthenticationProvider p=new DaoAuthenticationProvider(service);p.setPasswordEncoder(encoder);return p;}
 @Bean SecurityFilterChain security(HttpSecurity http,DaoAuthenticationProvider provider)throws Exception{
  http.authenticationProvider(provider).authorizeHttpRequests(a->a
   .requestMatchers("/","/login","/register","/contact","/error","/css/**","/js/**","/images/**").permitAll()
   .requestMatchers("/admin/**").hasRole("ADMIN").requestMatchers("/assistant/**").hasRole("LAB_ASSISTANT").requestMatchers("/student/**").hasRole("STUDENT").anyRequest().authenticated())
   .formLogin(f->f.loginPage("/login").successHandler((req,res,auth)->{String role=auth.getAuthorities().iterator().next().getAuthority();res.sendRedirect(role.equals("ROLE_ADMIN")?"/admin/dashboard":role.equals("ROLE_LAB_ASSISTANT")?"/assistant/dashboard":"/student/dashboard");}).permitAll())
   .logout(l->l.logoutSuccessUrl("/login?logout").permitAll()); return http.build();
 }
}
