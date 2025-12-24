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
import th.go.dxc.app.service.ReleasedOffender2568Service;
import th.go.dxc.app.service.ReleasedOffender2568ServiceJpaImpl;
import th.go.dxc.app.util.ReleasedOffender2568ServiceJpaImplMapper;
import th.go.dxc.infra.connector.djopadminapi.config.DjopAdminApiConfigurationProperties;
import th.go.dxc.infra.connector.djopadminapi.service.CmtrApiService;
import th.go.dxc.infra.connector.djopadminapi.service.CmtrApiServiceWebClientImpl;
import th.go.dxc.infra.connector.djopadminapi.util.CmtrApiServiceMapper;
import th.go.dxc.infra.datasources.log.repository.ClientReceiveLogRepository;
import th.go.dxc.infra.datasources.log.repository.ClientSentLogRepository;
import th.go.dxc.infra.datasources.qm.repository.ReleasedOffender2568Repository;
import th.go.dxc.share.security.service.SecurityService;
import th.go.dxc.share.security.service.SecurityServiceJwtImpl;
import th.go.dxc.share.util.mapstruct.MapperFacade;

@Profile("dev")
@Configuration
@EnableScheduling
@EnableConfigurationProperties
@ConfigurationPropertiesScan(basePackages = { "th.go.dxc" })
@Slf4j
public class DevAppConfig {
	public DevAppConfig() {
		super();
		log.info("Init {}", DevAppConfig.class.getName());
	}

	// @Bean
	// public MapperFactory mapperFactory() {
	// 	return new DefaultMapperFactory.Builder().build();
	// }

	@Bean
	public SecurityService securityService() {
		return new SecurityServiceJwtImpl();
	}

	@Bean
	public ReleasedOffender2568Service releasedOffender2568Service(ReleasedOffender2568ServiceJpaImplMapper mapper,
			ReleasedOffender2568Repository repository, CmtrApiService service, MapperFacade mapperFacade) {
		return new ReleasedOffender2568ServiceJpaImpl(mapper, repository, service, mapperFacade);
	}

	@Bean
	public CmtrApiService cmtrApiService(WebClient.Builder webClientBuilder, CmtrApiServiceMapper mapper,
			DjopAdminApiConfigurationProperties properties, ClientSentLogRepository clientSentLogRepository,
			ClientReceiveLogRepository clientReceiveLogRepository) {
		return new CmtrApiServiceWebClientImpl(webClientBuilder, mapper, properties, clientSentLogRepository,
				clientReceiveLogRepository);
	}

	@Bean
	WebClient.Builder webClientBuilder() {
		HttpClient httpClient = HttpClient.create()
				.responseTimeout(Duration.ofSeconds(30));

		return WebClient.builder()
				.clientConnector(new ReactorClientHttpConnector(httpClient));
	}
}
