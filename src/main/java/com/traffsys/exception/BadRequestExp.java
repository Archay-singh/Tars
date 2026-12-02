package com.traffsys.exception;

import com.traffsys.util.AppMsg;

public class BadRequestExp extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public BadRequestExp() {
		super(AppMsg.BAD_REQUEST);
	}

	public BadRequestExp(String msg) {
		super(msg);
	}
}
