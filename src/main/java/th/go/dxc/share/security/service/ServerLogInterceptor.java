package th.go.dxc.share.security.service;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import th.go.dxc.infra.datasources.log.entity.ServerReceiveLogEntity;
import th.go.dxc.infra.datasources.log.entity.ServerSentLogEntity;
import th.go.dxc.infra.datasources.log.repository.ServerReceiveLogRepository;
import th.go.dxc.infra.datasources.log.repository.ServerSentLogRepository;
import th.go.dxc.share.security.util.ServerLogMapper;

@Component
@Slf4j
public class ServerLogInterceptor implements HandlerInterceptor {
	private final ServerLogMapper mapper;
	private final ServerReceiveLogRepository serverReceiveLogRepository;
	private final ServerSentLogRepository serverSentLogRepository;
	
	public ServerLogInterceptor(ServerLogMapper mapper, ServerReceiveLogRepository serverReceiveLogRepository, ServerSentLogRepository serverSentLogRepository) {
		super();
		this.mapper = mapper;
		this.serverReceiveLogRepository = serverReceiveLogRepository;
		this.serverSentLogRepository = serverSentLogRepository;
	}
	
	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
		log.debug("preHandle");
		ServerReceiveLogEntity logEntity = mapper.mapServerReceiveLogEntity(request);
		if (log.isDebugEnabled()) {
			log.debug("Saving ServerReceiveLog={}",logEntity);
		}
//		log.info("Saving ServerReceiveLog={}",logEntity);
		serverReceiveLogRepository.save(logEntity);
		return true;
	}
	
	@Override
	public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler,
			Exception ex) {
		ServerSentLogEntity logEntity = mapper.mapServerSentLogEntity(response);
		log.debug("Saving ServerSentLogEntity={}",logEntity);
//		log.info("Saving ServerSentLogEntity={}",logEntity);
		if(logEntity!=null)serverSentLogRepository.save(logEntity);
	}
}
