package com.traffsys.specification;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.traffsys.dto.AuditLogFilterDto;
import com.traffsys.entity.AuditLog;

import jakarta.persistence.criteria.Predicate;

public class AuditLogSpecification {

	private AuditLogSpecification() {
		super();
	}

	public static Specification<AuditLog> byFilter(AuditLogFilterDto auditLogFilterDto) {
		return (root, query, cb) -> {
			List<Predicate> preds = new ArrayList<>();
			
			if(auditLogFilterDto.getFrom() == null)
				auditLogFilterDto.setFrom(LocalDate.now().atStartOfDay()).setTo(LocalDate.now().atTime(LocalTime.of(23, 59, 59)));
			if(auditLogFilterDto.getFrom() != null && auditLogFilterDto.getTo() == null)
				auditLogFilterDto.setTo(auditLogFilterDto.getFrom().toLocalDate().atTime(LocalTime.of(23, 59, 59)));

			if (auditLogFilterDto.getTo() != null) {
				preds.add(cb.between(root.get("createdAt"), auditLogFilterDto.getFrom(), auditLogFilterDto.getTo()));
			}

			if (auditLogFilterDto.getAction() != null) {
				preds.add(cb.equal(root.get("action"), auditLogFilterDto.getAction().name()));
			}
			if (auditLogFilterDto.getActionOn() != null) {
				preds.add(cb.equal(root.get("actionOn"), auditLogFilterDto.getActionOn().name()));
			}

			return cb.and(preds.toArray(new Predicate[0]));
		};
	}
}
