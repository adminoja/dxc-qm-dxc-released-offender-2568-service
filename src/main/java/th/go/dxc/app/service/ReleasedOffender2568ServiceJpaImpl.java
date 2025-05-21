package th.go.dxc.app.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import lombok.extern.slf4j.Slf4j;
import ma.glasnost.orika.MapperFacade;
import th.go.dxc.app.model.ReleasedOffender2568;
import th.go.dxc.app.model.ReleasedOffender2568Filter;
import th.go.dxc.app.util.ReleasedOffender2568ServiceJpaImplMapper;
import th.go.dxc.infra.datasources.qm.entity.ReleasedOffender2568Entity;
import th.go.dxc.infra.datasources.qm.entity.ReleasedOffender2568EntityFilter;
import th.go.dxc.infra.datasources.qm.repository.ReleasedOffender2568Repository;
import th.go.dxc.share.commons.util.ObjectMapperService;

@Slf4j
public class ReleasedOffender2568ServiceJpaImpl implements ReleasedOffender2568Service {
	private final ObjectMapperService mapperService;
	private final ReleasedOffender2568Repository repository;
	private final ReleasedOffender2568ServiceJpaImplMapper mapper;
	
	public ReleasedOffender2568ServiceJpaImpl(ObjectMapperService mapperService, ReleasedOffender2568ServiceJpaImplMapper mapper
			,ReleasedOffender2568Repository repository) {
		super();
		this.mapperService = mapperService;
		this.mapper = mapper;
		this.repository = repository;
	}

	@Override
	public Page<ReleasedOffender2568> findAll(ReleasedOffender2568Filter filter, Pageable pageable) {
		Page<ReleasedOffender2568> resultPage = null;
//		List<Object> resultList = new ArrayList<Object>();
////		List<ReleasedOffender2568> modelList = null;
//		
//		Pageable entityPageable = null;
//		Example<ReleasedOffender2568Entity> example = mapper.mapExample(filter, ReleasedOffender2568Entity.class, true);
//		Page<ReleasedOffender2568Entity> entityPage = repository.findAll(example,entityPageable);
//		
////		ReleasedOffender2568Entity entity = repository.findAll(filter);
////		log.info("Entity = " + entity);
//		
//		ReleasedOffender2568EntityFilter entityFilter = mapper.mapEntityFilter(filter);
////		List<ReleasedOffender2568Entity> entityList = repository.findByFilterNative(entity);
////		modelList = mapper.mapModelList(entityList);
////		resultList.add(null);
//		
////		Pageable entityPageable = mapper.mapEntityPageable(pageable);
////		Page<ReleasedOffender2568Entity> entityPage = repository.findByFilterNative(entityFilter, entityPageable);
////		Page<ReleasedOffender2568> modelPage = mapper.mapModelPage(entityPage);
//		
////		resultPage = mapperService.mapSortedAndSlicedPage(modelList, pageable, ReleasedOffender2568.class);
//		log.info("เลขบัตร = " + filter.getCitizenCardNumber());
//		ReleasedOffender2568Entity entity = repository.findByCitizenCardNumber(filter.getCitizenCardNumber());
//		log.info("entity ข้อมูล = " + entity);
		
		
		log.info("repository = {}", repository);
		ReleasedOffender2568EntityFilter entityFilter = mapper.mapEntityFilter(filter);
		log.info("filter = {}", entityFilter);

		Pageable entityPageable = mapper.mapEntityPageable(pageable);
		Page<ReleasedOffender2568Entity> entityPage = repository.findByFilterNative(entityFilter, entityPageable);
		log.info("entityPage = " + entityPage);
		resultPage = mapper.mapModelPage(entityPage);
		 log.debug("resultPage 5555 = " + resultPage);
		return resultPage;
	}
}
