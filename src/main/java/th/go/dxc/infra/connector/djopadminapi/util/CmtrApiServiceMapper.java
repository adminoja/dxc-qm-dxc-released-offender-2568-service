package th.go.dxc.infra.connector.djopadminapi.util;

import java.time.Instant;
import java.time.OffsetDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.ClientResponse;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.fasterxml.jackson.datatype.jdk8.Jdk8Module;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.module.paramnames.ParameterNamesModule;

import brave.Span;
import brave.Tracer;
import lombok.extern.slf4j.Slf4j;
import ma.glasnost.orika.MapperFacade;
import reactor.core.publisher.Mono;
import th.go.dxc.infra.connector.djopadminapi.config.DjopAdminApiConfigurationProperties;
import th.go.dxc.infra.connector.djopadminapi.model.request.Arg0;
import th.go.dxc.infra.connector.djopadminapi.model.request.GetJuvenileRequest;
import th.go.dxc.infra.connector.djopadminapi.model.request.RequestSoapEnvelope;
import th.go.dxc.infra.connector.djopadminapi.model.request.SoapBody;
import th.go.dxc.infra.connector.djopadminapi.model.response.JuvenileDetailResponse;
import th.go.dxc.infra.datasources.log.entity.ClientReceiveLogEntity;
import th.go.dxc.infra.datasources.log.entity.ClientSentLogEntity;
import th.go.dxc.infra.datasources.log.entity.DxcUserDetailsEntity;
//import th.go.dxc.share.exception.ClientException;
//import th.go.dxc.share.exception.ServerException;
import th.go.dxc.share.security.model.DxcUserDetails;
import th.go.dxc.share.security.service.SecurityService;

@Component
@Slf4j
public class CmtrApiServiceMapper {
	private final DjopAdminApiConfigurationProperties properties;
	private final Tracer tracer;
	private final MapperFacade mapper;
	private final SecurityService securityService;
	private final XmlMapper xmlMapper;
	
	@Autowired
	public CmtrApiServiceMapper(DjopAdminApiConfigurationProperties properties, Tracer tracer, MapperFacade mapper, SecurityService securityService) {
		super();
		this.properties = properties;
		this.tracer = tracer;
		this.mapper = mapper;
		this.securityService = securityService;
		this.xmlMapper = XmlMapper.builder().addModule(new ParameterNamesModule()).addModule(new Jdk8Module())
				.addModule(new JavaTimeModule()).build();
	}

//	public Mono<ClientException> mapClientException(ClientResponse response) {
//		return response.bodyToMono(JuvenileDetailResponse.class).map(body -> mapClientException(body));
//	}
//
//	public ClientException mapClientException(JuvenileDetailResponse response) {
//		ClientException exception = new ClientException("Unknown");
//		String errorMessage = "Unknown";
//		if (response != null) {
////			ResponseHeader header = response.getResponseHeader();
////			if(header!=null)
////			{
////				String code = header.getResponseCode();
////				String message = header.getResponseMessage();
////				if("400".equals(code))
////				{
////					exception = new BadRequestException(message);
////				}else
////				{
////					errorMessage = mapErrorMessage(code,message);
////					exception = new ClientException(errorMessage);
////				}
////			}
//		}
//		return exception;
//	}
//
//	public Mono<ServerException> mapServerException(ClientResponse response) {
//		return response.bodyToMono(ErrorDto.class).map(body -> mapServerException(body));
//	}
//
//	public ServerException mapServerException(ErrorDto errorDto) {
//		ServerException exception = new ServerException("Unknown");
//		String errorMessage = "unknown";
//		if (errorDto != null) {
//			Integer code = errorDto.getStatus();
//			String message = errorDto.getMessage();
//			errorMessage = mapErrorMessage(code, message, errorDto.getPath(), errorDto.getException());
//			exception = new ServerException(errorMessage);
//		}
//		return exception;
//	}
//
//	public String mapErrorMessage(Object... objects) {
//		final String DELIMITER = " : ";
//		StringBuffer errorMessageBuffer = new StringBuffer();
//		if (objects == null || objects.length <= 0) {
//			errorMessageBuffer.append("Unknown");
//		} else {
//			errorMessageBuffer.append(objects[0]);
//			for (int i = 1; i < objects.length; i++) {
//				Object object = objects[i];
//				if (object != null) {
//					errorMessageBuffer.append(DELIMITER).append(object.toString());
//				}
//			}
//		}
//		return errorMessageBuffer.toString();
//	}
//	
	////////////////////
	public <T> String mapSoapXml(Object envelope) throws JsonProcessingException {
		String xml = null;
		xml = xmlMapper.writeValueAsString(envelope);
		return xml;
	}
	
//	public JuvenileDetailResponse[] mapGetJuvenileDetailResponse(String xml) throws JsonMappingException, JsonProcessingException {
//		JuvenileDetailResponse[] envelope = null;
//		envelope = xmlMapper.readValue(xml, JuvenileDetailResponse[].class);
//		return envelope;
//	}
//	
//	public GetJuvenileOffenderInfoByIdCardNoRequest mapGetJuvenileOffenderInfoByIdCardNoRequest(String idCardNo) {
//		GetJuvenileOffenderInfoByIdCardNoRequest request = new GetJuvenileOffenderInfoByIdCardNoRequest();
//		request.setBody(new GetJuvenileOffenderInfoByIdCardNoRequestBody(new DjopGetJuvenileOffenderInfoByIdCardNo(
//				new GetJuvenileOffenderInfoByIdCardNoInput((new Arg0(idCardNo))))));
//		return request;
//	}
	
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
				entity.setSpanId(span.context().spanIdString());
				entity.setTraceId(span.context().traceIdString());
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
				entity.setUserDetails(mapper.map(userDetails, DxcUserDetailsEntity.class));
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
				entity.setSpanId(span.context().spanIdString());
				entity.setTraceId(span.context().traceIdString());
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