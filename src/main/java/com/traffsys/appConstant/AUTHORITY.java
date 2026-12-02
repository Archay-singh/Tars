package com.traffsys.appConstant;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum AUTHORITY {

	ADMIN("role_admin"), 
	SUPERADMIN("role_superadmin"),
	OPERATOR("role_operator"),
	USER("role_user"),
	THIRD_PARTY("role_api");
	
	public final String label;
	
}