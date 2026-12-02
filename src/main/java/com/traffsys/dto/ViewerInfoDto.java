package com.traffsys.dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ViewerInfoDto {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer viewer_id;

	private String viewer_name;

	private Long viewer_contact_no;

	private String viewer_address;

}
