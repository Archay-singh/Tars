package com.traffys.service;

import com.traffsys.dto.ApiResponse;
import com.traffsys.dto.LicenseDto;
import com.traffsys.entity.License;

public interface LicenseService {

	ApiResponse upload(final LicenseDto licenseDto);
	ApiResponse remove();
	ApiResponse update(final LicenseDto licenseDto);
	ApiResponse find();
	License findInternal();
	boolean checkLicense();
	boolean isLicenseValid();
	String licErrorCode();
}
