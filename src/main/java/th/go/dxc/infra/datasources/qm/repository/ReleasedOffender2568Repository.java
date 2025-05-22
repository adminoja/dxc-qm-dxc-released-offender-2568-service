package th.go.dxc.infra.datasources.qm.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.QueryByExampleExecutor;

import th.go.dxc.infra.datasources.qm.entity.ReleasedOffender2568Entity;
import th.go.dxc.infra.datasources.qm.entity.ReleasedOffender2568EntityFilter;

public interface ReleasedOffender2568Repository extends PagingAndSortingRepository<ReleasedOffender2568Entity, String>, QueryByExampleExecutor<ReleasedOffender2568Entity>
	,JpaSpecificationExecutor<ReleasedOffender2568Entity>{

	@Query(nativeQuery = true,
			countQuery = "SELECT COUNT(*) FROM "+ReleasedOffender2568Entity.ENTITY_TABLE_NAME+ " a "
				+ "where (:#{#filter.citizenCardNumber} is null or a.citizen_card_number = :#{#filter.citizenCardNumber})"
				+ "and (:#{#filter.firstName} is null or a.first_name = :#{#filter.firstName})"
				+ "and (:#{#filter.lastName} is null or a.last_name = :#{#filter.lastName})"
			,value = "SELECT * FROM "+ReleasedOffender2568Entity.ENTITY_TABLE_NAME+ " a "
					+ "where (:#{#filter.citizenCardNumber} is null or a.citizen_card_number = :#{#filter.citizenCardNumber})"
					+ "and (:#{#filter.firstName} is null or a.first_name = :#{#filter.firstName})"
					+ "and (:#{#filter.lastName} is null or a.last_name = :#{#filter.lastName})"
			)
	public Page<ReleasedOffender2568Entity> findByFilterNative(ReleasedOffender2568EntityFilter filter, Pageable pageable);

}
