package th.go.dxc.infra.datasources.log.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import th.go.dxc.infra.datasources.log.entity.ClientSentLogEntity;

public interface ClientSentLogRepository extends JpaRepository<ClientSentLogEntity, String> {

}
