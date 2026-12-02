package com.traffsys.security.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import com.traffsys.controller.IpWhitelistController;
import com.traffsys.security.RouteValidator;
import com.traffys.service.LicenseService;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Component
@RequiredArgsConstructor
public class IpWhitelistFilter extends OncePerRequestFilter {

	private final IpWhitelistController whitelistController;
	private final LicenseService licenseService;
	private List<String> whitelistIPs = null;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		System.out.println("Filter Executed");
		
		boolean excluded = RouteValidator.EXCLUDED_LICENSE_CHECK.stream().anyMatch(request.getRequestURI()::contains);
		    log.info("=================================");
		    boolean valid = licenseService.checkLicense();

		    log.info("URI : {}", request.getRequestURI());
		    log.info("Excluded : {}", excluded);
		    log.info("License Valid : {}", valid);
		    log.info("License Error : {}", licenseService.licErrorCode());
		    if (!excluded && !licenseService.isLicenseValid()) {
			    
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.setContentType("application/json");
            response.getWriter().write("""
					{
					  "status": 0,
					  "message": "%s"
					}
					""".formatted(licenseService.licErrorCode()));
            return;
        }
		String remoteIp = request.getRemoteAddr();
		// log.info("Request from [{}] at [{}]", remoteIp,LocalDateTime.now());

		final List<String> whitelistIPs = whitelistController.findAllIpsInternal();
		log.debug("Allowed IP : {}", whitelistIPs);
		remoteIp = ("0:0:0:0:0:0:0:1".equals(remoteIp) || "::1".equals(remoteIp)) ? "127.0.0.1" : remoteIp;

		if (!(whitelistIPs.contains("*") || whitelistIPs.contains(remoteIp))) {
			response.setStatus(HttpServletResponse.SC_FORBIDDEN);
			response.setContentType("application/json");
			response.getWriter().write("""
					{
					  "status": 403,
					  "error": "FORBIDDEN",
					  "message": "IP not whitelisted: %s"
					}
					""".formatted(remoteIp));
			return; // STOP filter chain
		}
		requestTracer(remoteIp, request, response, filterChain);
//		if(request.getRequestURI().contains("vio/violations")) {
//			filterChain.doFilter(request, response);
//		} else {
//			requestTracer(remoteIp, request, response, filterChain);
//		}

	}

	private void requestTracer(String remoteIp, HttpServletRequest request, HttpServletResponse response,
			FilterChain filterChain) {
		long startTime = System.currentTimeMillis();

		ContentCachingRequestWrapper cachingRequest = new ContentCachingRequestWrapper(request, 1); // 1 
		ContentCachingResponseWrapper cachingResponse = new ContentCachingResponseWrapper(response);

		try {
			filterChain.doFilter(cachingRequest, cachingResponse);
		} catch (IOException e) {
			log.error("[REQUEST-TRACER] {}", e.getMessage());
		} catch (ServletException e) {
			log.error("[REQUEST-TRACER] {}", e.getMessage());
		} finally {
			
			long duration = System.currentTimeMillis() - startTime;

			String requestBody = new String(cachingRequest.getContentAsByteArray(), StandardCharsets.UTF_8);
			log.trace("________________________________________");
			log.trace("\n=== [REQUEST [{}] : ID: {}] \n{} {} ===\nBody: {}\n", remoteIp,
					request.getRequestId(), request.getMethod(), request.getRequestURI(), requestBody);

			String contentType = cachingResponse.getContentType();

			if (contentType != null && contentType.toLowerCase().contains("application/json")) {

				String responseBody = new String(cachingResponse.getContentAsByteArray(), StandardCharsets.UTF_8);

				log.trace("\n=== [RESPONSE [{}] : ID: {}] {} {} ({} ms) ===\nStatus: {}\nBody: {}\n", remoteIp,
						request.getRequestId(), request.getMethod(), request.getRequestURI(), duration,
						response.getStatus(), responseBody);
			} else {
				log.trace(
						"\n=== [RESPONSE [{}] : ID: {}] {} {} ({} ms) ===\nStatus: {}\nBody: <skipped - contentType={}> \n",
						remoteIp, request.getRequestId(), request.getMethod(), request.getRequestURI(), duration,
						response.getStatus(), contentType);
			}

			log.trace("________________________________________");

			try {
				cachingResponse.copyBodyToResponse();
			} catch (IOException e) {
				log.error("[REQUEST-TRACER]", e);
			}
		}
	}

	public List<String> getHeaders(HttpServletRequest request) {
		return Collections.list(request.getHeaderNames()).stream().map(h -> h + ":" + request.getHeader(h))
				.collect(Collectors.toList());
	}
}
