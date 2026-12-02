package com.traffys.service;

import com.traffsys.dto.ApiRequest;
import com.traffsys.dto.ApiResponse;
import com.traffsys.dto.IncidentDto;
import com.traffsys.dto.IncidentFilterReqDto;

import jakarta.validation.Valid;

public interface IncidentService {

	ApiResponse create(@Valid IncidentDto dto);

	ApiResponse findAll(@Valid ApiRequest request);

	ApiResponse getIncidentFilterDataReq(IncidentFilterReqDto filterReqDto);



}
