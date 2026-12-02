package com.traffsys.util;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;

@Component
public class KeycloakUtil {

	public String getUsername(Authentication auth) {
		if (auth instanceof JwtAuthenticationToken token) {
			return token.getToken().getClaimAsString("preferred_username");
		}
		return "SYSTEM";
	}

	public String getUserId(Authentication auth) {
		if (auth instanceof JwtAuthenticationToken token) {
			return token.getToken().getSubject();
		}
		return null;
	}

	public String getBatchId() {
		Jwt jwt = (Jwt) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return jwt.getClaim("batchId");
	}

	public String getUsername() {

	    Authentication auth =
	            SecurityContextHolder.getContext().getAuthentication();

	    if (auth instanceof JwtAuthenticationToken jwtAuth) {
	        return jwtAuth.getToken().getClaimAsString("preferred_username");
	    }

	    return "SYSTEM";
	}

	@SuppressWarnings("unchecked")
	public List<String> getUserClientRoles() {
		Jwt jwt = (Jwt) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		Map<String, Object> resourceAccess = jwt.getClaim("resource_access");

		if (resourceAccess == null) {
			return Collections.emptyList();
		}

		// List of possible client IDs
		List<String> clients = List.of("etmcs-api", "etmcs-web", "etmcs", "etmcs-client", "etmcs-client-prod",
				"etmcs-aab");

		for (String client : clients) {
			if (resourceAccess.containsKey(client)) {
				Map<String, Object> clientData = (Map<String, Object>) resourceAccess.get(client);

				if (clientData != null && clientData.containsKey("roles")) {
					return (List<String>) clientData.get("roles");
				}
			}
		}

		return Collections.emptyList();
	}

	@SuppressWarnings("unchecked")
	public List<String> getUserRealmRoles() {
		Jwt jwt = (Jwt) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		Map<String, Object> realmAccess = jwt.getClaim("realm_access");

		if (realmAccess != null && realmAccess.containsKey("roles")) {
			return (List<String>) realmAccess.get("roles");
		}

		return Collections.emptyList();
	}
}
