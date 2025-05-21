package th.go.dxc.app.util;

import org.mapstruct.Mapper;
import org.springframework.core.convert.converter.Converter;

import th.go.dxc.app.model.ReleasedOffender2568;
import th.go.dxc.infra.datasources.qm.entity.ReleasedOffender2568Entity;

@Mapper
public interface ReleasedOffender2568EntityToModelConverter extends Converter<ReleasedOffender2568Entity, ReleasedOffender2568> {
	public ReleasedOffender2568 convert(ReleasedOffender2568Entity source);
}
