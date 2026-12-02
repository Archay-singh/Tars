package com.traffsys.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.traffsys.entity.MasterWeather;

@Repository
public interface MasterWeatherRepo extends JpaRepository<MasterWeather, Integer> {

	boolean existsByWeatherType(String type);

}
