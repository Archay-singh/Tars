package com.traffsys.controller;
import java.time.LocalDate;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.traffsys.dto.ApiResponse;
import com.traffsys.dto.CustomFilterDtoRequest;
import com.traffys.service.RepotService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Validated
@RestController
@RequestMapping(path = "{version}/Report")
public class ReportController {

	private final RepotService reportService;

	@PostMapping(value = "custom_report", version = "v1")
	public ApiResponse getCustomReport(@Valid @RequestBody CustomFilterDtoRequest dto) {
		return reportService.getCustomReport(dto);
	}

	@PostMapping(value = "area_wise_report", version = "v1")
	public ApiResponse getAreaWiseReport(
			@RequestParam(name = "startDate", required = false)LocalDate startDate,

			@RequestParam(name = "endDate", required = false)  LocalDate endDate) {

		if (startDate == null) {
			startDate = LocalDate.now();
		}

		if (endDate == null) {
			endDate = LocalDate.now();
		}

		return reportService.getAreaWiseReport(startDate, endDate);
	}
	
	@PostMapping(value = "road_type_report", version = "v1")
	public ApiResponse getRoadTypeReport(
			@RequestParam(name = "startDate", required = false)  LocalDate startDate,

			@RequestParam(name = "endDate", required = false) LocalDate endDate) {

		if (startDate == null) {
			startDate = LocalDate.now();
		}

		if (endDate == null) {
			endDate = LocalDate.now();
		}

		return reportService.getRoadTypeReport(startDate, endDate);
	}
	
	@PostMapping(value = "road_feature_report", version = "v1")
	public ApiResponse getRoadFeatureReport(
			@RequestParam(name = "startDate", required = false)  LocalDate startDate,

			@RequestParam(name = "endDate", required = false) LocalDate endDate) {

		if (startDate == null) {
			startDate = LocalDate.now();
		}

		if (endDate == null) {
			endDate = LocalDate.now();
		}

		return reportService.getRoadFeatureReport(startDate, endDate);
	}
	
	
	@PostMapping(value = "weather_type_report", version = "v1")
	public ApiResponse getWeatherTypeReport(
			@RequestParam(name = "startDate", required = false)  LocalDate startDate,

			@RequestParam(name = "endDate", required = false) LocalDate endDate) {

		if (startDate == null) {
			startDate = LocalDate.now();
		}

		if (endDate == null) {
			endDate = LocalDate.now();
		}

		return reportService.getWeatherTypeReport(startDate, endDate);
	}
	
	
	

}
