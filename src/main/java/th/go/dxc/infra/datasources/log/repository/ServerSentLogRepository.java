package th.go.dxc.infra.datasources.log.repository;

import org.springframework.data.repository.PagingAndSortingRepository;

import th.go.dxc.infra.datasources.log.entity.ServerSentLogEntity;

public interface ServerSentLogRepository extends PagingAndSortingRepository<ServerSentLogEntity, String> {

}
