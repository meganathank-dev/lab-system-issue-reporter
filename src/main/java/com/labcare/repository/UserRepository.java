package com.labcare.repository;
import com.labcare.model.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface UserRepository extends JpaRepository<User,Long>{ Optional<User> findByEmailIgnoreCase(String email); boolean existsByEmailIgnoreCase(String email); List<User> findByRoleOrderByFullName(Role role); long countByRole(Role role); }
