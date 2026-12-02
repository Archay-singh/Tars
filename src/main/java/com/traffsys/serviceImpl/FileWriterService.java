package com.traffsys.serviceImpl;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.Base64;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.Executor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import com.traffsys.exception.StorageException;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class FileWriterService {

	private final Executor imgVirtualThreadTaskExecutor;

    public FileWriterService(@Qualifier("mediaVirtualThreadExecutor") Executor imgVirtualThreadTaskExecutor) {
        this.imgVirtualThreadTaskExecutor = imgVirtualThreadTaskExecutor;
    }
    
	//@Async
	public CompletableFuture<String> copyFileAsync(Path source, Path target) throws StorageException {
		return CompletableFuture.supplyAsync(() -> {
			try {
				Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);
				log.debug("Thread: " + Thread.currentThread());
				log.debug("[WRITE-EVIDENCE-CHALLAN]: [COPIED] from {} to {} ", source, target);
				return "SUCCESS";
			} catch (Exception e) {
				log.error("[WRITE-EVIDENCE-CHALLAN]: Copy failed for Source: [{}] -> Target: [{}]", source, target, e);
				throw new CompletionException(new StorageException("[WRITE-EVIDENCE-CHALLAN]: Failed to create target directory " + target, e));
			}
		}, imgVirtualThreadTaskExecutor);
	}

	@Async
	public CompletableFuture<String> storeFileAsync(final Path targetDir, final String base64Image) throws StorageException {
		return CompletableFuture.supplyAsync(() -> {
	        try {
	        	final byte[] imageBytes = Base64.getDecoder().decode(base64Image);
	            Files.write(targetDir, imageBytes, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
	            return "SUCCESS";
	        } catch (IOException e) {
	            throw new CompletionException(new StorageException("Error writing image", e));
	        }
	    }, imgVirtualThreadTaskExecutor);
	}
}
