package com.labcare.controller;

import com.labcare.model.*; import com.labcare.repository.*; import java.security.Principal; import org.springframework.stereotype.Controller; import org.springframework.ui.Model; import org.springframework.web.bind.annotation.*; import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller @RequestMapping("/assistant") public class AssistantController {
 private final IssueRepository issues;public AssistantController(IssueRepository i){issues=i;}
 @GetMapping("/dashboard") String dashboard(Principal p,Model m){m.addAttribute("open",issues.countByAssistantEmailAndStatus(p.getName(),IssueStatus.OPEN));m.addAttribute("progress",issues.countByAssistantEmailAndStatus(p.getName(),IssueStatus.IN_PROGRESS));m.addAttribute("resolved",issues.countByAssistantEmailAndStatus(p.getName(),IssueStatus.RESOLVED));m.addAttribute("issues",issues.findByAssistantEmailOrderByCreatedAtDesc(p.getName()).stream().limit(6).toList());return "assistant/dashboard";}
 @GetMapping("/issues") String list(Principal p,Model m){m.addAttribute("issues",issues.findByAssistantEmailOrderByCreatedAtDesc(p.getName()));return "assistant/issues";}
 @GetMapping("/issues/{id}") String view(@PathVariable Long id,Principal p,Model m){Issue i=issues.findById(id).orElseThrow();if(i.getAssistant()==null||!i.getAssistant().getEmail().equalsIgnoreCase(p.getName()))throw new IllegalArgumentException("Not assigned to you");m.addAttribute("issue",i);m.addAttribute("statuses",IssueStatus.values());return "assistant/issue-detail";}
 @PostMapping("/issues/{id}") String update(@PathVariable Long id,@RequestParam IssueStatus status,@RequestParam(required=false) String resolutionNote,Principal p,RedirectAttributes ra){Issue i=issues.findById(id).orElseThrow();if(i.getAssistant()==null||!i.getAssistant().getEmail().equalsIgnoreCase(p.getName()))throw new IllegalArgumentException("Not assigned to you");i.setStatus(status);i.setResolutionNote(resolutionNote);issues.save(i);ra.addFlashAttribute("success","Issue updated.");return "redirect:/assistant/issues/"+id;}
}
