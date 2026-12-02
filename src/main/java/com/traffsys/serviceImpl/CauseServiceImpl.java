package com.traffsys.serviceImpl;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.traffsys.dto.ApiRequest;
import com.traffsys.dto.ApiResponse;
import com.traffsys.dto.CauseDto;
import com.traffsys.entity.Causes;
import com.traffsys.entity.Incident;
import com.traffsys.exception.ResourceNotFoundException;
import com.traffsys.repository.CauseRepo;
import com.traffsys.util.AppMsg;
import com.traffsys.util.MapperUtil;
import com.traffys.service.CauseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CauseServiceImpl implements CauseService {

	private final CauseRepo causeRepo;
	
	private final MapperUtil mapper;
	
	
	
	@Override
	public ApiResponse create(@Valid CauseDto dto) {
    
		Causes cause= mapper.mapObject(dto, Causes.class);
		causeRepo.save(cause);
		return ApiResponse.builder().status(200).message("Cause created successfully").data(cause).build();
	}
	
	
	@Override
	public ApiResponse findAll(@Valid ApiRequest request) {

		    int currentPage = (request != null && request.getCurrentPage() != null)
		            ? request.getCurrentPage()
		            : 0;

		    int pageSize = (request != null && request.getPageSize() != null)
		            ? request.getPageSize()
		            : 10;

		    if (currentPage < 0 || pageSize <= 0) {
		        throw new IllegalArgumentException("Invalid pagination parameters");
		    }

		    Pageable paging = PageRequest.of(currentPage, pageSize);

		    Page<Causes> incidents = causeRepo.findAll(paging);

		    if (incidents.isEmpty()) {
		        throw new ResourceNotFoundException();
		    }

		    return ApiResponse.builder()
		            .currentPage(incidents.getNumber())
		            .totalPage(incidents.getTotalPages())
		            .totalRecords(incidents.getTotalElements())
		            .message(AppMsg.FETCHED_SUCCESSFULLY)
		            .data(incidents.getContent())
		            .build();
		}

}
