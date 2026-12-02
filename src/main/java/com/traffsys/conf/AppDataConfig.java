package com.traffsys.conf;

import java.lang.reflect.Field;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Component;
import com.traffsys.appConstant.Module;
import com.traffsys.entity.AppConfiguration;
import com.traffsys.entity.IpWhitelist;
import com.traffsys.entity.MasterAccidentType;
import com.traffsys.entity.MasterAreaType;
import com.traffsys.entity.MasterCrashType;
import com.traffsys.entity.MasterRoadFeature;
import com.traffsys.entity.MasterRoadType;
import com.traffsys.entity.MasterVehicleType;
import com.traffsys.entity.MasterWeather;
import com.traffsys.repository.IpWhiteListRepo;
import com.traffsys.repository.MasterAccidentTypeRepo;
import com.traffsys.repository.MasterAreaTypeRepo;
import com.traffsys.repository.MasterCrashTypeRepo;
import com.traffsys.repository.MasterRoadFeatureRepo;
import com.traffsys.repository.MasterRoadTypeRepo;
import com.traffsys.repository.MasterVehicleTypeRepo;
import com.traffsys.repository.MasterWeatherRepo;
import com.traffsys.serviceImpl.AppConfigService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class AppDataConfig implements ApplicationRunner {

	private final String LOG_KEY = "[INIT-APP-DATA]";
	private final IpWhiteListRepo whitelistRepo;
	private final AppConfigService propertyService;
	private final AppProperty appProperty;

	private final MasterAccidentTypeRepo accidentTypeRepo;
	private final MasterAreaTypeRepo areaTypeRepo;
	private final MasterRoadFeatureRepo roadFeatureRepo;
	private final MasterRoadTypeRepo roadTypeRepo;
	private final MasterCrashTypeRepo crashTypeRepo;
	private final MasterVehicleTypeRepo vehicleTypeRepo;
	private final MasterWeatherRepo weatherRepo;

	@Override
	public void run(@NonNull ApplicationArguments args) throws Exception {
		addDefaultWhitelist();
		addDefaultAppProperties();
		addMasterData();
	}

	private void addDefaultWhitelist() {
		try {
			if (whitelistRepo.count() < 1) {
				log.debug("{} Initializing default allow domain to : * ", LOG_KEY);
				whitelistRepo.save(IpWhitelist.builder().ip("*").build());
				log.debug("{} Initialized default allow domain to : * ", LOG_KEY);
			}
		} catch (DataIntegrityViolationException e) {
			log.warn("{} Whitelist already added.", LOG_KEY);
		}

	}

	@Transactional
	private void addMasterData() {

		// 1. Master Accident Type
		addAccidentType("Fatal", "Fatal Accident", "#990000");
		addAccidentType("Major", "Major Accident", "#000000");
		addAccidentType("Minor", "Minor Accident", "#808080");
		addAccidentType("No Injury", "No Injury", "#cc9900");

		// 2. Master Area Type
		addAreaType("Rural", "Rural Area", "#ff9999");
		addAreaType("Urban", "Urban Area", "#3cb371");

		// 3. Master Road Feature
		addRoadFeature("Bridge", "Bridge", "#0077b3");
		addRoadFeature("Culvert", "Culvert", "#732673");
		addRoadFeature("Curved Road", "Curved Road", "#006666");
		addRoadFeature("Potholes", "Potholes", "#270c27");
		addRoadFeature("Straight Road", "Straight Road", "#00cc99");
		addRoadFeature("Others", "Others", "#ffbf80");

		// 4. Master Road Type
		addRoadType("National Highway", "National Highway", "#006666");
		addRoadType("Expressway", "Expressway", "#33001a");
		addRoadType("Parking Lot", "Parking Lot", "#666666");
		addRoadType("State Highway", "State Highway", "#ffbf80");
		addRoadType("Street", "Street", "#6699ff");
		addRoadType("Others", "Others", "#ffbf80");

		// 5. Master Crash Type
		addCrashType("Head-On Collision", "Head-On Collision", "#006666");
		addCrashType("Rear-End Crashes", "Rear-End Crashes", "#33001a");
		addCrashType("Side Impact", "Side Impact", "#666666");
		addCrashType("Fatal Crash", "Fatal Crash", "#6699ff");
		addCrashType("Others", "Others", "#ffbf80");

		// 6. Master Vehicle Type
		addVehicleType("Two wheeler", "Two wheeler", "#006666");
		addVehicleType("Three wheeler", "Three wheeler", "#8c8c8c");
		addVehicleType("Car", "Car", "#006666");
		addVehicleType("Bus", "Bus", "#c9bd50");
		addVehicleType("Light Truck", "Light Truck", "#BFBAC2");
		addVehicleType("Truck", "Truck", "#F1F1F1");
		addVehicleType("Others", "Others", "#ffbf80");

		// 7. Master Weather
		addWeather("Cloudy", "Cloudy", "#F1F1F1");
		addWeather("Foggy/Misty", "Foggy/Misty", "#9900e6");
		addWeather("Rainy", "Rainy", "#8c8c8c");
		addWeather("Snowy", "Snowy", "#BFBAC2");
		addWeather("Sunny/Clear", "Sunny/Clear", "#c9bd50");
		addWeather("Hail/Sleet", "Hail/Sleet", "#33cccc");
		addWeather("Others", "Others", "#ffbf80");

		log.info("{} Master data initialization completed.", LOG_KEY);
	}

	private void addAccidentType(String type, String description, String color) {

		if (!accidentTypeRepo.existsByAccidentType(type)) {

			MasterAccidentType entity = new MasterAccidentType();
			entity.setAccidentType(type);
			entity.setDescription(description);
			entity.setColor(color);

			accidentTypeRepo.save(entity);

			log.info("Added Accident Type: {}", type);
		}
	}

	private void addAreaType(String type, String description, String color) {

		if (!areaTypeRepo.existsByAreaType(type)) {

			MasterAreaType entity = new MasterAreaType();
			entity.setAreaType(type);
			entity.setDescription(description);
			entity.setColor(color);

			areaTypeRepo.save(entity);

			log.info("Added Area Type: {}", type);
		}
	}

	private void addRoadFeature(String feature, String description, String color) {

		if (!roadFeatureRepo.existsByRoadFeature(feature)) {

			MasterRoadFeature entity = new MasterRoadFeature();
			entity.setRoadFeature(feature);
			entity.setDescription(description);
			entity.setColor(color);

			roadFeatureRepo.save(entity);

			log.info("Added Road Feature: {}", feature);
		}
	}

	private void addRoadType(String type, String description, String color) {

		if (!roadTypeRepo.existsByRoadType(type)) {

			MasterRoadType entity = new MasterRoadType();
			entity.setRoadType(type);
			entity.setDescription(description);
			entity.setColor(color);

			roadTypeRepo.save(entity);

			log.info("Added Road Type: {}", type);
		}
	}

	private void addCrashType(String type, String description, String color) {

		if (!crashTypeRepo.existsByCrashType(type)) {

			MasterCrashType entity = new MasterCrashType();
			entity.setCrashType(type);
			entity.setDescription(description);
			entity.setColor(color);

			crashTypeRepo.save(entity);

			log.info("Added Crash Type: {}", type);
		}
	}

	private void addVehicleType(String type, String description, String color) {

		if (!vehicleTypeRepo.existsByVehicleType(type)) {

			MasterVehicleType entity = new MasterVehicleType();
			entity.setVehicleType(type);
			entity.setDescription(description);
			entity.setColor(color);

			vehicleTypeRepo.save(entity);

			log.info("Added Vehicle Type: {}", type);
		}
	}

	private void addWeather(String type, String description, String color) {

		if (!weatherRepo.existsByWeatherType(type)) {

			MasterWeather entity = new MasterWeather();
			entity.setWeatherType(type);
			entity.setDescription(description);
			entity.setColor(color);

			weatherRepo.save(entity);

			log.info("Added Weather Type: {}", type);
		}
	}

	private void addDefaultAppProperties() {

		// Fetch existing keys from DB
		Set<String> existingKeys = propertyService.findAllConfigKeys();

		List<AppConfiguration> configsToInsert = new ArrayList<>();

		for (Field field : AppProperty.class.getDeclaredFields()) {

			field.setAccessible(true);

			Object value;
			try {
				value = field.get(appProperty);
			} catch (IllegalAccessException e) {
				continue;
			}

			if (value == null)
				continue;

			String key = field.getName();

			// Skip if already exists
			if (existingKeys.contains(key)) {
				continue;
			}

			AppConfiguration config = new AppConfiguration();

			/*
			 * if (key.toLowerCase().contains("nic"))
			 * config.setModule(com.traffsys.appconstant.Module.Nic); else
			 */
			config.setModule(Module.Api);
			config.setConfigKey(key);
			config.setActive(true);
			config.setDescription("Auto generated");

			// VALUE HANDLING
			if (value instanceof Path path) {
				config.setConfigValue(Set.of(path.toString()));
			} else if (value instanceof Boolean bool) {
				config.setConfigValue(Set.of(String.valueOf(bool)));
			} else if (value instanceof Set<?> set) {
				config.setConfigValue(set.stream().map(String::valueOf).collect(Collectors.toSet()));
			} else {
				config.setConfigValue(Set.of(String.valueOf(value)));
			}

			configsToInsert.add(config);
		}

		// Insert only missing ones
		if (!configsToInsert.isEmpty()) {
			propertyService.saveAllConfig(configsToInsert);
			log.info("{} Added {} missing configs", LOG_KEY, configsToInsert.size());
		}
	}
}
