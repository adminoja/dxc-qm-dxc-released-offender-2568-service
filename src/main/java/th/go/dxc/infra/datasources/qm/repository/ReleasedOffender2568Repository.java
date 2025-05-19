package th.go.dxc.infra.datasources.qm.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.QueryByExampleExecutor;

import th.go.dxc.infra.datasources.qm.entity.ReleasedOffender2568Entity;

public interface ReleasedOffender2568Repository extends PagingAndSortingRepository<ReleasedOffender2568Entity, String>,
	CrudRepository<ReleasedOffender2568Entity, String>, QueryByExampleExecutor<ReleasedOffender2568Entity> {

}
