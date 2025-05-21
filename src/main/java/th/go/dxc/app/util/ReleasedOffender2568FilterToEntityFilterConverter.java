package th.go.dxc.app.util;

import org.mapstruct.Mapper;
import org.springframework.core.convert.converter.Converter;

import th.go.dxc.app.model.ReleasedOffender2568Filter;
import th.go.dxc.infra.datasources.qm.entity.ReleasedOffender2568EntityFilter;

@Mapper
public interface ReleasedOffender2568FilterToEntityFilterConverter extends Converter<ReleasedOffender2568Filter,ReleasedOffender2568EntityFilter> {
	public ReleasedOffender2568EntityFilter convert(ReleasedOffender2568Filter source);
}
