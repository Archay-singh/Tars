package com.traffsys.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.traffsys.util.AppMsg;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.ToString;

@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(content = Include.NON_NULL)
public class VahanException extends RuntimeException {

	private static final long serialVersionUID = 9154630413925556776L;

	@Builder.Default()
	private String message = AppMsg.VAHAN_NO_RESPONSE;
	private Exception ex;

	public VahanException(String message) {
		super(message);
		this.message = message;
	}
}
