package com.traffsys.serviceImpl;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.traffsys.appConstant.APPSTATUSCODE;
import com.traffsys.appConstant.LicenseError;
import com.traffsys.conf.AppProperty;
import com.traffsys.dto.ApiResponse;
import com.traffsys.dto.LicenseDataDto;
import com.traffsys.dto.LicenseDto;
import com.traffsys.entity.License;
import com.traffsys.repository.LicenseRepo;

import com.traffsys.util.AppMsg;
import com.traffsys.util.MapperUtil;
import com.traffys.service.LicenseService;
import com.traffys.service.StorageService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class LicenseServiceImpl implements LicenseService {

	private final MapperUtil mapper;
	private final LicenseRepo licenseRepo;
	private final StorageService storageService;
	private final AppProperty property;
	private static final Path LICENSE_PATH = Paths.get("ETMCS-DIR/Web-Dir/License");
	private volatile boolean licenseValid = true;
	private volatile String licenseErrorCode;

	@Override
	public ApiResponse upload(final LicenseDto licenseDto) {
		// ETMCS-DIR/Web-Dir/

		Path licensePath = property.getWorkingDir().resolve(LICENSE_PATH);
		boolean isFileSaved = storageService.writeBase64File(licenseDto.getLicense(), licensePath, "License.file");
		if (isFileSaved) {
			byte[] decodedBytes = Base64.getDecoder().decode(licenseDto.getLicense());
			String licenseJson = new String(decodedBytes, StandardCharsets.UTF_8);
			log.info("Decoded License JSON: {}", licenseJson);
			LicenseDataDto licenseData = (LicenseDataDto) mapper.convertStringToObject(licenseJson, LicenseDataDto.class);
			// String decodedLicenseData =
			// AESEncryption.decryptLicense(licenseData.getData(), licenseData.getId());
			log.debug("[LICENSE]: added into storage at {}", licensePath.toAbsolutePath().toString());
			License license = (licenseRepo.count() > 0)
					? licenseRepo.findAll().get(0).setLicenseId(licenseData.getId())
							.setExpiryDate(licenseDto.getExpiryDate()).setType(licenseDto.getType()).setStatus(true)
					: License.builder().creationDate(LocalDateTime.now()).licenseId(licenseData.getId())
							.expiryDate(licenseDto.getExpiryDate()).type(licenseDto.getType()).build();
			licenseRepo.save(license);
			log.debug("[LICENSE]: added into database.");
			checkLicense();
		}
		return ((isFileSaved) ? ApiResponse.builder().build()
				: ApiResponse.builder().status(APPSTATUSCODE.FAIL.label).error(LicenseError.LICENSE_NOT_WRITABLE.label)
						.message(AppMsg.FAIL).build());
	}

	@Override
	public ApiResponse update(final LicenseDto licenseDto) {
		return upload(licenseDto);
	}

	@Override
	@Transactional
	public ApiResponse remove() {
		Path licensePath = property.getWorkingDir().resolve(LICENSE_PATH);
		try {
			boolean isFileDeleted = storageService.deleteFile(licensePath, "License.file");
			if (!isFileDeleted)
				return ApiResponse.builder().status(APPSTATUSCODE.FAIL.label).message(AppMsg.FAIL).build();
			List<License> license = licenseRepo.findAll();
			if (license == null || license.isEmpty())
				return ApiResponse.builder().status(APPSTATUSCODE.FAIL.label).message(AppMsg.LICENSE_NOT_FOUND).build();
			license.get(0).setStatus(false);
			log.debug("[LICENSE]: removed from storage {}", licensePath.toAbsolutePath().toString());
			checkLicense(); 
			return ApiResponse.builder().build();
		} catch (IOException e) {
			return ApiResponse.builder().status(APPSTATUSCODE.FAIL.label).error(LicenseError.FAILED_TO_REMOVE.label)
					.message(AppMsg.FAIL).build();
		}
	}

	@Override
	@Transactional(readOnly = true)
	public ApiResponse find() {
		List<License> license = licenseRepo.findByStatus(true);
		if (license == null || license.isEmpty())
			return ApiResponse.builder().status(APPSTATUSCODE.FAIL.label).message(AppMsg.LICENSE_NOT_FOUND).build();
		return ApiResponse.builder().data(license).build();
	}

	/*
	 * private String decryptString(final String data) { if (data != null) { return
	 * AESEncryption.decrypt(data); } else { throw new NullPointerException(); } }
	 */

	@Override
	public License findInternal() {
		if (licenseRepo.count() < 1)
			return License.builder().build();
		return licenseRepo.findByStatus(true).get(0).setId(null);
	}

//	@Override
//	public boolean checkLicense() {
//		Path licensePath = property.getWorkingDir().resolve(LICENSE_PATH).resolve("License.file");
//		log.debug("[LICENSE]: Checking license at {}", licensePath.toAbsolutePath().toString());
//		if (!Files.exists(licensePath)) {
//			licenseValid = false;
//			licenseErrorCode = LicenseError.LICENSE_NOT_FOUND.label;
//		}
//			
//		List<License> licenseData = licenseRepo.findAll();
//		if (licenseData == null || licenseData.isEmpty()) {
//			licenseValid = false;
//			licenseErrorCode = LicenseError.LICENSE_NOT_FOUND_DB.label;
//			return licenseValid;
//		}
//		if (licenseData.get(0).getExpiryDate().isBefore(LocalDate.now()) || !licenseData.get(0).isStatus()) {
//			licenseValid = false;
//			licenseErrorCode = LicenseError.LICENSE_EXPIRED.label;
//		}
//		return licenseValid;
//	}
	
	
	@Override
	public boolean checkLicense() {

	    Path licensePath = property.getWorkingDir()
	            .resolve(LICENSE_PATH)
	            .resolve("License.file");

	    log.info("[LICENSE]: Checking license at {}", licensePath.toAbsolutePath());

	    if (!Files.exists(licensePath)) {
	        log.error("[LICENSE]: License file not found at {}", licensePath.toAbsolutePath());
	        licenseValid = false;
	        licenseErrorCode = LicenseError.LICENSE_NOT_FOUND.label;
	        return false;
	    }

	    log.info("[LICENSE]: License file exists");

	    List<License> licenseData = licenseRepo.findAll();

	    if (licenseData == null || licenseData.isEmpty()) {
	        log.error("[LICENSE]: No license record found in database");
	        licenseValid = false;
	        licenseErrorCode = LicenseError.LICENSE_NOT_FOUND_DB.label;
	        return false;
	    }

	    License license = licenseData.get(0);

	    log.info(
	        "[LICENSE]: DB license found. Expiry date={}, status={}",
	        license.getExpiryDate(),
	        license.isStatus()
	    );

	    if (license.getExpiryDate().isBefore(LocalDate.now()) || !license.isStatus()) {
	        log.error(
	            "[LICENSE]: License expired or inactive. Expiry date={}, current date={}, status={}",
	            license.getExpiryDate(),
	            LocalDate.now(),
	            license.isStatus()
	        );

	        licenseValid = false;
	        licenseErrorCode = LicenseError.LICENSE_EXPIRED.label;
	        return false;
	    }

	    licenseValid = true;

	    log.info("[LICENSE]: License is valid");

	    return true;
	}

	@Override
	public boolean isLicenseValid() {
		return licenseValid;
	}

	@Override
	public String licErrorCode() {
		return licenseErrorCode;
	}
	
//	@PostConstruct
//	public void init() {
//		checkLicense();
//	}

}
