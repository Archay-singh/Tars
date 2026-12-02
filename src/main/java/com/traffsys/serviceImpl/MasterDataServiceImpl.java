package com.traffsys.serviceImpl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.traffsys.dto.ApiResponse;
import com.traffsys.entity.MasterAccidentType;
import com.traffsys.entity.MasterAreaType;
import com.traffsys.entity.MasterRoadFeature;
import com.traffsys.entity.MasterRoadType;
import com.traffsys.entity.MasterWeather;
import com.traffsys.repository.MasterAccidentTypeRepo;
import com.traffsys.repository.MasterAreaTypeRepo;
import com.traffsys.repository.MasterCrashTypeRepo;
import com.traffsys.repository.MasterRoadFeatureRepo;
import com.traffsys.repository.MasterRoadTypeRepo;
import com.traffsys.repository.MasterVehicleTypeRepo;
import com.traffsys.repository.MasterWeatherRepo;
import com.traffsys.util.AppConstant;
import com.traffys.service.MasterDataService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service("masterDataServiceImpl")
@RequiredArgsConstructor
public class MasterDataServiceImpl implements MasterDataService {

	@Autowired private MasterWeatherRepo masterWeatherRepo;
	@Autowired private MasterAreaTypeRepo masterAreaTypeRepo;
	@Autowired private MasterAccidentTypeRepo masterAccidentTypeRepo;
	@Autowired private MasterCrashTypeRepo masterCrashTypeRepo;
	@Autowired private MasterRoadFeatureRepo masterRoadFeatureRepo;
	@Autowired private MasterRoadTypeRepo masterRoadTypeRepo;
	@Autowired private MasterVehicleTypeRepo masterVehicleTypeRepo;

	@Override
	public ApiResponse getMasterDataService() {
		Map<String, Object> data = new HashMap<>();
		data.put("weatherType", masterWeatherRepo.findAll());
		data.put("roadType", masterRoadTypeRepo.findAll());
		data.put("areaType", masterAreaTypeRepo.findAll());
		data.put("roadFeature", masterRoadFeatureRepo.findAll());
		data.put("accidentType", masterAccidentTypeRepo.findAll());
		data.put("crashType", masterCrashTypeRepo.findAll());
		data.put("vehicleType", masterVehicleTypeRepo.findAll());
		if (data != null && data.size() > 0)
			return ApiResponse.builder().data(data).build();
		return ApiResponse.builder().status(AppConstant.FAIL_STATUS_CODE).message(AppConstant.FAILED).build();
	}

	@Override
	public ApiResponse getWeatherType() {
		List<MasterWeather> weatherTypes = masterWeatherRepo.findAll();
		return (weatherTypes == null || weatherTypes.isEmpty())
				? ApiResponse.builder().status(AppConstant.FAIL_STATUS_CODE).message(AppConstant.NO_CONTENT).build()
				: ApiResponse.builder().data(weatherTypes).build();
	}

	@Override
	public ApiResponse getRoadType() {
		List<MasterRoadType> roadTypes = masterRoadTypeRepo.findAll();
		return (roadTypes == null || roadTypes.isEmpty())
				? ApiResponse.builder().status(AppConstant.FAIL_STATUS_CODE).message(AppConstant.NO_CONTENT).build()
				: ApiResponse.builder().data(roadTypes).build();
	}

	@Override
	public ApiResponse getAreaType() {
		List<MasterAreaType> areaTypes = masterAreaTypeRepo.findAll();
		return (areaTypes == null || areaTypes.isEmpty())
				? ApiResponse.builder().status(AppConstant.FAIL_STATUS_CODE).message(AppConstant.NO_CONTENT).build()
				: ApiResponse.builder().data(areaTypes).build();
	}

	@Override
	public ApiResponse getRoadFeature() {
		List<MasterRoadFeature> rFeatures = masterRoadFeatureRepo.findAll();
		return (rFeatures == null || rFeatures.isEmpty())
				? ApiResponse.builder().status(AppConstant.FAIL_STATUS_CODE).message(AppConstant.NO_CONTENT).build()
				: ApiResponse.builder().data(rFeatures).build();
	}

	@Override
	public ApiResponse getAccidentType() {
		List<MasterAccidentType> accidentTypes = masterAccidentTypeRepo.findAll();
		return (accidentTypes == null || accidentTypes.isEmpty())
				? ApiResponse.builder().status(AppConstant.FAIL_STATUS_CODE).message(AppConstant.NO_CONTENT).build()
				: ApiResponse.builder().data(accidentTypes).build();
	}

}