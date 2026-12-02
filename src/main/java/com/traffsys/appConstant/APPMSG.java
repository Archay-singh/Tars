package com.traffsys.appConstant;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum APPMSG {

	SUCCESS("SUCCESS"), 
	FAIL("FAIL"), 
	RESOURCE_NOT_FOUND("Resource not found"),
	INTERNAL_SERVER_ERROR("Internal server error"), 
	BAD_REQUEST("Bad request"), 
	ID_REQUIRED("Id Required"),
	USER_NOT_FOUND("User not found"), 
	INVALID_OTP("Invalid otp!"),
	VALID_OTP("Valid otp"),
	EXPIRED_OTP("Expired otp"), 
	OTP_SENT("Otp sent to your mail id"), 
	CANT_DELETE_ROLE("Role already assigned to user"), 
	CANT_DELETE_SETTING("Not allowed to delete this setting"), 
	REMOVE_USER_ROLE("First remove role from user"),
	PASSWORD_CHANGED("Password changed successfully");

	public final String label;
}
