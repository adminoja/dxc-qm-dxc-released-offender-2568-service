package th.go.dxc.infra.datasources.qm.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.repository.query.QueryByExampleExecutor;

import th.go.dxc.infra.datasources.qm.entity.ReleasedOffender2568Entity;
import th.go.dxc.infra.datasources.qm.entity.ReleasedOffender2568EntityFilter;

public interface ReleasedOffender2568Repository extends PagingAndSortingRepository<ReleasedOffender2568Entity, String>, QueryByExampleExecutor<ReleasedOffender2568Entity>
	,JpaSpecificationExecutor<ReleasedOffender2568Entity>{

	@Query(nativeQuery = true,
			countQuery = "SELECT COUNT(*) FROM "+ReleasedOffender2568Entity.ENTITY_TABLE_NAME+ " a "
//				+ "where (:#{#filter.id} is null or a.id = :#{#filter.id})"
//				+ "and (:#{#filter.releaseDate} is null or a.release_date = :#{#filter.releaseDate})"
//				+ "and (:#{#filter.departmentName} is null or a.department_name = :#{#filter.departmentName})"
//				+ "and (:#{#filter.undecidedCaseId} is null or a.undecided_case_id = :#{#filter.undecidedCaseId})"
//				+ "and (:#{#filter.decidedCaseId} is null or a.decided_case_id = :#{#filter.decidedCaseId})"
//				+ "and (:#{#filter.caseName} is null or a.case_name = :#{#filter.caseName})"
//				+ "and (:#{#filter.allegation} is null or a.allegation = :#{#filter.allegation})"
				+ "where (:#{#filter.citizenCardNumber} is null or a.citizen_card_number = :#{#filter.citizenCardNumber})"
				+ "and (:#{#filter.firstName} is null or a.first_name = :#{#filter.firstName})"
				+ "and (:#{#filter.lastName} is null or a.last_name = :#{#filter.lastName})"
//				+ "and (:#{#filter.releaseDetail} is null or a.release_detail = :#{#filter.releaseDetail})"
//				+ "and (:#{#filter.importDate} is null or a.import_date = :#{#filter.importDate})"
//				+ "and (:#{#filter.dataSource} is null or a.data_source = :#{#filter.dataSource})"
			,value = "SELECT * FROM "+ReleasedOffender2568Entity.ENTITY_TABLE_NAME+ " a "
//					+ "where (:#{#filter.id} is null or a.id = :#{#filter.id})"
//					+ "and (:#{#filter.releaseDate} is null or a.release_date = :#{#filter.releaseDate})"
//					+ "and (:#{#filter.departmentName} is null or a.department_name = :#{#filter.departmentName})"
//					+ "and (:#{#filter.undecidedCaseId} is null or a.undecided_case_id = :#{#filter.undecidedCaseId})"
//					+ "and (:#{#filter.decidedCaseId} is null or a.decided_case_id = :#{#filter.decidedCaseId})"
//					+ "and (:#{#filter.caseName} is null or a.case_name = :#{#filter.caseName})"
//					+ "and (:#{#filter.allegation} is null or a.allegation = :#{#filter.allegation})"
					+ "where (:#{#filter.citizenCardNumber} is null or a.citizen_card_number = :#{#filter.citizenCardNumber})"
					+ "and (:#{#filter.firstName} is null or a.first_name = :#{#filter.firstName})"
					+ "and (:#{#filter.lastName} is null or a.last_name = :#{#filter.lastName})"
//					+ "and (:#{#filter.releaseDetail} is null or a.release_detail = :#{#filter.releaseDetail})"
//					+ "and (:#{#filter.importDate} is null or a.import_date = :#{#filter.importDate})"
//					+ "and (:#{#filter.dataSource} is null or a.data_source = :#{#filter.dataSource})"
			)
	public Page<ReleasedOffender2568Entity> findByFilterNative(ReleasedOffender2568EntityFilter filter, Pageable pageable);
//	
////	
//	@Query(value = "SELECT u FROM ReleasedOffender2568Entity u WHERE u.citizenCardNumber = ?1")
//	public List<ReleasedOffender2568Entity> findByCitizenCardNumber(String citizenCardNumber);
//	
////	@Query(value = "SELECT * FROM released_new WHERE citizen_card_number = ?1", nativeQuery = true)
////	public ReleasedOffender2568Entity findByCitizenCardNumber2(String citizenCardNumber);
//
//	@Query(value = "SELECT u FROM ReleasedOffender2568Entity u WHERE u.firstName = ?1")
//	public List<ReleasedOffender2568Entity> findByFirstName(String firstName);
//	
////	
////	@Query("SELECT COUNT(u) FROM ReleasedOffender2568Entity u WHERE u.citizenCardNumber = :citizenCardNumber")
////	Long countByCitizenCardNumber(@Param("citizenCardNumber") String citizenCardNumber);
//
//	@Query(value = "SELECT * FROM released_new WHERE citizen_card_number = ?1", nativeQuery = true)
//	List<Map<String, Object>> testRawQuery(String citizenCardNumber);

	@Query(value = "SELECT u FROM ReleasedOffender2568Entity u where u.id = ?1")
	public List<ReleasedOffender2568Entity> findById(Long id);

	@Query(value = "SELECT * FROM released_new WHERE id = ?1", nativeQuery = true)
	List<Map<String, Object>> testQuery(Long id);

}
