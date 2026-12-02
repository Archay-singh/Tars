package com.traffsys.conf;

import java.nio.file.Path;
import java.nio.file.Paths;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import lombok.Data;

@Data
@Component
@ConfigurationProperties(prefix = "app", ignoreUnknownFields = true)
public class AppProperty {

	private Path workingDir = Paths.get("/opt");
	private Path pathEvidence = Paths.get("ETMCS-DIR/Web-Dir/Enplate");
	private Path pathEvidenceBlacklist = Paths.get("ETMCS-DIR/Web-Dir/Blacklist");
	private Path pathLogo = Paths.get("ETMCS-DIR/Web-Dir/Logo");

	// private boolean checkSpeed;
	private boolean checkVehicleNo; // to enable/disable vehicle no pattern check
	private boolean enableBlacklist; // To enable disable blacklist check
	private String depCity; // Deployment city name
	private String vahanCity;// To set vahan city(to fetch vahan/RC info of a vehicle)
	
	//private boolean mockMode; // To enable/disable mock mode for testing without actual ANPR data

	@PostConstruct
	public void logProps() {
		System.out.println("Blacklist enabled: " + enableBlacklist);
	}
}
