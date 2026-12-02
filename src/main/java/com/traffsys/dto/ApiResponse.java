package com.traffsys.dto;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.traffsys.util.AppMsg;
import com.traffsys.appConstant.APPSTATUSCODE;
import com.traffsys.util.AppMsg;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;

@Accessors(chain = true)
@Builder
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(value = Include.NON_NULL, content = Include.NON_EMPTY)
public class ApiResponse implements Serializable {

	private static final long serialVersionUID = -6434240400869803194L;

	@Builder.Default
	private int status = APPSTATUSCODE.SUCCESS.label;
	@Builder.Default
	private String message = AppMsg.SUCCESS;
	private Object data;
	private Object error;

	private Integer currentPage;
	private Integer totalPage;
	private Long totalRecords;
	private Boolean last;
	private Map<Integer, Long> activityCount;
	//private CameraCountProj cameraStatus;
	private LocalDateTime timestamp;
	private String requestId;
	
	public String toJsonString() {
		return "{\"status\":"+status+",\"message\":\""+message+",\"timestamp\":\""+timestamp+"\"}";
	}
}
