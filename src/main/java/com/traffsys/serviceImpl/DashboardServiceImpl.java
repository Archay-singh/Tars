package com.traffsys.serviceImpl;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import com.traffsys.dto.ApiResponse;
import com.traffsys.projection.IncidentCharProj;
import com.traffsys.projection.IncidentStatsproj;
import com.traffsys.repository.DashboardRepository;
import com.traffys.service.DashboardService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

	private final DashboardRepository dashboardRepo;

	@Override public ApiResponse getIncidentChart() {

		LocalDate today = LocalDate.now();
		LocalDate startDate = today.minusDays(14);

		List<Map<String, Object>> incidentData = new ArrayList<>();

		for (LocalDate date = startDate; !date.isAfter(today); date = date.plusDays(1)) {

			LocalDateTime fromDate = date.atStartOfDay();
			LocalDateTime toDate = date.plusDays(1).atStartOfDay();

			IncidentCharProj result = dashboardRepo.getIncidentChartByDate(fromDate, toDate);

			Map<String, Object> dailyData = new LinkedHashMap<>();

			dailyData.put("incidentDate", date);
			dailyData.put("totalAccident", zeroIfNull(result.getTotalAccident()));
			dailyData.put("fatal", zeroIfNull(result.getFatal()));
			dailyData.put("major", zeroIfNull(result.getMajor()));
			dailyData.put("minor", zeroIfNull(result.getMinor()));
			dailyData.put("noInjury", zeroIfNull(result.getNoInjury()));

			incidentData.add(dailyData);
		}

		return ApiResponse.builder().status(1).message("Success").data(incidentData).build();
	}

	private Long zeroIfNull(Long value) {
		return value == null ? 0L : value;
	}

	@Override
	public ApiResponse getTodayIncidentStats() {

		LocalDate today = LocalDate.now();

		LocalDateTime startDate = today.atStartOfDay();
		LocalDateTime endDate = today.plusDays(1).atStartOfDay();

		Long totalCount = dashboardRepo.getTotalIncident(startDate, endDate);

		Map<String, Object> incident = new LinkedHashMap<>();

		incident.put("did", 1);
		incident.put("recordDate", today);
		incident.put("totalCount", totalCount != null ? totalCount : 0L);

		incident.put("mAccidentType", getAccidentTypeStats(startDate, endDate, totalCount));

		incident.put("mAreaType", getAreaTypeStats(startDate, endDate, totalCount));

		incident.put("mRoadFeature", getRoadFeatureStats(startDate, endDate, totalCount));

		incident.put("mRoadType", getRoadTypeStats(startDate, endDate, totalCount));

		incident.put("mWeatherType", getWeatherTypeStats(startDate, endDate, totalCount));

		List<Map<String, Object>> incidentList = new ArrayList<>();
		incidentList.add(incident);

		Map<String, Object> responseMap = new HashMap<>();
		responseMap.put("incident", incidentList);

		return ApiResponse.builder().status(1).message("Successfully fetched").data(responseMap).build();

	}

	private Object getRoadTypeStats(LocalDateTime startDate, LocalDateTime endDate, Long totalCount) {

		List<IncidentStatsproj> result = dashboardRepo.getRoadTypeStats(startDate, endDate);

		List<Map<String, Object>> list = new ArrayList<>();

		for (IncidentStatsproj data : result) {

			Map<String, Object> map = new LinkedHashMap<>();

	
			map.put("roadTypeId", data.getTypeId());
			map.put("name", data.getName());
			map.put("totalRecord", data.getTotalRecord());
			map.put("percentage", (int) Math.round(calculatePercentage(data.getTotalRecord(), totalCount)));
			map.put("color", data.getColor());

			list.add(map);
		}

		return list;
	}

	private Object getWeatherTypeStats(LocalDateTime startDate, LocalDateTime endDate, Long totalCount) {

		List<IncidentStatsproj> result = dashboardRepo.getWeatherTypeStats(startDate, endDate);

		List<Map<String, Object>> list = new ArrayList<>();

		for (IncidentStatsproj data : result) {

			Map<String, Object> map = new LinkedHashMap<>();

		
			map.put("weatherTypeId", data.getTypeId());
			map.put("name", data.getName());
			map.put("totalRecord", data.getTotalRecord());
			map.put("percentage", (int) Math.round(calculatePercentage(data.getTotalRecord(), totalCount)));
			map.put("color", data.getColor());

			list.add(map);
		}

		return list;
	}

	private Object getRoadFeatureStats(LocalDateTime startDate, LocalDateTime endDate, Long totalCount) {

		List<IncidentStatsproj> result = dashboardRepo.getRoadFeatureStats(startDate, endDate);

		List<Map<String, Object>> list = new ArrayList<>();

		for (IncidentStatsproj data : result) {

			Map<String, Object> map = new LinkedHashMap<>();

		
			map.put("roadFeatureId", data.getTypeId());
			map.put("name", data.getName());
			map.put("totalRecord", data.getTotalRecord());
			map.put("percentage", (int) Math.round(calculatePercentage(data.getTotalRecord(), totalCount)));
			map.put("color", data.getColor());

			list.add(map);
		}

		return list;
	}

	private Object getAreaTypeStats(LocalDateTime startDate, LocalDateTime endDate, Long totalCount) {

		List<IncidentStatsproj> result = dashboardRepo.getAreaTypeStats(startDate, endDate);

		List<Map<String, Object>> list = new ArrayList<>();

		for (IncidentStatsproj data : result) {

			Map<String, Object> map = new LinkedHashMap<>();

			
			map.put("areaTypeId", data.getTypeId());
			map.put("name", data.getName());
			map.put("totalRecord", data.getTotalRecord());
			map.put("percentage", (int) Math.round(calculatePercentage(data.getTotalRecord(), totalCount)));
			map.put("color", data.getColor());

			list.add(map);
		}

		return list;
	}

	private Object getAccidentTypeStats(LocalDateTime startDate, LocalDateTime endDate, Long totalCount) {

		List<IncidentStatsproj> result = dashboardRepo.getAccidentTypeStats(startDate, endDate);

		List<Map<String, Object>> list = new ArrayList<>();

		for (IncidentStatsproj data : result) {

			Map<String, Object> map = new LinkedHashMap<>();

			map.put("accidentTypeId", data.getTypeId());
			map.put("name", data.getName());
			map.put("totalRecord", data.getTotalRecord());
			map.put("percentage", calculatePercentage(data.getTotalRecord(), totalCount));
			map.put("color", data.getColor());

			list.add(map);
		}

		return list;
	}

	private double calculatePercentage(Long count, Long totalCount) {

		if (count == null || totalCount == null || totalCount == 0) {
			return 0.0;
		}

		return Math.round((count * 10000.0) / totalCount) / 100.0;
	}
}