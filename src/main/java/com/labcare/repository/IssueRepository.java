package com.labcare.repository;
import com.labcare.model.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface IssueRepository extends JpaRepository<Issue,Long>{
 List<Issue> findByStudentEmailOrderByCreatedAtDesc(String email); List<Issue> findByAssistantEmailOrderByCreatedAtDesc(String email); List<Issue> findAllByOrderByCreatedAtDesc();
 Optional<Issue> findTopByOrderByCreatedAtDesc();
 long countByStatus(IssueStatus status); long countByStudentEmail(String email); long countByStudentEmailAndStatus(String email, IssueStatus status); long countByAssistantEmailAndStatus(String email, IssueStatus status);
}
