package com.traffsys.security;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer.XXssConfig;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.intercept.AuthorizationFilter;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.firewall.StrictHttpFirewall;
import org.springframework.security.web.header.writers.ReferrerPolicyHeaderWriter.ReferrerPolicy;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.traffsys.appConstant.AUTHORITY;
import com.traffsys.exception.AppAccessDeniedHandler;
import com.traffsys.repository.IpWhiteListRepo;
import com.traffsys.security.filter.IpWhitelistFilter;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;

@Slf4j
@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
@EnableMethodSecurity
public class SecurityConfig {

	private final Environment env;
	private final IpWhiteListRepo ipWhitelistRepo;
	private final IpWhitelistFilter ipWhitelistFilter;
	private final AppAccessDeniedHandler appAccessDeniedHandler;
	private final AppAuthenticationEntryPoint authenticationEntryPoint;

	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		AuthenticationEntryPoint unauthorizedEntryPoint = new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED);

//		AccessDeniedHandler accessDeniedHandler = (request, response, ex) -> {
//			response.setStatus(HttpStatus.FORBIDDEN.value());
//			response.setContentType("application/json");
//			String error = String.format("{\"status\":0,\"message\":\"%s\",\"error\":\"%s\"}", ex.getMessage(),
//					HttpStatus.FORBIDDEN.getReasonPhrase());
//			response.getWriter().write(error);
//		};

		http.csrf(AbstractHttpConfigurer::disable)
			.formLogin(AbstractHttpConfigurer::disable)
			.httpBasic(AbstractHttpConfigurer::disable)
			.cors(cors -> cors.configurationSource(corsSource()))
			.sessionManagement(smc -> smc.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
			.addFilterBefore(ipWhitelistFilter, AuthorizationFilter.class);

		accessControl(http);

		http.exceptionHandling(
				ex -> ex.authenticationEntryPoint(unauthorizedEntryPoint).accessDeniedHandler(appAccessDeniedHandler))
				.headers(headers -> {
					headers.contentSecurityPolicy(csp -> csp.policyDirectives(
							"default-src 'self'; script-src 'self'; media-src 'self'; style-src 'self'; img-src 'self' data:;"))
							.xssProtection(XXssConfig::disable)
							.cacheControl(Customizer.withDefaults())
							.referrerPolicy(ref -> ref.policy(ReferrerPolicy.NO_REFERRER))
							.frameOptions(HeadersConfigurer.FrameOptionsConfig::deny)
							.httpStrictTransportSecurity(hsts -> hsts.includeSubDomains(true).preload(true)
									.maxAgeInSeconds(Duration.ofDays(365).toSeconds()));
					if (isHttpsEnabled()) {
						headers.httpStrictTransportSecurity(
								hsts -> hsts.includeSubDomains(true).maxAgeInSeconds(Duration.ofDays(365).toSeconds()) // 1 year
						);
					}
				});

		return http.build();
	}

	@Bean
	CorsConfigurationSource corsSource() {
		final List<String> whitelistIPs = ipWhitelistRepo.findByIp();
		System.out.println("Whitelist IPs: " + whitelistIPs);
		String scheme = isHttpsEnabled() ? "https://" : "http://";

		var corsConfig = new CorsConfiguration();

		if (whitelistIPs == null || whitelistIPs.isEmpty() || whitelistIPs.contains("*")) {
			corsConfig.addAllowedOrigin("*");
			corsConfig.setAllowCredentials(false);
		} else {
			//String port = env.getProperty("server.port", "8082");
			List<String> allowedOrigins = whitelistIPs.stream().map(ip -> scheme + ip).toList();
			corsConfig.setAllowedOriginPatterns(allowedOrigins);
			corsConfig.setAllowCredentials(true);
		}

		corsConfig.setAllowedHeaders(Arrays.asList(HttpHeaders.ORIGIN, HttpHeaders.ACCEPT, HttpHeaders.CONTENT_TYPE,
				HttpHeaders.AUTHORIZATION));
		corsConfig.setAllowedMethods(Arrays.asList(HttpMethod.GET.name(), HttpMethod.POST.name(), HttpMethod.PUT.name(), HttpMethod.DELETE.name(), HttpMethod.OPTIONS.name()));
		var source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**", corsConfig);
		log.debug("____________________________________ CORS Configuration _______________________________________");
		log.debug("");
		log.debug("Allowed Origins  : " + corsConfig.getAllowedOrigins());
		log.debug("Allowed Patterns : " + corsConfig.getAllowedOriginPatterns());
		log.debug("Allowed Headers  : " + corsConfig.getAllowedHeaders());
		log.debug("Allowed Methods  : " + corsConfig.getAllowedMethods());
		log.debug("Credentials      : " + corsConfig.getAllowCredentials());
		log.debug("");
		log.debug("______________________________________________________________________________________________");
		return source;
	}

	@Bean
	StrictHttpFirewall httpFirewall() {
		StrictHttpFirewall firewall = new StrictHttpFirewall();
		firewall.setAllowSemicolon(false);
		firewall.setAllowNull(false);
		firewall.setAllowBackSlash(false);
		firewall.setAllowUrlEncodedDoubleSlash(false);
		return firewall;
	}

	private void accessControl(HttpSecurity http) throws Exception {
		//boolean isDev = Arrays.asList(env.getActiveProfiles()).contains("dev");
		boolean isDevDb = Arrays.asList(env.getActiveProfiles()).contains("dev-db");
		boolean isLocal = Arrays.asList(env.getActiveProfiles()).contains("local");
		boolean isDev= Arrays.asList(env.getActiveProfiles()).contains("dev");
		boolean isLocalMysql = Arrays.asList(env.getActiveProfiles()).contains("local-mysql");
		boolean isProdDb = Arrays.asList(env.getActiveProfiles()).contains("prod-db");
		boolean isUatDb = Arrays.asList(env.getActiveProfiles()).contains("uat-anpr-mssql");
		boolean ismssql = Arrays.asList(env.getActiveProfiles()).contains("local-mssql");
		if (isLocalMysql || isDevDb || isProdDb || isDev || isUatDb ||ismssql ) {
			// Allow everything in dev
			log.warn("Allowing all endpoints!!!");
			http.authorizeHttpRequests(auth -> auth.anyRequest().permitAll());
		} else {
			http.authorizeHttpRequests(auth -> auth
					//CORS preflight
					.requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
					//Public endpoints (NO token, NO role)
					.requestMatchers(RouteValidator.openApiEndpoints.toArray(new String[0])).permitAll()
					//Third-party
					.requestMatchers(RouteValidator.thirdPartyEndpoints.toArray(new String[0]))
					.hasAnyRole(AUTHORITY.SUPERADMIN.label, AUTHORITY.THIRD_PARTY.label)
					//Admin
					.requestMatchers(RouteValidator.adminEndpoints.toArray(new String[0]))
					.hasAnyRole(AUTHORITY.SUPERADMIN.label, AUTHORITY.ADMIN.label)
					//Super admin
					.requestMatchers(RouteValidator.superAdminEndpoints.toArray(new String[0]))
					.hasAnyRole(AUTHORITY.SUPERADMIN.label)
					//Everything else requires authentication
					.anyRequest()
					.hasAnyRole(AUTHORITY.SUPERADMIN.label, AUTHORITY.ADMIN.label, AUTHORITY.OPERATOR.label, AUTHORITY.USER.label))
					.oauth2ResourceServer(auth -> auth
							.jwt(token -> token.jwtAuthenticationConverter(new KeycloakJwtAuthenticationConverter()))
							.authenticationEntryPoint(authenticationEntryPoint));
		}
	}

	private boolean isHttpsEnabled() {
		return env.getProperty("server.ssl.key-store") != null;
	}
}
