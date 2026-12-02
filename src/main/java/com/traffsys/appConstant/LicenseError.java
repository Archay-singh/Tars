package com.traffsys.appConstant;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum LicenseError {

	LICENSE_NOT_FOUND("E-L001"), LICENSE_EXPIRED("E-L002"), LICENSE_NOT_WRITABLE("E-L003"), FAILED_TO_REMOVE("E-L004"),LICENSE_NOT_FOUND_DB("E-L005");

	public final String label;

}
