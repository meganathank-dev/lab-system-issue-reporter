package com.labcare.controller;

import com.labcare.dto.RegisterForm; import com.labcare.repository.IssueRepository; import com.labcare.service.UserService; import jakarta.validation.Valid; import org.springframework.beans.factory.annotation.Value; import org.springframework.stereotype.Controller; import org.springframework.ui.Model; import org.springframework.validation.BindingResult; import org.springframework.web.bind.annotation.*; import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller public class HomeController {
 private final UserService userService; private final IssueRepository issues; @Value("${web3forms.access-key:}") private String web3formsKey; public HomeController(UserService u,IssueRepository i){userService=u;issues=i;}
 @GetMapping("/") String home(Model m){m.addAttribute("latestIssue",issues.findTopByOrderByCreatedAtDesc().orElse(null));return "index";} @GetMapping("/login") String login(){return "auth/login";}
 @GetMapping("/register") String register(Model m){if(!m.containsAttribute("registerForm"))m.addAttribute("registerForm",new RegisterForm());return "auth/register";}
 @PostMapping("/register") String register(@Valid @ModelAttribute RegisterForm f,BindingResult result,RedirectAttributes ra){if(result.hasErrors())return "auth/register";try{userService.registerStudent(f);}catch(IllegalArgumentException e){result.reject("register",e.getMessage());return "auth/register";}ra.addFlashAttribute("success","Account created. You can now sign in.");return "redirect:/login";}
 @GetMapping("/contact") String contact(Model m){m.addAttribute("web3formsKey",web3formsKey);return "contact";}
}
