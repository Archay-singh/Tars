package com.traffsys.exception;

import com.traffsys.appConstant.APPMSG;



public class ResourceNotFoundException extends RuntimeException {

	public ResourceNotFoundException() {
		super(APPMSG.RESOURCE_NOT_FOUND.label);
	}
	public ResourceNotFoundException(String msg) {
		super(msg);
	}
}
