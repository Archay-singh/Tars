package com.traffsys.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.traffsys.entity.MasterVehicleType;

public interface MasterVehicleTypeRepo extends JpaRepository<MasterVehicleType, Long> {

	boolean existsByVehicleType(String type);

}
