package com.labcare.repository;
import com.labcare.model.Category; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface CategoryRepository extends JpaRepository<Category,Long>{ List<Category> findAllByOrderByName(); List<Category> findByActiveTrueOrderByName(); }
