package com.traffsys.security;

import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.security.web.util.matcher.RequestMatcher;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;

@Component
public class RouteValidator {

	private final AntPathMatcher pathMatcher = new AntPathMatcher();

	public static final Set<String> openApiEndpoints = Set.of(
			"/mgmt/**",
			"/user/v1/login", 
			"/user/v1/token/refresh_token",
			"/v1/wlist/all_orgn",
			"/v1/app/version",
			"/test/v1/**", 
			"/version",
			"/actuator/**",
			"/v1/enp/**",
			"/v1/docs/**",
            "/api/swagger-ui/**",
            "/api/v1/enp/anpr",
            "/v1/enp/anpr",
            "/api/ui/**",
			"/v1/ui/**", 
			"/swagger-ui/**",
			"/v3/api-docs/**", 
			"/swagger-ui.html", 
			"/webjars/**",
			"/favicon.ico");

	public final Predicate<ServerHttpRequest> isSecured = request -> openApiEndpoints.stream()
			.noneMatch(uri -> pathMatcher.match(uri, request.getURI().getPath()));

	public static RequestMatcher getOpenEndpointsArray() {
		// TODO Auto-generated method stub
		return null;
	}
	
	/** THIRD-PARTY API LIST MUST START FROM pub/**  **/
	public static final Set<String> thirdPartyEndpoints = Set.of("/pub/**");
	
	/** APPLICATION LEVEL CONFIGURATION END-POINTS ONLY ACCESSIBLE FOR SUPERADMIN MUST START FROM conf/** **/
	public static final Set<String> adminEndpoints = Set.of("/conf/**");
	
	/** APPLICATION LEVEL CONFIGURATION END-POINTS ONLY ACCESSIBLE FOR SUPERADMIN MUST START FROM conf/** **/
	public static final Set<String> superAdminEndpoints = Set.of("/conf/**", "/v1/app-prop/**","/v1/wlist/**");

	public static final List<String> EXCLUDED_LICENSE_CHECK = List.of(
            "/actuator/health",
            "/lic/upload",
            "/swagger-ui",
            "/v3/api-docs",
            "/v1/app/version",
            "/v1/vio/violations",
            "/v1/vio/Violations",
            "/v1/wlist/all_orgn",
            "/v1/ui/**",
            "/v1/docs/**",
            "/v1/docs",
            "/v1/ui/api.html"
    );

		
	public final Predicate<ServerHttpRequest> isOpen = request -> openApiEndpoints.stream()
			.noneMatch(uri -> pathMatcher.match(uri, request.getURI().getPath()));
	
	public final Predicate<ServerHttpRequest> isAdmin = request -> thirdPartyEndpoints.stream()
                    .anyMatch(uri -> pathMatcher.match(uri, request.getURI().getPath()));

    public final Predicate<ServerHttpRequest> isSuperAdmin = request -> superAdminEndpoints.stream()
                    .anyMatch(uri -> pathMatcher.match(uri, request.getURI().getPath()));

}
