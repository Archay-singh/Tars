package com.traffsys.repository;

import java.time.LocalDateTime;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.traffsys.entity.AuditLog;

@Repository
public interface AuditLogRepo extends JpaRepository<AuditLog, Long> {

	Page<AuditLog> findAll(Specification<AuditLog> byFilter, Pageable pageable);

	boolean existsByActionAndActionByUserAndCreatedAt(String action, String actionByUser, LocalDateTime createdAt);

}
