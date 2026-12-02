package com.traffsys.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class DeviceLogModel {

	private String username;
	private String status;
	private String ip;
	private String dateTime;
	private String osDetatil;

	
}
