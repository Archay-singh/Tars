package com.traffsys.security;

import java.io.IOException;

import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import com.traffsys.appConstant.APPSTATUSCODE;
import com.traffsys.dto.ApiResponse;
import com.traffsys.util.AppMsg;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.json.JsonMapper;

@Slf4j
@RequiredArgsConstructor
@Component
public class AppAuthenticationEntryPoint implements AuthenticationEntryPoint {

	private final JsonMapper mapper;

	@Override
	public void commence(HttpServletRequest request, HttpServletResponse response,
			AuthenticationException authException) throws IOException, ServletException {
		log.warn("Authentication Error : {} : {}", request.getRequestURI(), authException.getMessage());
		log.error("Authentication Error", authException);
		// response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Unauthorized: " +
		// authException.getMessage());
		response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		response.setContentType("application/json");
		mapper.writeValue(response.getWriter(), ApiResponse.builder().message(AppMsg.INVALID_TOKEN)
				.status(APPSTATUSCODE.FAIL.label).error("Unauthorized").build());
	}
}
