package com.traffsys.security;

import org.jspecify.annotations.NonNull;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.oauth2.jwt.Jwt;

import lombok.extern.slf4j.Slf4j;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static java.util.stream.Collectors.toSet;



@Slf4j
public class KeycloakJwtAuthenticationConverter implements Converter<Jwt, AbstractAuthenticationToken> {

	@Override
	public AbstractAuthenticationToken convert(@NonNull Jwt source) {
		return new JwtAuthenticationToken(source,
				Stream.concat(new JwtGrantedAuthoritiesConverter().convert(source).stream(),
						extractResourceRoles(source).stream()).collect(toSet()));
	}

	@SuppressWarnings("unchecked")
	private Collection<? extends GrantedAuthority> extractResourceRoles(Jwt jwt) {
		var resourceAccess = new HashMap<>(jwt.getClaim("resource_access"));
		Map<String, List<String>> eternal = null;
		if (resourceAccess.containsKey("tars")) {
			eternal = (Map<String, List<String>>) resourceAccess.get("tars-vpn");
		} else {
			eternal = (Map<String, List<String>>) resourceAccess.get("tars");
		}

	
		var roles = eternal.get("roles");
		if (roles == null) {
            log.warn("Roles not found for the key 'roles' in 'eternal'.");
            return List.of(); // return empty list if roles are not present
        }
		log.info("Roles:{}", roles);
		var grantedRoles = roles.stream().map(role -> new SimpleGrantedAuthority("ROLE_" + role)).collect(toSet());
		log.info("Granted Roles :{}", grantedRoles);
		return grantedRoles;
	}

}
