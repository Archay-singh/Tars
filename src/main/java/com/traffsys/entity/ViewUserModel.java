package com.traffsys.entity;

import java.io.Serializable;

public class ViewUserModel implements Serializable {

	private static final long serialVersionUID = 1L;
	private Integer status;
	private String message;
	private Object myObjectList;

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public Object getMyObjectList() {
		return myObjectList;
	}

	public void setMyObjectList(Object myObjectList) {
		this.myObjectList = myObjectList;
	}

}
