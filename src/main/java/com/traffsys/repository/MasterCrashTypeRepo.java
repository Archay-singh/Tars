package com.traffsys.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.traffsys.entity.MasterCrashType;

public interface MasterCrashTypeRepo extends JpaRepository<MasterCrashType, Integer> {

	boolean existsByCrashType(String type);

}
