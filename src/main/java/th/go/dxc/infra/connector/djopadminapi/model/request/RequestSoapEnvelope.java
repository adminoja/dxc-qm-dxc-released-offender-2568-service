package th.go.dxc.infra.connector.djopadminapi.model.request;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JacksonXmlRootElement(localName = "soap:Envelope")
public class RequestSoapEnvelope {
	@JacksonXmlProperty(isAttribute = true, localName = "xmlns:soap")
	@Setter(AccessLevel.NONE)
	private String soapLocation = "http://www.w3.org/2003/05/soap-envelope";

	@JacksonXmlProperty(isAttribute = true, localName = "xmlns:djop")
	@Setter(AccessLevel.NONE)
	private String djopLocation = "https://admin.djop.go.th";

	@JacksonXmlProperty(localName = "soap:Body")
	private SoapBody body;

	public RequestSoapEnvelope(SoapBody body) {
		this.soapLocation = "http://www.w3.org/2003/05/soap-envelope";
		this.djopLocation = "https://admin.djop.go.th";
		this.body = body;
	}

}
