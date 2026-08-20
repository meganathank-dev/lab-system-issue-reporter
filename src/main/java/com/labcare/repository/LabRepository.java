package com.labcare.repository;
import com.labcare.model.Lab; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface LabRepository extends JpaRepository<Lab,Long>{ List<Lab> findAllByOrderByName(); List<Lab> findByActiveTrueOrderByName(); }
