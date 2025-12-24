package th.go.dxc.infra.datasources.log.entity;

import java.time.OffsetDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ClientSentLogEntity {
	@Id
	@Column(length=16)
	private String spanId;
	@Column(length=32)
	private String traceId;
	@Embedded
	private DxcUserDetailsEntity userDetails;
	private OffsetDateTime clientSentDateTime;
	@Column(length=2048)
	private String clientSentUri;
	@Column(length=255)
	private String clientSentFunction;
	@Column(length=2048)
	private String clientSentParameters;
	@Column(length=64)
	private String clientSentDataSetId;

}
