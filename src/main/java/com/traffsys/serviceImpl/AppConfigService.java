package com.traffsys.serviceImpl;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.MapPropertySource;
import org.springframework.core.env.MutablePropertySources;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.traffsys.conf.AppProperty;
import com.traffsys.dto.ApiResponse;
import com.traffsys.entity.AppConfiguration;
import com.traffsys.exception.AppException;
import com.traffsys.exception.ResourceNotFoundException;
import com.traffsys.repository.AppConfigurationRepo;
import com.traffsys.util.AppMsg;
import  com.traffsys.appConstant.Module;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
@Service
public class AppConfigService {

	@Value("${app.property.source-name:appProperties}")
	private String PROPERTY_NAME;

	private final AppProperty properties;
	private final AppConfigurationRepo appConfigRepo;
	private final ConfigurableEnvironment environment;

	public ApiResponse saveConfig(final AppConfiguration config) {
		appConfigRepo.save(config);
		reloadProperties();
		return ApiResponse.builder().build();
	}

	public ApiResponse saveAllConfig(final List<AppConfiguration> configs) {
		appConfigRepo.saveAll(configs);
		return ApiResponse.builder().build();
	}

	public ApiResponse updateConfig(final AppConfiguration config) {
		if (config.getId() < 1)
			throw new ResourceNotFoundException(AppMsg.ID_REQUIRED);
		appConfigRepo.save(config);
		reloadProperties();
		return ApiResponse.builder().build();
	}

	public ApiResponse deleteById(final int id) {
		if (id < 1)
			throw new ResourceNotFoundException(AppMsg.ID_REQUIRED);
		appConfigRepo.deleteById(id);
		reloadProperties();
		return ApiResponse.builder().build();
	}

	public ApiResponse findAll(String propOf) throws AppException {
		if (propOf == null) {
			List<AppConfiguration> conf = appConfigRepo.findAll();
			if (conf == null || conf.isEmpty())
				throw new ResourceNotFoundException();
			return ApiResponse.builder().data(conf).build();
		}
		Module module = null;
		try {
			module = Module.valueOf(propOf);
			return ApiResponse.builder().data(findByModule(module)).build();
		} catch (Exception e) {
			throw new AppException("Unexpected value: " + module);
		}

	}

	private List<AppConfiguration> findByModule(Module module) {
		List<AppConfiguration> conf = appConfigRepo.findByModule(module);
		if (conf == null || conf.isEmpty())
			throw new ResourceNotFoundException();
		return conf;
	}

	@Transactional(readOnly = true)
	public List<AppConfiguration> findAllInternal() {
		return appConfigRepo.findAll();
	}

	public ApiResponse reloadProperties() {
		List<AppConfiguration> appProperties = appConfigRepo.findAll();
		if (appProperties.isEmpty())
			return null;
		Map<String, Object> props = new HashMap<>();
		appProperties.forEach(p -> props.put(p.getConfigKey(), p.getConfigValue()));

		MutablePropertySources sources = environment.getPropertySources();
		sources.replace(PROPERTY_NAME, new MapPropertySource(PROPERTY_NAME, props));
		return ApiResponse.builder().build();
	}

	@Transactional(readOnly = true)
	public Set<String> findAllConfigKeys() {
		Set<String> config = appConfigRepo.findAllConfigKeys();
		if (config == null) {
			return Collections.emptySet();
		}
		return config;
	}
}
