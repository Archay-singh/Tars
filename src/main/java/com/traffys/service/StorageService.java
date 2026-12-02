package com.traffys.service;
import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.core.io.Resource;
import com.traffsys.appConstant.Action;
import com.traffsys.exception.StorageException;

import jakarta.validation.constraints.NotBlank;

public interface StorageService {

	boolean writeViolationEvidence(final long recordId, final List<String> images, final LocalDateTime eventTimestamp,
			final int gateId) throws IOException;

	boolean writeChallanEvidence(final long violationId, final List<String> imagesNames,
			final LocalDateTime eventTimestamp, final LocalDateTime challanTimestamp, final long challanId,
			final int gateId) throws StorageException;

	Resource readEvidence(final Action evidenceType, final long recordId, final LocalDateTime recordTimestamp,
			final int gateId, final String fileName) throws StorageException;
	byte[] getCompressedImage(final Action evidenceType, final long recordId, final LocalDateTime recordTimestamp,
			final int gateId, final String fileName)
			throws IOException;
	Resource readEvidence(Action type, final String evidencePath) throws StorageException, IOException;

	String readEvidenceAsBase64(Action type, String evidencePath) throws StorageException, IOException;
	
	List<String> readFileList(final Action evidenceType, final long recordId, final LocalDateTime recordTimestamp,
			final int gateId) throws StorageException;
	
	boolean writeBase64File(final String base64resource, final Path targetPath, final String fileName);
	
	boolean deleteFile(final Path targetPath, final String fileName) throws IOException;
	
	List<String> getBase64Evidence(final Action evidenceType, List<@NotBlank String> evidenceList) throws StorageException, IOException;
}
