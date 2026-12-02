package com.traffsys.dto;

import java.time.LocalDate;


import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Builder
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class CustomFilterDtoRequest {
	
	    @NotNull(message = "Start date is required")
	    private LocalDate startDate;

	    private LocalDate endDate;

	    private String roadType;

	    private String roadFeature;

	    private String areaType;

	    private String weatherType;

}
