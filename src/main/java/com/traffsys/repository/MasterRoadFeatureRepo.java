package com.traffsys.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.traffsys.entity.MasterRoadFeature;

public interface MasterRoadFeatureRepo extends JpaRepository<MasterRoadFeature, Integer> {

	boolean existsByRoadFeature(String feature);

}
