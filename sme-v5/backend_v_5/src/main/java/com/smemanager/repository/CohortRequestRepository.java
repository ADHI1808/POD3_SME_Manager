package com.smemanager.repository;

import com.smemanager.entity.CohortRequest;
import com.smemanager.entity.User;
import com.smemanager.enums.RequestStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CohortRequestRepository extends JpaRepository<CohortRequest, Long> {

    Optional<CohortRequest> findByCohortId(String cohortId);

    boolean existsByCohortId(String cohortId);

    @Query("SELECT c FROM CohortRequest c WHERE c.poc = :poc")
    List<CohortRequest> findByPoc(@Param("poc") User poc);

    @Query("SELECT c FROM CohortRequest c WHERE c.status = :status")
    List<CohortRequest> findByStatus(@Param("status") RequestStatus status);

    @Query("SELECT COUNT(c) FROM CohortRequest c WHERE c.status = :status")
    long countByStatus(@Param("status") RequestStatus status);

    @Query("SELECT c FROM CohortRequest c WHERE c.poc = :poc ORDER BY c.createdAt DESC")
    List<CohortRequest> findByPocOrderByCreatedAtDesc(@Param("poc") User poc);
}
