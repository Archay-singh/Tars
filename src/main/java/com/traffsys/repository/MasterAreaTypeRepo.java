package com.traffsys.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.traffsys.entity.MasterAreaType;

@Repository
public interface MasterAreaTypeRepo extends JpaRepository<MasterAreaType, Integer> {

	boolean existsByAreaType(String type);

}
