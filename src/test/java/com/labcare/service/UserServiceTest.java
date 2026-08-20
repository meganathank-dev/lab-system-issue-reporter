package com.labcare.service;
import com.labcare.dto.RegisterForm; import com.labcare.model.Role; import com.labcare.repository.UserRepository; import org.junit.jupiter.api.Test; import org.springframework.beans.factory.annotation.Autowired; import org.springframework.boot.test.context.SpringBootTest; import static org.assertj.core.api.Assertions.*;
@SpringBootTest class UserServiceTest { @Autowired UserService service; @Autowired UserRepository users;
 @Test void registersStudentWithBcryptPassword(){RegisterForm f=new RegisterForm();f.setFullName("Test Student");f.setEmail("new.student@labcare.edu");f.setPassword("StrongPass123");f.setConfirmPassword("StrongPass123");var saved=service.registerStudent(f);assertThat(saved.getRole()).isEqualTo(Role.STUDENT);assertThat(saved.getPassword()).startsWith("$2");assertThat(saved.getPassword()).doesNotContain("StrongPass123");}
}
