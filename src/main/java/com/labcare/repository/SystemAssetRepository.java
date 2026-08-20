package com.labcare.repository;
import com.labcare.model.SystemAsset; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface SystemAssetRepository extends JpaRepository<SystemAsset,Long>{ List<SystemAsset> findAllByOrderByLabNameAscNumberAsc(); List<SystemAsset> findByLabIdOrderByNumber(Long labId); }
