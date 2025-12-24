package th.go.dxc.share.util.mapstruct;

import java.util.Collections;
import java.util.List;

import org.mapstruct.Mapper;

import th.go.dxc.app.model.CaseDetail;
import th.go.dxc.app.model.JuvenileDetail;
import th.go.dxc.infra.connector.djopadminapi.model.response.CaseDetailResponse;
import th.go.dxc.infra.connector.djopadminapi.model.response.JuvenileDetailResponse;
import th.go.dxc.infra.datasources.log.entity.DxcUserDetailsEntity;
import th.go.dxc.share.security.model.DxcUserDetails;

@Mapper(componentModel = "spring")
public interface MapperFacade {
    DxcUserDetailsEntity toDxcUserDetailsEntity(DxcUserDetails dxcUserDetails);

    List<JuvenileDetail> toJuvenileDetailList(JuvenileDetailResponse[] juvenileDetailResponses);

    default List<JuvenileDetail> toJuvenileDetailListNullSafe(JuvenileDetailResponse[] source) {
        if (source == null || source.length == 0)
            return Collections.emptyList();
        return toJuvenileDetailList(source);
    }

    List<CaseDetail> toCaseDetailList(CaseDetailResponse[] caseDetailResponses);

    default List<CaseDetail> toCaseDetailListNullSafe(CaseDetailResponse[] source) {
        if (source == null || source.length == 0)
            return Collections.emptyList();
        return toCaseDetailList(source);
    }
}
