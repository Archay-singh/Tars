package com.traffsys.conf;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@Configuration
public class ThreadpoolConfig {

	@Bean(name = "mediaVirtualThreadExecutor")
	Executor mediaWriterExecutor() {
		return Executors.newVirtualThreadPerTaskExecutor();
	}

}
