package com.traffsys.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.traffsys.entity.IncidentLocation;

public interface IncidentLocationRepo extends JpaRepository<IncidentLocation, Integer>{
	

}
