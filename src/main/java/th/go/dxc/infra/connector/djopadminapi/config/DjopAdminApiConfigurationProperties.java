package th.go.dxc.infra.connector.djopadminapi.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import lombok.Data;

@ConfigurationProperties(prefix = "infra.connector.djop-admin-api")
@Data
public class DjopAdminApiConfigurationProperties {
	private String ipAddress;
	private String sourceSystem;
	private String baseUrl;
	private String authorization;
}
