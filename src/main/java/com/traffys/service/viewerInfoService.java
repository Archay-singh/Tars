package com.traffys.service;

import com.traffsys.dto.ApiResponse;
import com.traffsys.dto.ViewerInfoDto;

import jakarta.validation.Valid;

public interface viewerInfoService {

	ApiResponse create(@Valid ViewerInfoDto dto);

}
