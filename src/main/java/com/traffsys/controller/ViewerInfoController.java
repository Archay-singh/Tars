package com.traffsys.controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.traffsys.dto.ApiResponse;
import com.traffsys.dto.ViewerInfoDto;
import com.traffys.service.viewerInfoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Validated
@RestController
@RequestMapping(path = "{version}/viewr_info")
public class ViewerInfoController {
	
	private final viewerInfoService viewerInfoService;
	

	@PostMapping(path = "add", version = "1")
	public ApiResponse create(@Valid @RequestBody ViewerInfoDto dto) {
		return viewerInfoService.create(dto);
	}
	

}
