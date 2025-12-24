package th.go.dxc.infra.datasources.log.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import th.go.dxc.infra.datasources.log.entity.ClientReceiveLogEntity;

public interface ClientReceiveLogRepository extends JpaRepository<ClientReceiveLogEntity, String> {

}
