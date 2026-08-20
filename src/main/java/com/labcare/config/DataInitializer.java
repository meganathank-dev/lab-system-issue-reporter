package com.labcare.config;

import com.labcare.model.*; import com.labcare.repository.*; import org.springframework.boot.CommandLineRunner; import org.springframework.context.annotation.Bean; import org.springframework.context.annotation.Configuration; import org.springframework.security.crypto.password.PasswordEncoder; import java.util.*;

@Configuration public class DataInitializer {
 @Bean CommandLineRunner seed(UserRepository users,LabRepository labs,SystemAssetRepository systems,CategoryRepository categories,IssueRepository issues,PasswordEncoder encoder){return args->{
  if(users.count()>0)return;
  User admin=user("Admin User","admin@labcare.edu","Admin@123",Role.ADMIN,encoder); User assistant=user("Arun Lab Assistant","assistant@labcare.edu","Assistant@123",Role.LAB_ASSISTANT,encoder); User student=user("Demo Student","student@labcare.edu","Student@123",Role.STUDENT,encoder); users.saveAll(List.of(admin,assistant,student));
  Lab lab=new Lab();lab.setName("Programming Lab 1");lab.setLocation("Block A · First Floor");lab.setAssistant(assistant);labs.save(lab);
  SystemAsset pc1=asset("SYS-01","Dell OptiPlex 7010",lab); SystemAsset pc2=asset("SYS-02","Dell OptiPlex 7010",lab);systems.saveAll(List.of(pc1,pc2));
  Category hardware=category("Hardware","Physical computer and peripheral faults");Category network=category("Network","Internet and connectivity problems");Category software=category("Software","Application and operating system problems");categories.saveAll(List.of(hardware,network,software));
  Issue issue=new Issue();issue.setTitle("Keyboard keys are not responding");issue.setDescription("Several keys in the second row do not respond during typing.");issue.setPriority(Priority.MEDIUM);issue.setStudent(student);issue.setAssistant(assistant);issue.setLab(lab);issue.setSystem(pc1);issue.setCategory(hardware);issues.save(issue);
 };}
 private User user(String n,String e,String p,Role r,PasswordEncoder pe){User u=new User();u.setFullName(n);u.setEmail(e);u.setPassword(pe.encode(p));u.setRole(r);return u;}
 private SystemAsset asset(String number,String name,Lab lab){SystemAsset s=new SystemAsset();s.setNumber(number);s.setName(name);s.setLab(lab);return s;}
 private Category category(String n,String d){Category c=new Category();c.setName(n);c.setDescription(d);return c;}
}
