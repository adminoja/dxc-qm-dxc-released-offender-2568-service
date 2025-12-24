package th.go.dxc.infra.connector.djopadminapi.util;

import java.time.Instant;
import java.time.OffsetDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.fasterxml.jackson.datatype.jdk8.Jdk8Module;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.module.paramnames.ParameterNamesModule;

import io.micrometer.tracing.Span;
import io.micrometer.tracing.Tracer;
import lombok.extern.slf4j.Slf4j;
import th.go.dxc.infra.connector.djopadminapi.model.request.Arg0;
import th.go.dxc.infra.connector.djopadminapi.model.request.GetJuvenileRequest;
import th.go.dxc.infra.connector.djopadminapi.model.request.RequestSoapEnvelope;
import th.go.dxc.infra.connector.djopadminapi.model.request.SoapBody;
import th.go.dxc.infra.datasources.log.entity.ClientReceiveLogEntity;
import th.go.dxc.infra.datasources.log.entity.ClientSentLogEntity;
import th.go.dxc.infra.datasources.log.entity.DxcUserDetailsEntity;
import th.go.dxc.share.security.model.DxcUserDetails;
import th.go.dxc.share.security.service.SecurityService;
import th.go.dxc.share.util.mapstruct.MapperFacade;

@Component
@Slf4j
public class CmtrApiServiceMapper {
	private final Tracer tracer;
	private final MapperFacade mapper;
	private final SecurityService securityService;
	private final XmlMapper xmlMapper;
	
	@Autowired
	public CmtrApiServiceMapper(Tracer tracer, MapperFacade mapper, SecurityService securityService) {
		super();
		this.tracer = tracer;
		this.mapper = mapper;
		this.securityService = securityService;
		this.xmlMapper = XmlMapper.builder().addModule(new ParameterNamesModule()).addModule(new Jdk8Module())
				.addModule(new JavaTimeModule()).build();
	}

	public <T> String mapSoapXml(Object envelope) throws JsonProcessingException {
		String xml = null;
		xml = xmlMapper.writeValueAsString(envelope);
		return xml;
	}
	
	public RequestSoapEnvelope mapGetJuvenileRequest(String idCardNo) {
		Arg0 arg0 = new Arg0(idCardNo);
		GetJuvenileRequest juvenileRequest = new GetJuvenileRequest(arg0);
		SoapBody soapBody = new SoapBody(juvenileRequest);
		return new RequestSoapEnvelope(soapBody);
	}
	
	public ClientSentLogEntity mapClientSentLogEntity(String dataSetId, String functionName, String parameters, String uri) {
		ClientSentLogEntity entity = new ClientSentLogEntity();
		entity.setClientSentDataSetId(dataSetId);
		entity.setClientSentDateTime(OffsetDateTime.now());
		entity.setClientSentFunction(functionName);
		entity.setClientSentParameters(parameters);
		entity.setClientSentUri(uri);
		
		if (tracer != null) {
			Span span = tracer.currentSpan();
			if (span != null) {
				entity.setSpanId(span.context().spanId());
				entity.setTraceId(span.context().traceId());
			} else {
				log.warn("span not initialized use timestamp for spanid");
				entity.setSpanId(Instant.now().toEpochMilli()+"");
				entity.setTraceId(Instant.now().toEpochMilli()+"");
			}
		} else {
			log.warn("span not initialized use timestamp for spanid");
			entity.setSpanId(Instant.now().toEpochMilli()+"");
			entity.setTraceId(Instant.now().toEpochMilli()+"");
		}
		if (securityService != null) {
			DxcUserDetails userDetails = securityService.getCurrentUser();
			if (userDetails != null) {
				entity.setUserDetails(mapper.toDxcUserDetailsEntity(userDetails));
			}
		}
		return entity;
	}

	public ClientReceiveLogEntity mapClientReceiveLogEntity(String comment, Integer dataSize, HttpStatus status) {
		ClientReceiveLogEntity entity = new ClientReceiveLogEntity();
		entity.setClientReceiveComment(comment);
		entity.setClientReceiveDataSize(dataSize);
		entity.setClientReceiveDateTime(OffsetDateTime.now());
		entity.setClientReceiveStatus(status);
		
		if (tracer != null) {
			Span span = tracer.currentSpan();
			if (span != null) {
				entity.setSpanId(span.context().spanId());
				entity.setTraceId(span.context().traceId());
			}else
			{
				log.warn("span not initialized use timestamp for spanid");
				entity.setSpanId(Instant.now().toEpochMilli()+"");
				entity.setTraceId(Instant.now().toEpochMilli()+"");
			}
		}else {
			log.warn("tracer not initialized use timestamp for spanid");
			entity.setSpanId(Instant.now().toEpochMilli()+"");
			entity.setTraceId(Instant.now().toEpochMilli()+"");
		}
		return entity;
	}

}