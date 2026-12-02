package com.traffsys.dto;
import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class IncidentDto {

	@Id
    private Long incident_id;

    private String incidentNo;

    private MasterWeatherDto mWeatherType;

    private MasterRoadTypeDto mRoadType;

    private MasterAreaTypeDto mAreaType;

    private MasterRoadFeatureDto mRoadFeature;

    private MasterAccidentTypeDto mAccidentType;

    private MasterCrashTypeDto mCrashType;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime timestamp;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime incidentTimeStamp;

    private String isHospitalized;

    private IncidentLocationDto mLocation;

    private List<PartyInfoDto> mPartyInfo;

    private List<ViewerInfoDto> mViewerInfo;

    private List<CauseDto> mCauses;
}