package com.traffsys.serviceImpl;

import org.springframework.stereotype.Service;

import com.traffsys.dto.ApiResponse;
import com.traffsys.dto.ViewerInfoDto;

import com.traffsys.entity.ViewerInfo;
import com.traffsys.repository.ViewerInfoRepo;
import com.traffsys.util.MapperUtil;
import com.traffys.service.viewerInfoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ViewerInforServiceImpl implements viewerInfoService {
	
	
	private final MapperUtil mapper;
	private final ViewerInfoRepo viewerRepo;

	@Override
	public ApiResponse create(@Valid ViewerInfoDto dto) {
		ViewerInfo viewer= mapper.mapObject(dto, ViewerInfo.class);
		viewerRepo.save(viewer);
		return ApiResponse.builder().status(200).message("Cause created successfully").data(viewer).build();
	}
	
	
	
	

}
