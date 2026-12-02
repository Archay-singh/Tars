package com.traffsys.controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.traffsys.dto.ApiResponse;
import com.traffsys.dto.PartyInfoDto;
import com.traffys.service.PartyInfoService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Validated
@RestController
@RequestMapping(path = "{version}/partyInfo")
public class PartyInforController {
	
	private final PartyInfoService partyInfoService;
	
	public ApiResponse addPartyInfo(PartyInfoDto dto) {
		return partyInfoService.addPartyInfo(dto);
	}

}
