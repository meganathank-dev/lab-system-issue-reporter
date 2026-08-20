package com.labcare.controller;

import com.labcare.dto.IssueForm; import com.labcare.model.*; import com.labcare.repository.*; import com.labcare.service.IssueService; import jakarta.validation.Valid; import java.security.Principal; import org.springframework.stereotype.Controller; import org.springframework.ui.Model; import org.springframework.validation.BindingResult; import org.springframework.web.bind.annotation.*; import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller @RequestMapping("/student") public class StudentController {
 private final IssueRepository issues;private final LabRepository labs;private final SystemAssetRepository systems;private final CategoryRepository categories;private final UserRepository users;private final IssueService issueService;
 public StudentController(IssueRepository i,LabRepository l,SystemAssetRepository s,CategoryRepository c,UserRepository u,IssueService is){issues=i;labs=l;systems=s;categories=c;users=u;issueService=is;}
 @GetMapping("/dashboard") String dashboard(Principal p,Model m){m.addAttribute("total",issues.countByStudentEmail(p.getName()));m.addAttribute("open",issues.countByStudentEmailAndStatus(p.getName(),IssueStatus.OPEN));m.addAttribute("resolved",issues.countByStudentEmailAndStatus(p.getName(),IssueStatus.RESOLVED));m.addAttribute("issues",issues.findByStudentEmailOrderByCreatedAtDesc(p.getName()).stream().limit(5).toList());return "student/dashboard";}
 @GetMapping("/issues") String issues(Principal p,Model m){m.addAttribute("issues",issues.findByStudentEmailOrderByCreatedAtDesc(p.getName()));return "student/issues";}
 @GetMapping("/issues/new") String newIssue(Model m){if(!m.containsAttribute("issueForm"))m.addAttribute("issueForm",new IssueForm());formData(m);return "student/issue-form";}
 @PostMapping("/issues") String create(@Valid @ModelAttribute IssueForm f,BindingResult result,Principal p,Model m,RedirectAttributes ra){if(result.hasErrors()){formData(m);return "student/issue-form";}try{issueService.create(f,p.getName());}catch(IllegalArgumentException e){result.reject("issue",e.getMessage());formData(m);return "student/issue-form";}ra.addFlashAttribute("success","Issue reported successfully.");return "redirect:/student/issues";}
 @GetMapping("/profile") String profile(Principal p,Model m){m.addAttribute("user",users.findByEmailIgnoreCase(p.getName()).orElseThrow());return "student/profile";}
 private void formData(Model m){m.addAttribute("labs",labs.findByActiveTrueOrderByName());m.addAttribute("systems",systems.findAllByOrderByLabNameAscNumberAsc());m.addAttribute("categories",categories.findByActiveTrueOrderByName());m.addAttribute("priorities",Priority.values());}
}
