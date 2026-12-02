package com.traffys.service;

import com.traffsys.dto.ApiResponse;

import com.traffsys.dto.AuditLogFilterDto;

import com.traffsys.exception.ResourceNotFoundException;

public interface AuditService {

	ApiResponse getAll(AuditLogFilterDto filter) throws ResourceNotFoundException;
	ApiResponse getById(long id) throws ResourceNotFoundException;

}
