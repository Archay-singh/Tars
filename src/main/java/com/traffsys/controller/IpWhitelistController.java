package com.traffsys.controller;
import java.util.List;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.traffsys.dto.IpWhitelistDto;
import com.traffsys.entity.IpWhitelist;
import com.traffsys.exception.AppException;
import com.traffsys.exception.ResourceNotFoundException;
import com.traffsys.repository.IpWhiteListRepo;
import com.traffsys.dto.ApiResponse;
import com.traffsys.util.AppMsg;
import com.traffsys.util.MapperUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;



@RequestMapping(path = "{version}/wlist")
@Validated
@RestController
@RequiredArgsConstructor
public class IpWhitelistController {
	private final MapperUtil mapper;
	private final IpWhiteListRepo whitelistRepo;

	
	@PostMapping(path = "allow", version = "1")
	public ApiResponse whitelistIp(@Valid @RequestBody IpWhitelistDto allowWhitelistDto) {
		IpWhitelist allowedOrigin = whitelistRepo.save(mapper.mapObject(allowWhitelistDto, IpWhitelist.class));
		return ApiResponse.builder().data(allowedOrigin).build();
	}

	@Cacheable(value = "security:ip-whitelist", key = "'all'", unless = "#result == null || #result.getStatus() != 1")
	@GetMapping(path = "all_orgn", version = "1")
	public ApiResponse findAll() {
		List<IpWhitelist> allowedIp = whitelistRepo.findAll();
		if (allowedIp == null || allowedIp.isEmpty())
			throw new ResourceNotFoundException();
		return ApiResponse.builder().data(allowedIp).build();
	}

	@PutMapping(path = "upd", version = "1")
	public ApiResponse whitelistIpUpd(@Valid @RequestBody IpWhitelistDto allowWhitelistDto) throws AppException {
		if (allowWhitelistDto.getId() == null || allowWhitelistDto.getId().isEmpty())
			throw new AppException(AppMsg.ID_REQUIRED);
		if (!whitelistRepo.existsById(allowWhitelistDto.getId()))
			throw new ResourceNotFoundException();
		IpWhitelist allowedOrigin = whitelistRepo.save(mapper.mapObject(allowWhitelistDto, IpWhitelist.class));
		return ApiResponse.builder().data(allowedOrigin).build();
	}

	@DeleteMapping(path = "del", version = "1")
	public ApiResponse whitelistIpDelete(@Valid @RequestParam String id) {
		if (id == null)
			throw new ResourceNotFoundException();
		if (!whitelistRepo.existsById(id))
			throw new ResourceNotFoundException();
		whitelistRepo.deleteById(id);
		return ApiResponse.builder().build();
	}
	
	@Cacheable(value = "security:ip-whitelist:internal", key = "'all'", unless = "#result == null || #result.isEmpty()")
	public List<String> findAllIpsInternal() {
		return whitelistRepo.findByIp();
	}
}
