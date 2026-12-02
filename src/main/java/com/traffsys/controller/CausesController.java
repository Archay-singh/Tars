package com.traffsys.controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.traffsys.dto.ApiRequest;
import com.traffsys.dto.ApiResponse;
import com.traffsys.dto.CauseDto;
import com.traffsys.exception.ResourceNotFoundException;
import com.traffys.service.CauseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Validated
@RestController
@RequestMapping(path = "{version}/cause")
public class CausesController {
	
	private final CauseService causeService;
	
	@PostMapping(path="add", version = "1")
	public ApiResponse create(@Valid @RequestBody CauseDto dto) {
		return causeService.create(dto);
	}
	
	@PostMapping(path = "all", version = "1")
	public ApiResponse findAll(@Valid @RequestBody ApiRequest request) throws ResourceNotFoundException {
		return causeService.findAll(request);
	}

}
