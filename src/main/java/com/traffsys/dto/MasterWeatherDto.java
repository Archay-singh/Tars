package com.traffsys.dto;


import jakarta.persistence.Id;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MasterWeatherDto {

	@Id
	private Integer id;

	private String weatherType;

	private String description;

	private String color;

}
