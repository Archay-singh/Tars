package com.traffsys.serviceImpl;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import com.traffsys.appConstant.AuditAction;
import com.traffsys.appConstant.AuditActionOn;
import com.traffsys.audit.Auditable;
import com.traffsys.dto.ApiRequest;
import com.traffsys.dto.ApiResponse;
import com.traffsys.dto.IncidentDto;
import com.traffsys.dto.IncidentFilterReqDto;
import com.traffsys.entity.Incident;
import com.traffsys.exception.ResourceNotFoundException;
import com.traffsys.repository.IncidentLocationRepo;
import com.traffsys.repository.IncidentRepo;
import com.traffsys.repository.MasterAccidentTypeRepo;
import com.traffsys.repository.MasterAreaTypeRepo;
import com.traffsys.repository.MasterCrashTypeRepo;
import com.traffsys.repository.MasterRoadFeatureRepo;
import com.traffsys.repository.MasterRoadTypeRepo;
import com.traffsys.repository.MasterWeatherRepo;
import com.traffsys.specification.IncidentSpecification;
import com.traffsys.util.AppMsg;
import com.traffsys.util.MapperUtil;
import com.traffys.service.IncidentService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class IncidentServiceImpl implements IncidentService {

	private final IncidentRepo incidentsRepo;
	private final MapperUtil mapper;
	private final MasterWeatherRepo weatherRepo;
	private final MasterRoadTypeRepo roadTypeRepo;
	private final MasterAreaTypeRepo areaTypeRepo;
	private final MasterRoadFeatureRepo roadFeatureRepo;
	private final MasterAccidentTypeRepo accidentTypeRepo;
	private final MasterCrashTypeRepo crashTypeRepo;
	private final IncidentLocationRepo locationRepo;

	@Override
	public ApiResponse findAll(@Valid ApiRequest request) {

		    int currentPage = (request != null && request.getCurrentPage() != null)
		            ? request.getCurrentPage()
		            : 0;

		    int pageSize = (request != null && request.getPageSize() != null)
		            ? request.getPageSize()
		            : 10;

		    if (currentPage < 0 || pageSize <= 0) {
		        throw new IllegalArgumentException("Invalid pagination parameters");
		    }

		    Pageable paging = PageRequest.of(currentPage, pageSize);

		    Page<Incident> incidents = incidentsRepo.findAll(paging);

		    if (incidents.isEmpty()) {
		        throw new ResourceNotFoundException();
		    }

		    return ApiResponse.builder()
		            .currentPage(incidents.getNumber())
		            .totalPage(incidents.getTotalPages())
		            .totalRecords(incidents.getTotalElements())
		            .message(AppMsg.FETCHED_SUCCESSFULLY)
		            .data(incidents.getContent())
		            .build();
		}

	@Auditable(action = AuditAction.Add, actionOn = AuditActionOn.Incident, successMessage = "User {actor} added incident {0.incidentNo}", recordId = "{result.id}")
	@Transactional
	@Override
	public ApiResponse create(IncidentDto dto) {

	    Incident incident = mapper.mapObject(dto, Incident.class);

	    // Existing Weather
	    if (dto.getMWeatherType() != null) {
	        incident.setMWeatherType(
	            weatherRepo.findById(dto.getMWeatherType().getId())
	                .orElseThrow(() -> {
	                    log.error("Weather Type not found, ID: {}",
	                            dto.getMWeatherType().getId());
	                    return new ResourceNotFoundException();
	                })
	        );
	    }

	    // Existing Road Type
	    if (dto.getMRoadType() != null) {
	        incident.setMRoadType(
	                roadTypeRepo.findById(dto.getMRoadType().getId())
	                .orElseThrow(() -> {
	                    log.error("Mroad Type not found, ID: {}",
	                            dto.getMRoadType().getId());
	                    return new ResourceNotFoundException();
	                })
	        );
	    }

	    // Existing Area Type
	    if (dto.getMAreaType() != null) {
	        incident.setMAreaType(
	                areaTypeRepo.findById(dto.getMAreaType().getId())
	                .orElseThrow(() -> {
	                    log.error("mArea Type not found, ID: {}",
	                            dto.getMAreaType().getId());
	                    return new ResourceNotFoundException();
	                   })
	                );
	    }

	    // Existing Road Feature
	    if (dto.getMRoadFeature() != null) {
	        incident.setMRoadFeature(
	                roadFeatureRepo.findById(dto.getMRoadFeature().getId())
	                .orElseThrow(() -> {
	                    log.error("MroadFeature Type not found, ID: {}",
	                            dto.getMRoadFeature().getId());
	                    return new ResourceNotFoundException();
	                   })
	                );
	    }

	    // Existing Accident Type
	    if (dto.getMAccidentType() != null) {
	        incident.setMAccidentType(
	                accidentTypeRepo.findById(dto.getMAccidentType().getId())
	                .orElseThrow(() -> {
	                    log.error("Maccident Type not found, ID: {}",
	                            dto.getMAccidentType().getId());
	                    return new ResourceNotFoundException();
	                   })
	                );
	    }

	    // Existing Crash Type
	    if (dto.getMCrashType() != null) {
	        incident.setMCrashType(
	                crashTypeRepo.findById(dto.getMCrashType().getId())
	                .orElseThrow(() -> {
	                    log.error("Mcrash Type not found, ID: {}",
	                            dto.getMCrashType().getId());
	                    return new ResourceNotFoundException();
	                   })
	                );
	    }

	    // Existing Location
	    if (dto.getMLocation() != null) {
	        incident.setMLocation(
	                locationRepo.findById(dto.getMLocation().getId())
	                .orElseThrow(() -> {
	                    log.error("Mlocation not found, ID: {}",
	                            dto.getMLocation().getId());
	                    return new ResourceNotFoundException();
	                   })
	                );
	    }

	    Incident savedIncident = incidentsRepo.save(incident);

	    log.info("Saved Incident: {}", savedIncident);
	    log.info("Weather: {}", savedIncident.getMWeatherType());
	    log.info("Area: {}", savedIncident.getMAreaType());
	    log.info("Road Type: {}", savedIncident.getMRoadType());
	    log.info("Accident Type: {}", savedIncident.getMAccidentType());

	    return ApiResponse.builder()
	            .message(AppMsg.SAVED_SUCCESSFULLY)
	            .data(savedIncident)
	            .build();
	}

	@Override
	public ApiResponse getIncidentFilterDataReq(IncidentFilterReqDto filterReqDto) {

		Pageable paging = PageRequest.of(filterReqDto.getPage() != null ? filterReqDto.getPage() : 0,
				filterReqDto.getSize() != null ? filterReqDto.getSize() : 10,
				Sort.by("asc".equalsIgnoreCase(filterReqDto.getDirection()) ? Sort.Direction.ASC : Sort.Direction.DESC,
						filterReqDto.getSortBy() != null ? filterReqDto.getSortBy() : "incidentTimeStamp"));

		Page<Incident> incidents = incidentsRepo.findAll(IncidentSpecification.byFilter(filterReqDto), paging);

		if (incidents.isEmpty()) {
			throw new ResourceNotFoundException();
		}

		return ApiResponse.builder().currentPage(incidents.getNumber()).totalPage(incidents.getTotalPages())
				.totalRecords(incidents.getTotalElements()).message(AppMsg.FETCHED_SUCCESSFULLY)
				.data(incidents.getContent()).build();
	}

}