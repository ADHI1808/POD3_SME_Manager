package com.smemanager.repository;

import com.smemanager.entity.Sme;
import com.smemanager.enums.AvailabilityStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SmeRepository extends JpaRepository<Sme, Long> {

    @Query("SELECT CASE WHEN COUNT(s) > 0 THEN true ELSE false END FROM Sme s WHERE s.email = :email")
    boolean existsByEmail(@Param("email") String email);

    @Query("SELECT s FROM Sme s WHERE s.availabilityStatus = :status")
    List<Sme> findByAvailabilityStatus(@Param("status") AvailabilityStatus status);

    @Query("SELECT DISTINCT s FROM Sme s LEFT JOIN s.specialties sp WHERE " +
           "(:name IS NULL OR LOWER(s.fullName) LIKE LOWER(CONCAT('%',:name,'%')) " +
           "   OR LOWER(s.email) LIKE LOWER(CONCAT('%',:name,'%'))) AND " +
           "(:dept IS NULL OR LOWER(s.department) LIKE LOWER(CONCAT('%',:dept,'%'))) AND " +
           "(:status IS NULL OR s.availabilityStatus = :status) AND " +
           "(:specialty IS NULL OR LOWER(sp) LIKE LOWER(CONCAT('%',:specialty,'%')))")
    List<Sme> searchSmes(@Param("name") String name,
                         @Param("dept") String dept,
                         @Param("status") AvailabilityStatus status,
                         @Param("specialty") String specialty);

    @Query("SELECT DISTINCT s FROM Sme s JOIN s.specialties sp " +
           "WHERE s.availabilityStatus = 'AVAILABLE' " +
           "AND LOWER(sp) IN :specialties")
    List<Sme> findAvailableBySpecialties(@Param("specialties") List<String> specialties);

    @Query("SELECT COUNT(s) FROM Sme s WHERE s.availabilityStatus = :status")
    long countByAvailabilityStatus(@Param("status") AvailabilityStatus status);

    @Query("SELECT DISTINCT sp FROM Sme s JOIN s.specialties sp ORDER BY sp")
    List<String> findAllDistinctSpecialties();
}
