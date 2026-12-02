package com.traffsys.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.traffsys.entity.MasterAccidentType;

public interface MasterAccidentTypeRepo extends JpaRepository<MasterAccidentType, Integer> {

	boolean existsByAccidentType(String type);

}
