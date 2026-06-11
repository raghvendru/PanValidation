package com.nesl.repository;

import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nesl.entity.PanApiDetails;

public interface PanApiAuditRepository
extends JpaRepository<PanApiDetails, Long> {

    @Query(
      value =
      "SELECT name,value " +
      "FROM nesl_properties.pan_api_config_dtls " +
      "WHERE is_active=:active",
      nativeQuery = true
    )
    List<Object[]> getAllConfingPropts(
            @Param("active") String active);

    @Query(
      value =
      "SELECT name,value " +
      "FROM nesl_properties.pan_api_error_code_dtls " +
      "WHERE is_active=:active",
      nativeQuery = true
    )
    List<Object[]> getErrorCodeDesc(
            @Param("active") String active);
}