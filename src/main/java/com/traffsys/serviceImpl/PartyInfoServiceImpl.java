package com.traffsys.serviceImpl;

import org.springframework.stereotype.Service;

import com.traffsys.dto.ApiResponse;
import com.traffsys.dto.PartyInfoDto;
import com.traffsys.entity.PartyInfo;
import com.traffsys.repository.PartyInfoRepository;
import com.traffsys.util.MapperUtil;
import com.traffys.service.PartyInfoService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class PartyInfoServiceImpl implements PartyInfoService {
	
	private final PartyInfoRepository partyInfoRepo;
	private final MapperUtil mapper;
	
	@Override
	public ApiResponse addPartyInfo(PartyInfoDto dto) {
		log.info("Adding party info: {}", dto);
         PartyInfo partyInfo = mapper.mapObject(dto, PartyInfo.class);
         partyInfoRepo.save(partyInfo);
        return ApiResponse.builder().status(200).message("Party info added successfully").data(partyInfo).build();
	}

}
