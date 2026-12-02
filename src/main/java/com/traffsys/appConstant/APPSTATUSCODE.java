package com.traffsys.appConstant;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum APPSTATUSCODE {
	SUCCESS(1), FAIL(0), ERROR(-1), EXPIRED_TOKEN(-2), BAD_REQUEST(3), UNAUTHORIZED(4);

	public final int label;
}
