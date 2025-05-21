package th.go.dxc.app.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import th.go.dxc.app.model.ReleasedOffender2568;
import th.go.dxc.app.model.ReleasedOffender2568Filter;

public interface ReleasedOffender2568Service {

	public Page<ReleasedOffender2568> findAll(ReleasedOffender2568Filter filter, Pageable pageable);

}
