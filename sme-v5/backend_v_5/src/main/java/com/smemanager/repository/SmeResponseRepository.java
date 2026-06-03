package com.smemanager.repository;

import com.smemanager.entity.SmeResponse;
import com.smemanager.enums.SmeResponseStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface SmeResponseRepository extends JpaRepository<SmeResponse, Long> {

    @Query("SELECT r FROM SmeResponse r WHERE r.cohortRequest.id = :cohortRequestId")
    List<SmeResponse> findByCohortRequestId(@Param("cohortRequestId") Long cohortRequestId);

    Optional<SmeResponse> findByResponseToken(String token);

    @Query("SELECT r FROM SmeResponse r WHERE r.sme.id = :smeId")
    List<SmeResponse> findBySmeId(@Param("smeId") Long smeId);

    @Query("SELECT r FROM SmeResponse r WHERE r.cohortRequest.id = :cohortRequestId AND r.responseStatus = :status")
    List<SmeResponse> findByCohortRequestIdAndResponseStatus(
            @Param("cohortRequestId") Long cohortRequestId,
            @Param("status") SmeResponseStatus status);
}
