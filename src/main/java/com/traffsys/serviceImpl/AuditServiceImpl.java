package com.traffsys.serviceImpl;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.traffsys.appConstant.APPSTATUSCODE;
import com.traffsys.dto.ApiResponse;
import com.traffsys.dto.AuditLogDto;
import com.traffsys.dto.AuditLogFilterDto;
import com.traffsys.entity.AuditLog;
import com.traffsys.exception.BadRequestExp;
import com.traffsys.exception.ResourceNotFoundException;
import com.traffsys.repository.AuditLogRepo;

import com.traffsys.specification.AuditLogSpecification;
import com.traffsys.util.AppMsg;
import com.traffsys.util.MapperUtil;
import com.traffys.service.AuditService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuditServiceImpl implements AuditService {

	private final AuditLogRepo auditLogRepo;
	private final MapperUtil mapper;

	@Transactional(readOnly = true)
	@Override
	public ApiResponse getAll(final AuditLogFilterDto filter) throws ResourceNotFoundException {
		log.debug("[AUDIT-LOG] Fetching all records...");

		Pageable pageable = PageRequest.of(filter.getPage() == null ? 0 : filter.getPage(),
				filter.getSize() == null ? 10 : filter.getSize(), Sort.by("createdAt").descending());
		Page<AuditLog> pageData = this.auditLogRepo.findAll(AuditLogSpecification.byFilter(filter), pageable);
		if (pageData.isEmpty())
			return ApiResponse.builder().status(APPSTATUSCODE.FAIL.label).message(AppMsg.RESOURCE_NOT_FOUND).build();
		List<AuditLogDto> auditLogs = mapper.mapList(pageData.getContent(), AuditLogDto.class);
		return ApiResponse.builder().data(auditLogs).currentPage(pageData.getNumber())
				.totalPage(pageData.getTotalPages()).totalRecords(pageData.getTotalElements()).last(pageData.isLast())
				.build();
	}

	@Transactional(readOnly = true)
	@Override
	public ApiResponse getById(final long id) throws ResourceNotFoundException {
		if (id < 1)
			throw new BadRequestExp(AppMsg.ID_REQUIRED);
		AuditLog auditLog = this.auditLogRepo.findById(id).orElseThrow(ResourceNotFoundException::new);
		if(auditLog == null)
			return ApiResponse.builder().status(APPSTATUSCODE.FAIL.label).message(AppMsg.RESOURCE_NOT_FOUND).build();
		AuditLogDto auditLogDto = mapper.mapObject(auditLog, AuditLogDto.class);
		return ApiResponse.builder().data(auditLogDto).build();
	}

}
