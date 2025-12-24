package th.go.dxc.infra.datasources.log.entity;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Embeddable
@Data
public class DxcUserDetailsEntity {
	private String principalName;
	private String clientId;
	private String username;	
	private String userNin;
	private String userOrganizationId;
	private String userId;
	private String userGroupId;	
	private String userGivenName;
	private String userFamilyName;
	private String userIpAddress;

}
