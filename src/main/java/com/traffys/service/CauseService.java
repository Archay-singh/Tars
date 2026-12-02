package com.traffys.service;

import com.traffsys.dto.ApiRequest;
import com.traffsys.dto.ApiResponse;
import com.traffsys.dto.CauseDto;

import jakarta.validation.Valid;

public interface CauseService {

	ApiResponse create(@Valid CauseDto dto);

	ApiResponse findAll(@Valid ApiRequest request);

}
