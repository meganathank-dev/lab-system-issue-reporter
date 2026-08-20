package com.labcare.service;
import com.labcare.dto.RegisterForm; import com.labcare.model.*; import com.labcare.repository.UserRepository; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
@Service public class UserService { private final UserRepository users; private final PasswordEncoder encoder; public UserService(UserRepository u,PasswordEncoder e){users=u;encoder=e;}
 @Transactional public User registerStudent(RegisterForm f){if(users.existsByEmailIgnoreCase(f.getEmail())) throw new IllegalArgumentException("Email is already registered"); if(!f.getPassword().equals(f.getConfirmPassword())) throw new IllegalArgumentException("Passwords do not match");
  User u=new User();u.setFullName(f.getFullName().trim());u.setEmail(f.getEmail());u.setPassword(encoder.encode(f.getPassword()));u.setRole(Role.STUDENT);return users.save(u);}
}
