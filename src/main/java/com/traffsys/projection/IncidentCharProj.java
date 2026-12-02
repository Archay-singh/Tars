package com.traffsys.projection;

import java.time.LocalDate;

public interface IncidentCharProj {

	    LocalDate getIncidentDate();

	    Long getTotalAccident();

	    Long getFatal();

	    Long getMajor();

	    Long getMinor();

	    Long getNoInjury();
	}