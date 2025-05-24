package th.go.dxc.infra.datasources.log.repository;

import org.springframework.data.repository.PagingAndSortingRepository;

import th.go.dxc.infra.datasources.log.entity.ServerReceiveLogEntity;

public interface ServerReceiveLogRepository extends PagingAndSortingRepository<ServerReceiveLogEntity, String> {

}
