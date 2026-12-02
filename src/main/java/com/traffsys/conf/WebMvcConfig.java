package com.traffsys.conf;

import java.util.concurrent.Executor;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.web.accept.SemanticApiVersionParser;

import org.springframework.web.servlet.config.annotation.ApiVersionConfigurer;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

	@Override
	public void configureApiVersioning(ApiVersionConfigurer configurer) {
		//WebMvcConfigurer.super.configureApiVersioning(configurer);
		configurer.addSupportedVersions("1").usePathSegment(0).setVersionParser(new SemanticApiVersionParser());
	}

	class ApiVersionParser extends SemanticApiVersionParser {

		@Override
		public Version parseVersion(String version) {
			System.err.println("version = "+version);
			if (version.startsWith("v"))
				version = version.substring(1);
			return super.parseVersion(version);
		}

	}
	

	    public void addResourceHandlers(ResourceHandlerRegistry registry) {
	        // Map the '/Blacklist' URL to the directory on your filesystem
	        registry.addResourceHandler("/Blacklist/**")
	                .addResourceLocations("file:///ETMCS-DIR/Web-Dir/Blacklist/");
	    }
	    
	    
	    @Bean
	    public Executor mvcTaskExecutor() {
	        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
	        executor.setCorePoolSize(10);      
	        executor.setMaxPoolSize(50);
	        executor.setQueueCapacity(100);
	        executor.setThreadNamePrefix("mvc-async-");
	        executor.initialize();
	        return executor;
	    }
}
