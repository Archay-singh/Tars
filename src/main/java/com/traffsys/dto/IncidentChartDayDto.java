package com.traffsys.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class IncidentChartDayDto {
	
	    private LocalDate incidentDate;

	    private Long totalAccident;

	    private Long fatal;

	    private Long major;

	    private Long minor;

	    private Long noInjury;
	}