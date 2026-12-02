package com.traffsys.serviceImpl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.traffsys.dto.ApiResponse;
import com.traffsys.dto.CustomFilterDtoRequest;
import com.traffsys.projection.AreaWiseProj;
import com.traffsys.projection.IncidentCountCustomProjection;
import com.traffsys.projection.RoadFeatureProj;
import com.traffsys.projection.RoadWiseProj;
import com.traffsys.projection.WeatherTypeProj;
import com.traffsys.repository.IncidentRepo;
import com.traffys.service.RepotService;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class ReportServiceImpl implements RepotService {
	
	private final IncidentRepo incidentRepo;
	
	@Override
	public ApiResponse getCustomReport(CustomFilterDtoRequest dto) {

	    LocalDate startDate = dto.getStartDate();
	    LocalDate endDate = dto.getEndDate();

	    if (endDate != null && endDate.isBefore(startDate)) {
	        throw new IllegalArgumentException(
	                "End date cannot be before start date");
	    }

	    LocalDateTime fromDate = startDate.atStartOfDay();

	    LocalDateTime toDate = (endDate != null
	            ? endDate.plusDays(1)
	            : startDate.plusDays(1)).atStartOfDay();

	   
	    IncidentCountCustomProjection result = incidentRepo.getCustomIncidentCount(
	            fromDate,
	            toDate,
	            normalize(dto.getRoadType()),
	            normalize(dto.getRoadFeature()),
	            normalize(dto.getAreaType()),
	            normalize(dto.getWeatherType())
	    );

	    return ApiResponse.builder().message("Custom report generated successfully")
	            .data(result)
	            .build();
	}

	private String normalize(String value) {
	    return (value == null || value.isBlank())
	            ? null
	            : value.trim();
	}

	@Override
	public ApiResponse getAreaWiseReport(
	        LocalDate startDate,
	        LocalDate endDate) {

		LocalDateTime fromDate = startDate != null
		        ? startDate.atStartOfDay()
		        : null;

		LocalDateTime toDate = endDate != null
		        ? endDate.plusDays(1).atStartOfDay()
		        : null;

		
	    List<AreaWiseProj> result =incidentRepo.getAreaWiseReport(fromDate, toDate);

	    Map<String, Map<String, Long>> response = new LinkedHashMap<>();

	    for (AreaWiseProj item : result) {

	        Map<String, Long> counts = new LinkedHashMap<>();

	        counts.put("major", item.getMajor());
	        counts.put("minor", item.getMinor());
	        counts.put("fatal", item.getFatal());
	        counts.put("noInjury", item.getNoInjury());

	        response.put(item.getAreaType(), counts);
	    }

	    return ApiResponse.builder()
	            .status(1)
	            .message("Success")
	            .data(response)
	            .build();
	}

	@Override
	public ApiResponse getRoadTypeReport(LocalDate startDate, LocalDate endDate) {
		
		LocalDateTime fromDate = startDate != null
		        ? startDate.atStartOfDay()
		        : null;

		LocalDateTime toDate = endDate != null
		        ? endDate.plusDays(1).atStartOfDay()
		        : null;
		 List<RoadWiseProj> result =
		            incidentRepo.getRoadTypeReport(fromDate, toDate);

		    Map<String, Map<String, Long>> response = new LinkedHashMap<>();

		    for (RoadWiseProj item : result) {

		        Map<String, Long> counts = new LinkedHashMap<>();

		        counts.put("major", item.getMajor());
		        counts.put("minor", item.getMinor());
		        counts.put("fatal", item.getFatal());
		        counts.put("noInjury", item.getNoInjury());

		        response.put(item.getRoadType(), counts);
		    }

		    return ApiResponse.builder()
		            .status(1)
		            .message("Success")
		            .data(response)
		            .build();
		}

	@Override
	public ApiResponse getRoadFeatureReport(LocalDate startDate, LocalDate endDate) {
		
		LocalDateTime fromDate = startDate != null
		        ? startDate.atStartOfDay()
		        : null;

		LocalDateTime toDate = endDate != null
		        ? endDate.plusDays(1).atStartOfDay()
		        : null;
		   List<RoadFeatureProj> result =
		            incidentRepo.getRoadFeatureReport(fromDate, toDate);

		    Map<String, Map<String, Long>> response = new LinkedHashMap<>();

		    for (RoadFeatureProj item : result) {

		        Map<String, Long> counts = new LinkedHashMap<>();

		        counts.put("major", item.getMajor());
		        counts.put("minor", item.getMinor());
		        counts.put("fatal", item.getFatal());
		        counts.put("noInjury", item.getNoInjury());

		        response.put(item.getRoadFeature(), counts);
		    }

		    return ApiResponse.builder()
		            .status(1)
		            .message("Success")
		            .data(response)
		            .build();
		}

	@Override
	public ApiResponse getWeatherTypeReport(LocalDate startDate, LocalDate endDate) {
		
		LocalDateTime fromDate = startDate != null
		        ? startDate.atStartOfDay()
		        : null;

		LocalDateTime toDate = endDate != null
		        ? endDate.plusDays(1).atStartOfDay()
		        : null;
		   List<WeatherTypeProj> result =
		            incidentRepo.getWeatherTypeReport(
		            		fromDate,
		            		toDate
		            );

		    Map<String, Map<String, Long>> response = new LinkedHashMap<>();

		    for (WeatherTypeProj item : result) {

		        Map<String, Long> counts = new LinkedHashMap<>();

		        counts.put("major", item.getMajor());
		        counts.put("minor", item.getMinor());
		        counts.put("fatal", item.getFatal());
		        counts.put("noInjury", item.getNoInjury());

		        response.put(item.getWeatherType(), counts);
		    }

		    return ApiResponse.builder()
		            .status(1)
		            .message("Success")
		            .data(response)
		            .build();
		}

}
