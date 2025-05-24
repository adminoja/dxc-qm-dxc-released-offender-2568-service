package th.go.dxc.infra.datasources.log.entity;

import java.time.OffsetDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;

import org.springframework.http.HttpStatus;

import lombok.Data;

@Entity
@Data
public class ServerSentLogEntity {
	@Id	
	@Column(length=16)
	private String spanId;
	@Column(length=32)
	private String traceId;
	private OffsetDateTime serverSentDateTime;
	@Enumerated(EnumType.STRING)
	private HttpStatus serverSentStatus;
	private Integer serverSentDataSize;
	@Column(length=10000)
	private String serverSentComment;
}
