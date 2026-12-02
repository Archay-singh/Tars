package com.traffsys.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.traffsys.entity.License;

@Repository
public interface LicenseRepo extends JpaRepository<License, Long> {

	List<License> findByStatus(boolean status);

}
