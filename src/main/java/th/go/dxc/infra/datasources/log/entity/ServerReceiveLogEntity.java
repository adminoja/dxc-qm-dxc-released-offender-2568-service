package th.go.dxc.infra.datasources.log.entity;

import java.time.OffsetDateTime;

import javax.persistence.Column;
import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.Data;

@Entity
@Data
public class ServerReceiveLogEntity {
	@Id	
	@Column(length=16)
	private String spanId;
	@Column(length=32)
	private String traceId;
	@Embedded
	private DxcUserDetailsEntity userDetails;
	private OffsetDateTime serverReceiveDateTime;
	@Column(length=2048)
	private String serverReceiveUri;
	@Column(length=255)
	private String serverReceiveFunction;
	@Column(length=2048)
	private String serverReceiveParameters;
	@Column(length=64)
	private String serverReceiveDataSetId;
}
