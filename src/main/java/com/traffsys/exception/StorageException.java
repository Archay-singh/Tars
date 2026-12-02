package com.traffsys.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.traffsys.util.AppMsg;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.ToString;

@ToString
@Builder
@AllArgsConstructor
@JsonInclude(content = Include.NON_NULL)
public class StorageException extends RuntimeException {

	private static final long serialVersionUID = 4596024474722878016L;

	@Builder.Default
	private String message = AppMsg.RESOURCE_NOT_FOUND;
	private Exception ex;
	
	public StorageException(String message) {
		super(message);
		this.message = message;
	}

	public StorageException() {
		super(AppMsg.RESOURCE_NOT_FOUND);
		this.message = AppMsg.RESOURCE_NOT_FOUND;
	}
}
