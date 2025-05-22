package th.go.dxc.infra.connector.djopadminapi.model.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class RequesterDetails {
	private String idCardNo;
	private String cmstJuvenileRef;
}
