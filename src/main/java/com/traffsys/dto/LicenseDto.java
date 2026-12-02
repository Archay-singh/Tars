package com.traffsys.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.traffsys.appConstant.LicenseType;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Builder
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class LicenseDto {

	private String licenseId;

	@JsonFormat(pattern = "yyyy-MM-dd")
	@NotNull(message = "expiryDate is required")
	private LocalDate expiryDate;

	@Enumerated(EnumType.STRING)
	@NotNull(message = "LicenseType is required")
	private LicenseType type;

	@NotNull(message = "license is required")
	@NotBlank(message = "license is mandatory")
	private String license; //BASE64
}
