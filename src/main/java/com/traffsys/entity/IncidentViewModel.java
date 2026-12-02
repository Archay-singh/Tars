package com.traffsys.entity;

public class IncidentViewModel {
	private Integer status;
	private String message;
	private Object myObjectList;
	private Integer size;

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

	public Integer getSize() {
		return size;
	}

	public void setSize(Integer size) {
		this.size = size;
	}

}
