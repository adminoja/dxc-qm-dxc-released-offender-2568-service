package th.go.dxc.infra.datasources.log.repository;

import org.springframework.data.repository.PagingAndSortingRepository;

import th.go.dxc.infra.datasources.log.entity.ClientSentLogEntity;

public interface ClientSentLogRepository extends PagingAndSortingRepository<ClientSentLogEntity, String> {

}
