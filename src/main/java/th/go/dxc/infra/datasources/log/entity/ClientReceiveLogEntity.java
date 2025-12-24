package th.go.dxc.infra.datasources.log.entity;

import java.time.OffsetDateTime;

import org.springframework.http.HttpStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class ClientReceiveLogEntity {
	@Id	
	@Column(length=16)
	private String spanId;
	@Column(length=32)
	private String traceId;
	private OffsetDateTime clientReceiveDateTime;
	@Enumerated(EnumType.STRING)
	private HttpStatus clientReceiveStatus;
	private Integer clientReceiveDataSize;
	@Column(length=10000)
	private String clientReceiveComment;
}
