package com.traffsys.serviceImpl;
import org.jspecify.annotations.NonNull;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import com.traffsys.entity.AuditLog;
import com.traffsys.repository.AuditLogRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuditService {

	private final AuditLogRepo auditRepo;
	
	@Async
	public void save(@NonNull final AuditLog log) {
	    auditRepo.save(log);
	}
	
	public boolean existLog(@NonNull final AuditLog log) {
		return auditRepo.existsByActionAndActionByUserAndCreatedAt(log.getAction(),log.getActionByUser(),log.getCreatedAt());
	}

}
