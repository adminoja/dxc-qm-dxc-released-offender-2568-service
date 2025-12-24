package th.go.dxc.config;

import java.time.Duration;

import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.web.reactive.function.client.WebClient;

import lombok.extern.slf4j.Slf4j;
import reactor.netty.http.client.HttpClient;

@Profile("sit")
@Configuration
@EnableScheduling
@EnableConfigurationProperties
@ConfigurationPropertiesScan(basePackages = { "th.go.dxc" })
@Slf4j
public class SitAppConfig {
	public SitAppConfig() {
		super();
		log.info("Init {}", this.getClass().getName());
	}

	// @Bean
	// public MapperFactory mapperFactory() {
	// 	return new DefaultMapperFactory.Builder().build();
	// }

	// @Bean
	// public SecurityService securityService() {
	// return new SecurityServiceJwtImpl();
	// }

	@Bean
	WebClient.Builder webClientBuilder() {
		HttpClient httpClient = HttpClient.create()
				.responseTimeout(Duration.ofSeconds(30));

		return WebClient.builder()
				.clientConnector(new ReactorClientHttpConnector(httpClient));
	}

}
