package com.traffys.service;

import com.traffsys.dto.ApiResponse;

public interface MasterDataService {

	ApiResponse getMasterDataService();

	ApiResponse getWeatherType();

	ApiResponse getRoadType();

	ApiResponse getAreaType();

	ApiResponse getRoadFeature();

	ApiResponse getAccidentType();
}
