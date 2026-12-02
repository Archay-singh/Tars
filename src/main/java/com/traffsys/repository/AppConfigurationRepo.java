package com.traffsys.repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.traffsys.appConstant.Module;
import com.traffsys.entity.AppConfiguration;

@Repository
public interface AppConfigurationRepo extends JpaRepository<AppConfiguration, Integer> {
	
	Optional<AppConfiguration> findByConfigKey(String configKey);

	List<AppConfiguration> findByModule(Module module);

	@Query("select c.configKey from AppConfiguration c")
	Set<String> findAllConfigKeys();

}
