package com.traffsys.exception;

import org.springframework.http.HttpStatus;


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
public class NetException extends RuntimeException {

	private static final long serialVersionUID = -3415749081571531937L;
	
	@Builder.Default
	private String message = AppMsg.NET_ERROR;
	private Exception ex;
	private HttpStatus status;
	private String error;
	
	public NetException(String message) {
		super(message);
		this.message = message;
	}

	public NetException(String message, HttpStatus status, String error) {
        super(message);
        this.status = status;
        this.error = error;
    }
	
	public NetException() {
		super();
		this.message = AppMsg.NET_ERROR;
	}
}
