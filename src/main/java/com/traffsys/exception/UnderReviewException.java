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
public class UnderReviewException extends Exception {

	private static final long serialVersionUID = -2978806377367864589L;

	@Builder.Default()
	private String message = AppMsg.UNDER_REVIEW;
	private Exception ex;
	
	public UnderReviewException(String message) {
		super(message);
		this.message = message;
	}
	
}
