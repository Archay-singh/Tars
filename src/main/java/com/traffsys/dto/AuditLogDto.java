package com.traffsys.dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonFormat.Shape;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@ToString
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AuditLogDto {

	 	private Long id;
		
		private String action; // LOGIN, CREATE_USER, UPDATE_USER
		
		private String message;
		
		private Long recordId;
		 
	    private String ipAddress;

	    private String actionOn;
	    
	    private Integer actionBy;
	    
	    private String actionByUser;

		@JsonFormat(shape = Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
	    private LocalDateTime createdAt;
}
