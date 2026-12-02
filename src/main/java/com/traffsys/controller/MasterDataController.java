package com.traffsys.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.traffsys.dto.ApiResponse;
import com.traffys.service.MasterDataService;


//@RequiredArgsConstructor
@Validated
@RestController
@RequestMapping(path = "{version}/getApi")
public class MasterDataController {
	
	@Autowired
	@Qualifier("masterDataServiceImpl")
	private MasterDataService dataService;
	
	@GetMapping(value = "getWeatherType",version = "v1")
	public ApiResponse getWeatherType() {
		return dataService.getWeatherType();
	}

	@GetMapping(value = "getRoadType",version = "v1")
	public ApiResponse getRoadType() {
		return dataService.getRoadType();
	}

	@GetMapping(value = "getAreaType",version = "v1")
	public ApiResponse getAreaType() {
		return dataService.getAreaType();
	}

	@GetMapping(value = "getRoadFeature",version = "v1")
	public ApiResponse getRoadFeature() {
		return dataService.getRoadFeature();
	}

	@GetMapping(value = "getAccidentType",version = "v1")
	public ApiResponse getAccidentType() {
		return dataService.getAccidentType();
	}

	@GetMapping(value = "getMasterData",version = "v1")
	public ApiResponse getMasterData() {
		return dataService.getMasterDataService();
	}

}
