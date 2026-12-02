package com.traffsys.serviceImpl;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import com.traffsys.appConstant.Action;
import com.traffsys.component.ImageCompressor;
import com.traffsys.conf.AppProperty;
import com.traffsys.exception.StorageException;
import com.traffys.service.StorageService;

import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class StorageServiceImpl implements StorageService {
	/**
	 * ENPLATE DIRECTORY :
	 * ../ETMCS-DIR/Web-Dir/Enplate/YEAR/MONTH/DAY/CHALLAN_ID/1.jpg ENPLATE
	 * DIRECTORY :
	 * ../ETMCS-DIR/Web-Dir/Blacklist/YEAR/MONTH/DAY/HOUR/GATE_ID/VIOLATION_ID/1.jpg
	 **/
	private final FileWriterService fileWriterService;
	private final AppProperty appProperty;
	private final ImageCompressor imageCompressor;

	@Override
	public Resource readEvidence(final Action evidenceType, final long recordId, final LocalDateTime recordTimestamp,
			final int gateId, final String fileName) throws StorageException {
		final Path evidencePath = (evidenceType == Action.enplate)
				? getEvidencePath(recordId, recordTimestamp, gateId)
				: getBlacklistPath(recordId, recordTimestamp);
		final Path evidenceImg = evidencePath.resolve(fileName);
		 log.debug("[READ-EVIDENCE] Absolute path: {}", evidenceImg.toAbsolutePath());
		try {
			return new UrlResource(evidenceImg.toUri());
		} catch (MalformedURLException e) {
			log.error("[READ-EVIDENCE]: Error reading file bytes from path: {}", evidencePath, e);
			throw new StorageException("[READ-EVIDENCE]: Error reading file bytes from path: " + evidencePath, e);
		}

	}

	@Override
	public byte[] getCompressedImage(final Action evidenceType, final long recordId,
			final LocalDateTime recordTimestamp, final int gateId, final String fileName) throws IOException {
		Resource resourceImage = readEvidence(evidenceType, recordId, recordTimestamp, gateId, fileName);
		if (resourceImage == null)
			return new byte[0];
		try (InputStream is = resourceImage.getInputStream()) {
			byte[] original = is.readAllBytes();
			byte[] compressed = imageCompressor.compress(original);
			return compressed;
		} catch (Exception e) {
			return new byte[0];
		}
	}

	@Override
	public Resource readEvidence(Action type, final String evidencePath) throws StorageException, IOException {
	    // Determine the base path based on the action type (enplate or blacklist)
	    Path basePath = (type == Action.enplate) ? appProperty.getPathEvidence() : appProperty.getPathEvidenceBlacklist();
         	     log.debug("[READ-EVIDENCE] Base path: {}", basePath.toAbsolutePath());
	    // Resolve the full image path based on the base path
	    Path imagePath = basePath.resolve(evidencePath).normalize();

	    // Log the final image path for debugging purposes
	    log.debug("Final image path: {}", imagePath);

	    // Check if the image path exists and is inside the correct base directory
	    if (!imagePath.startsWith(basePath) || !Files.exists(imagePath)) {
	        log.warn("[READ-EVIDENCE]: Resource not found: {} [{}]", evidencePath, imagePath);
	        throw new StorageException("[READ-EVIDENCE]: Resource not found: " + evidencePath);
	    }

	    // Return the image as a resource
	    Resource resource = new InputStreamResource(Files.newInputStream(imagePath, StandardOpenOption.READ));
	    return resource;
	}

	@Override
	public String readEvidenceAsBase64(Action type, String evidencePath) throws StorageException, IOException {

		Path imagePath = appProperty.getPathEvidence().resolve(evidencePath).normalize();

		if (!imagePath.startsWith(appProperty.getPathEvidence()) || !Files.exists(imagePath)) {
			throw new StorageException("[READ-EVIDENCE]: Resource not found: " + evidencePath);
		}

		// Stream-based Base64 encoding (memory efficient)
		try (InputStream is = Files.newInputStream(imagePath, StandardOpenOption.READ);
				ByteArrayOutputStream bos = new ByteArrayOutputStream();
				OutputStream base64Out = Base64.getEncoder().wrap(bos)) {

			byte[] buffer = new byte[8192]; // 8 KB buffer
			int bytesRead;

			while ((bytesRead = is.read(buffer)) != -1) {
				base64Out.write(buffer, 0, bytesRead);
			}

			base64Out.flush();
			return bos.toString(StandardCharsets.UTF_8);
		}
	}

	@Override
	public List<String> readFileList(final Action evidenceType, final long recordId,
			final LocalDateTime recordTimestamp, final int gateId) throws StorageException {
		final Path evidencePath = (evidenceType == Action.enplate)
				? getEvidencePath(recordId, recordTimestamp, gateId)
				: getBlacklistPath(recordId, recordTimestamp);
		 log.debug("[ANPR] Evidence directory: {}", evidencePath.toAbsolutePath());
		try {
			if (Files.exists(evidencePath) && Files.isDirectory(evidencePath)) {
				try (Stream<Path> paths = Files.list(evidencePath)) {
					return paths.map(Path::toAbsolutePath)
							.map(appProperty.getPathEvidence().toAbsolutePath()::relativize).map(Path::toString)
							.map(s -> s.replace(File.separatorChar, '/')).toList();
				}
			} else {
				log.warn("[READ-EVIDENCE]: Evidence path does not exist or is not a directory: {}", evidencePath);
				throw new StorageException("Evidence not found");
			}
		} catch (IOException e) {
			throw new StorageException("[READ-EVIDENCE]: Error reading files from path: " + evidencePath, e);
		}
	}

	/** TO WRITE CHALLAN IMAGES **/
	@Override
	public boolean writeChallanEvidence(final long violationId, final List<String> imagesNames,
			final LocalDateTime eventTimestamp, final LocalDateTime challanTimestamp, final long challanId,
			final int gateId) throws StorageException {

		final Path evidencePathTarget = getBlacklistPath(challanId, challanTimestamp);
//		final Path evidencePathSource = getEvidencePath(violationId, eventTimestamp, gateId);
//		log.debug("[CHALLAN] : Copying evidence from {} - to - {}", evidencePathSource.toAbsolutePath(),
//				evidencePathTarget.toAbsolutePath());
		List<CompletableFuture<String>> futures = new ArrayList<>();
		imagesNames.forEach(filename -> {
			// String cleanFilename = Paths.get(filename).getFileName().toString();
			final Path source = appProperty.getPathEvidence().resolve(filename);
			final Path target = evidencePathTarget.resolve(source.getFileName().toString());
			try {
				log.debug("[CHALLAN] : SOURCE: [{}]", source);
				log.debug("[CHALLAN] : TARGET: [{}]", target);
				Files.createDirectories(target.getParent());
				futures.add(fileWriterService.copyFileAsync(source, target));
			} catch (IOException e) {
				log.error("[ERROR]:[WRITE-EVIDENCE-ANPR]: {}", e.getMessage(), e);
			}
		});
		CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();
		log.debug("[WRITE-EVIDENCE-ANPR]: All evidence files copied for ANPR-id {}", challanId);
		return true;
	}

	/** TO WRITE VIOLATION IMAGES **/
	@Override
	public boolean writeViolationEvidence(final long recordId, final List<String> images,
			final LocalDateTime eventTimestamp, final int gateId) throws IOException {
		final Path evidencePath = Files.createDirectories(getEvidencePath(recordId, eventTimestamp, gateId));
		log.debug("[WRITE-EVIDENCE-ANPR]: Saving evidence to {}", evidencePath.toAbsolutePath());
		List<CompletableFuture<String>> futures = new ArrayList<>();
		images.forEach(base64Image -> {
			final int index = images.indexOf(base64Image) + 1; // 1-based index
			final Path target = evidencePath.resolve(index + ".jpg");
			futures.add(fileWriterService.storeFileAsync(target, base64Image));
		});
		CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();
		log.debug("[WRITE-EVIDENCE-ANPR]: All evidence files saved for ANPR-id {}", recordId);
		return true;
	}

	private Path getEvidencePath(final long recordId, final LocalDateTime eventTimestamp, final int gateId) {
		final String year = String.valueOf(eventTimestamp.getYear());
		final String month = eventTimestamp.getMonth().toString().toUpperCase();
		final String day = String.format("%02d", eventTimestamp.getDayOfMonth());
		final String hour = String.format("%02d", eventTimestamp.getHour());
		return appProperty.getPathEvidence()
				.resolve(Paths.get(year, month, day, hour, String.valueOf(gateId), String.valueOf(recordId)));
	}

	private Path getBlacklistPath(final long recordId, final LocalDateTime entryTimestamp) {
		final String year = String.valueOf(entryTimestamp.getYear());
		final String month = entryTimestamp.getMonth().toString().toUpperCase();
		//final String day = String.format("%02d", entryTimestamp.getDayOfMonth());
	
		return appProperty.getPathEvidenceBlacklist().resolve(Paths.get(year, month,String.valueOf(recordId)));
		
	}

	@Override
	public boolean writeBase64File(final String base64Resource, final Path targetPath, final String fileName) {
		if (base64Resource == null || base64Resource.isBlank()) {
			throw new StorageException("Base64 data cannot be null or empty");
		}
		String cleanedBase64 = base64Resource.contains(",") ? base64Resource.substring(base64Resource.indexOf(",") + 1)
				: base64Resource;
		byte[] decodedBytes;
		try {
			decodedBytes = Base64.getDecoder().decode(cleanedBase64);
		} catch (IllegalArgumentException ex) {
			throw new StorageException("Invalid Base64 content");
		}
		// Create directory if not exists
		Path directoryPath = targetPath.toAbsolutePath().normalize();
		Path filePath = null;
		try {
			Files.createDirectories(directoryPath);
			filePath = directoryPath.resolve(fileName);
			Files.write(filePath, decodedBytes, StandardOpenOption.CREATE_NEW);
			return true;
		} catch (IOException e) {
			log.error("[STORAGE-ERROR] error while writing file to {}", filePath, e);
			throw new StorageException("[STORAGE-ERROR] error while writing file");
		}
	}

	@Override
	public boolean deleteFile(final Path targetPath, final String fileName) throws IOException {
		Path filePath = targetPath.resolve(fileName);
		return Files.deleteIfExists(filePath);
	}

	@Override
	public List<String> getBase64Evidence(final Action evidenceType, List<@NotBlank String> evidenceList) throws StorageException, IOException {
		List<String> base64Evidences = new ArrayList<>();
		for(String evidencePath : evidenceList) {
			base64Evidences.add(this.readEvidenceAsBase64(evidenceType, evidencePath));
		}
		return base64Evidences;
	}

}
