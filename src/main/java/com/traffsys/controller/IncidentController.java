package com.traffsys.controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.traffsys.dto.ApiRequest;
import com.traffsys.dto.ApiResponse;
import com.traffsys.dto.IncidentDto;
import com.traffsys.dto.IncidentFilterReqDto;
import com.traffsys.exception.ResourceNotFoundException;
import com.traffys.service.IncidentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Validated
@RestController
@RequestMapping(path = "{version}/incident")
public class IncidentController {
	
	 private final IncidentService incidentService;
	 
	    @PostMapping(path = "all", version = "1")
			public ApiResponse	 findAll(@Valid @RequestBody ApiRequest request) throws ResourceNotFoundException {
				return incidentService.findAll(request);
			}

	    @PostMapping(path = "add", version = "1")
	    public ApiResponse create(@Valid @RequestBody IncidentDto dto) {
	    	return incidentService.create(dto);
	    }
	    
	    @PostMapping(path="incident_filter_req", version = "1")
	    public ApiResponse getIncidentFilterDataReq(@RequestBody IncidentFilterReqDto filterReqDto) {
	    	return incidentService.getIncidentFilterDataReq(filterReqDto);
	    }
	    
	  
	}