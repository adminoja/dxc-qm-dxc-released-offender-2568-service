package th.go.dxc.infra.connector.djopadminapi.service;

import th.go.dxc.infra.connector.djopadminapi.model.request.RequesterDetails;
import th.go.dxc.infra.connector.djopadminapi.model.response.CaseDetailResponse;
import th.go.dxc.infra.connector.djopadminapi.model.response.JuvenileDetailResponse;

public interface CmtrApiService {
	public JuvenileDetailResponse[] findJuvenileDetail(RequesterDetails idCardNo);
	public CaseDetailResponse[] findCaseDetail(RequesterDetails cmstJuvenileRef);
}
