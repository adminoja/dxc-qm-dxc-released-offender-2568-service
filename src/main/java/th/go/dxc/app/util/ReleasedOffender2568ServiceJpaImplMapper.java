package th.go.dxc.app.util;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

import ma.glasnost.orika.MapperFacade;
import th.go.dxc.app.model.ReleasedOffender2568;
import th.go.dxc.app.model.ReleasedOffender2568Filter;
import th.go.dxc.infra.datasources.qm.entity.ReleasedOffender2568Entity;
import th.go.dxc.infra.datasources.qm.entity.ReleasedOffender2568EntityFilter;
import th.go.dxc.share.commons.util.ObjectMapperService;

@Component
public class ReleasedOffender2568ServiceJpaImplMapper  {
	private final ObjectMapperService mapperService;
	
	public ReleasedOffender2568ServiceJpaImplMapper(ObjectMapperService mapperService) {
		super();
		this.mapperService = mapperService;
	}
	
	public Pageable mapEntityPageable(Pageable modelPageable) {
		return modelPageable;
	}
	
	public Page<ReleasedOffender2568> mapModelPage(Page<ReleasedOffender2568Entity> entityPage) {
		return mapperService.mapPage(entityPage, ReleasedOffender2568.class);
	}
	
	public ReleasedOffender2568EntityFilter mapEntityFilter(ReleasedOffender2568Filter modelFilter) {
		return mapperService.map(modelFilter, ReleasedOffender2568EntityFilter.class);
	}

}
