package com.traffys.service;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.traffsys.dto.ApiResponse;
import com.traffsys.dto.CustomFilterDtoRequest;

import jakarta.validation.Valid;

public interface RepotService {

	ApiResponse getCustomReport(@Valid CustomFilterDtoRequest dto);

	ApiResponse getAreaWiseReport(LocalDate startDate, LocalDate endDate);

	

	ApiResponse getRoadTypeReport(LocalDate startDate, LocalDate endDate);

	ApiResponse getRoadFeatureReport(LocalDate startDate, LocalDate endDate);

	ApiResponse getWeatherTypeReport(LocalDate startDate, LocalDate endDate);

}
