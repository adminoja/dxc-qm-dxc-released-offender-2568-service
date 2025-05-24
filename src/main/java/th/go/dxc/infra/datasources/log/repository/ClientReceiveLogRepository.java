package th.go.dxc.infra.datasources.log.repository;

import org.springframework.data.repository.PagingAndSortingRepository;

import th.go.dxc.infra.datasources.log.entity.ClientReceiveLogEntity;

public interface ClientReceiveLogRepository extends PagingAndSortingRepository<ClientReceiveLogEntity, String> {

}
