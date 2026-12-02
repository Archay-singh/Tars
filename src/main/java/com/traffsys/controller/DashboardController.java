package com.traffsys.controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.traffsys.dto.ApiResponse;
import com.traffys.service.DashboardService;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Validated
@RestController
@RequestMapping(path = "{version}/Dashboard")
public class DashboardController {
	
	private final DashboardService dashboardService;
	
	@GetMapping(path = "incident_chart", version = "1")
	public ApiResponse getIncidentChart() {
		return dashboardService.getIncidentChart();
	}
	
	 @GetMapping(path = "today_incident_stats", version = "1")
	    public ApiResponse getTodayIncidentStats() {
	        return dashboardService.getTodayIncidentStats();
	    }
	

}
