package com.traffsys.conf;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;

import reactor.netty.http.client.HttpClient;
import reactor.netty.resources.ConnectionProvider;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import javax.net.ssl.SSLException;

import io.netty.channel.ChannelOption;
import io.netty.handler.ssl.SslContext;
import io.netty.handler.ssl.SslContextBuilder;
import io.netty.handler.ssl.util.InsecureTrustManagerFactory;
import io.netty.handler.timeout.ReadTimeoutHandler;
import io.netty.handler.timeout.WriteTimeoutHandler;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@Slf4j
@Configuration
public class WebClientConfig {

	@Bean
	WebClient.Builder webClientBuilder() {
		ExchangeStrategies strategies = ExchangeStrategies.builder()
	            .codecs(configurer ->
	                    configurer.defaultCodecs()
	                            .maxInMemorySize(10 * 1024 * 1024) // 10 MB
	            )
	            .build();
		return WebClient.builder().clientConnector(new ReactorClientHttpConnector(nettyHttpClient()))
				.exchangeStrategies(strategies)
				.defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE).filter(logRequest())
				.filter(logResponse());
	}

	@Bean
	HttpClient nettyHttpClient() {
		return HttpClient.create(connectionProvider()).secure(ssl -> ssl.sslContext(nettySslContext()))
				.option(ChannelOption.CONNECT_TIMEOUT_MILLIS, 10_000)
				.responseTimeout(Duration.ofSeconds(15))
				.doOnConnected(conn -> conn.addHandlerLast(new ReadTimeoutHandler(15, TimeUnit.SECONDS))
						.addHandlerLast(new WriteTimeoutHandler(15, TimeUnit.SECONDS)));
	}

	@Bean
	ConnectionProvider connectionProvider() {
		return ConnectionProvider.builder("netty-pool").maxConnections(200).pendingAcquireMaxCount(500)
				.pendingAcquireTimeout(Duration.ofSeconds(30)).maxIdleTime(Duration.ofSeconds(15))
				.maxLifeTime(Duration.ofMinutes(1)).evictInBackground(Duration.ofSeconds(15)).build();
	}

	private SslContext nettySslContext() {
		try {
			return SslContextBuilder.forClient().trustManager(InsecureTrustManagerFactory.INSTANCE)
					.protocols("TLSv1.2", "TLSv1.3").build();
		} catch (SSLException e) {
			throw new IllegalStateException("Failed to create Netty SSL context", e);
		}
	}

	@SuppressWarnings("unused")
	private HttpClient allowUntrustedCertHttpClient() {
		return HttpClient.create().secure(sslContextSpec -> {
			try {
				sslContextSpec.sslContext(
						SslContextBuilder.forClient().trustManager(InsecureTrustManagerFactory.INSTANCE).build());
			} catch (SSLException e) {
				log.error("Failed to create HTTP client with insecure SSL: {}", e.getMessage());
			}
		});
	}

	// logging filters for debugging
	private ExchangeFilterFunction logRequest() {
		return ExchangeFilterFunction.ofRequestProcessor(clientRequest -> {
			log.debug("[API-CALL] [Outside] Request: [Method] {} [URL] {}", clientRequest.method(), clientRequest.url());
			return Mono.just(clientRequest);
		});
	}

	private ExchangeFilterFunction logResponse() {
		return ExchangeFilterFunction.ofResponseProcessor(clientResponse -> {
			log.debug("[API-RESPONSE] Response: [HTTP-STAUS] {} ", clientResponse.statusCode());
			return Mono.just(clientResponse);
		});
	}

}
