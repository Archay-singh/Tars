package com.traffsys.util;

import lombok.experimental.UtilityClass;

@UtilityClass
public class AppMsg {

	public static final String CREATED_SUCCESSFULLY = "Added successfully";
	public static final String UPDATED_SUCCESSFULLY = "Updated successfully";
	public static final String DELETED_SUCCESSFULLY = "Deleted successfully";
	public static final String FETCHED_SUCCESSFULLY = "Fetched successfully";
	public final String PAYLOAD_REQUIRED = "Payload required";
	public static final String ID_NOT_FOUND = "Resource not found";
	public final String UNDER_REVIEW = "Under review ";
	public final String STORAGE_NOT_WRITABLE = "Storage is not writable";
	public final String EVIDENCE_NOT_PRESENT = "Evidence not present with record";
	public final String RESOURCE_NOT_FOUND = "Resource not found";
	public final String MISSING_FIELD = "Missing field or parameter";
	public final String CANT_DELETE = "Not allowed to delete";
	public final String SUCCESS = "Success";
	public final String FAIL = "Fail";
	public final String VALID_TOKEN = "Valid Token";
	public final String INVALID_TOKEN = "Invalid token";
	public final String EXPIRED_TOKEN = "Token expired";
	public final String BAD_REQUEST = "Bad request";
	public final String SETTING_NOT_FOUND = "No record found with this setting";
	public final String DUPLICATE = "Duplicate data";
	public final String ID_REQUIRED = "id required";
	public final String USER_ID_REQUIRED = "UserId mandatory";
	public final String START_DATE_REQUIRED = "startDate required";
	public final String END_DATE_REQUIRED = "endDate required";

	public static final String NET_ERROR = "Network error occurred";
	public static final String TIMEOUT = "Request timed out";
	public static final String CONNECTION_FAILED = "Connection failed";
	public static final String INVALID_FORMAT = "Invalid format";
	public static final String INVALID_REPORT_TYPE = "Invalid report type";
	public static final String LICENSE_NOT_FOUND = "License not found";
	public static final String REDIS_ERROR = "Redis error occurred";
	public static final String ACCOUNT_DISABLED = "Account is disabled";
	public static final String ACCOUNT_LOCKED = "Account is locked";
	public static final String VAHAN_NO_RESPONSE = "Vahan API did not respond";
	public static final String SAVED_SUCCESSFULLY = "saved successfully";
	public final String BAD_CREDENTIALS = "Bad credentials";
	public final String INTERNAL_SERVER_ERROR = "Internal server error";
}
