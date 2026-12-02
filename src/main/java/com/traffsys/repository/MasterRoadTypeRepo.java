package com.traffsys.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.traffsys.entity.MasterRoadType;

public interface MasterRoadTypeRepo extends JpaRepository<MasterRoadType, Integer> {

	boolean existsByRoadType(String type);

}
