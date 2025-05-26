package th.go.dxc.infra.connector.djopadminapi.model.request;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SoapBody {
	@JacksonXmlProperty(localName = "djop:getJuvenileOffenderInfoByIdCardNo")
	private GetJuvenileRequest getJuvenileOffenderInfoByIdCardNo;
}
