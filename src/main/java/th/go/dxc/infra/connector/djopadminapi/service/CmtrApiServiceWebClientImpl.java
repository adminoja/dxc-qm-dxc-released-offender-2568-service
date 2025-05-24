package th.go.dxc.infra.connector.djopadminapi.service;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import org.springframework.web.server.ResponseStatusException;

import com.fasterxml.jackson.core.JsonProcessingException;

import io.netty.handler.logging.LogLevel;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;
import reactor.netty.http.client.HttpClient;
import reactor.netty.transport.logging.AdvancedByteBufFormat;
import th.go.dxc.infra.connector.djopadminapi.config.DjopAdminApiConfigurationProperties;
import th.go.dxc.infra.connector.djopadminapi.model.request.RequesterDetails;
import th.go.dxc.infra.connector.djopadminapi.model.response.CaseDetailResponse;
import th.go.dxc.infra.connector.djopadminapi.model.response.JuvenileDetailResponse;
import th.go.dxc.infra.connector.djopadminapi.util.CmtrApiServiceMapper;
import th.go.dxc.infra.datasources.log.entity.ClientSentLogEntity;
import th.go.dxc.infra.datasources.log.repository.ClientSentLogRepository;

@Slf4j
public class CmtrApiServiceWebClientImpl implements CmtrApiService {
	private final static Logger LOGGER = LoggerFactory.getLogger(CmtrApiServiceWebClientImpl.class);
	private final static String CMTR_API_URL_JUVENILE_DETAIL = "/cmtr-api/api/getJuvenileDetail/";
	private final static String CMTR_API_URL_CASE_DETAIL = "/cmtr-api/api/getCaseDetail/";
	private final WebClient webClient;
	private final CmtrApiServiceMapper mapper;
	private final String serviceUrl;
	private final ClientSentLogRepository clientSentLogRepository;
//	private ClientReceiveLogRepository clientReceiveLogRepository;
	
	@Autowired
	public CmtrApiServiceWebClientImpl(WebClient.Builder webClientBuilder
			, CmtrApiServiceMapper mapper
			, DjopAdminApiConfigurationProperties properties
			, ClientSentLogRepository clientSentLogRepository
//			, ClientReceiveLogRepository clientReceiveLogRepository
			) {
		super();
		this.mapper = mapper;
		this.clientSentLogRepository = clientSentLogRepository;
//		this.clientReceiveLogRepository = clientReceiveLogRepository;
		this.serviceUrl = properties.getBaseUrl() + CMTR_API_URL_JUVENILE_DETAIL;
		HttpClient httpClient = HttpClient
				.create()
				.wiretap("reactor.netty.http.client.HttpClient", LogLevel.DEBUG, AdvancedByteBufFormat.TEXTUAL);
		this.webClient = webClientBuilder
				.baseUrl(properties.getBaseUrl())
				.defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
				.defaultHeader(HttpHeaders.AUTHORIZATION, properties.getAuthorization())
				.clientConnector(new ReactorClientHttpConnector(httpClient))
				.build();
	}

	@Override
	public JuvenileDetailResponse[] findJuvenileDetail(RequesterDetails requesterDetails) {
		LOGGER.debug("idCardNo = "+requesterDetails.getIdCardNo());
//		idCardNo = "1479900259020";
//		idCardNo.setIdCardNo("1479900259020");
//		GetJuvenileOffenderInfoByIdCardNoRequest request = mapper.mapGetJuvenileOffenderInfoByIdCardNoRequest(idCardNo);
//		String requestXml = null;
//		try {
//			requestXml = mapper.mapSoapXml(request);
//		} catch (JsonProcessingException e) {
//			try {
//				throw new BadGatewayException(e.getMessage());
//			} catch (BadGatewayException ex) {
//				ex.printStackTrace();
//			}
//		}
		
		
		String dataSetId = "djop-juvenile-offender-new";
		String functionName = "getJuvenileDetail";
		String paramepers = "idCardNo=" + requesterDetails.getIdCardNo();
		logClientSent(dataSetId, functionName, paramepers, serviceUrl);
	
		
		JuvenileDetailResponse[] juvenileDetailResponse = webClient
			.get()
			.uri(CMTR_API_URL_JUVENILE_DETAIL+requesterDetails.getIdCardNo())
			.retrieve()
			//----- check error from class project
//			.onStatus(HttpStatus::is4xxClientError, reponse -> mapper.mapClientException(reponse))
//			.onStatus(HttpStatus::is5xxServerError, reponse -> mapper.mapServerException(reponse))
			
			//----- check error from maven dependencies
			.onStatus(HttpStatus::isError,
					clientResponse -> clientResponse.bodyToMono(String.class)
							.flatMap(errorResponseBody -> Mono.error(
									new ResponseStatusException(clientResponse.statusCode(), errorResponseBody))))
			.bodyToMono(JuvenileDetailResponse[].class)
			.doOnError(ResponseStatusException.class, error -> {
//				logClientReceive(error.getReason(), 0, error.getStatus());
//				try {
//					throw new BadGatewayException(error.getReason());
//				} catch (BadGatewayException e) {
//					e.printStackTrace();
//				}
			})
			.doOnError(Exception.class, error -> {
				log.debug("error = {}", error);
//				logClientReceive(error.getMessage(), 0, HttpStatus.OK);
//				try {
//					throw new BadGatewayException(error.getMessage());
//				} catch (BadGatewayException e) {
//					e.printStackTrace();
//				}
			})
			.block();	
		
//		String comment = (requestXml != null && requestXml.length() > 100 ? requestXml.substring(0, 100) + "..."
//				: requestXml);
//		Integer size = (juvenileDetailResponse != null ? juvenileDetailResponse.length : 0);
//		logClientReceive(comment, size, HttpStatus.OK);
		
//		log.info("juvenileDetailResponse = " + juvenileDetailResponse);
//		findCaseDetail(cmstJuvenileRef);
		return juvenileDetailResponse;
	}
	
	@Override
	public CaseDetailResponse[] findCaseDetail(RequesterDetails requesterDetails) {
		LOGGER.debug("requesterDetails = "+requesterDetails.getCmstJuvenileRef());
//		cmstJuvenileRef = "209614";
		CaseDetailResponse[] caseDetailResponse = webClient
			.get()
			.uri(CMTR_API_URL_CASE_DETAIL+requesterDetails.getCmstJuvenileRef())
			.retrieve()
//			.onStatus(HttpStatus::is4xxClientError, reponse -> mapper.mapClientException(reponse))
//			.onStatus(HttpStatus::is5xxServerError, reponse -> mapper.mapServerException(reponse))
			
			.onStatus(HttpStatus::is4xxClientError, response -> {
		        if (response.statusCode() == HttpStatus.NOT_FOUND) {
		            log.warn("Case detail not found for id {}", requesterDetails.getCmstJuvenileRef());
		        }
		        return Mono.error(new RuntimeException("Client error: " + response.statusCode()));
		    })
			.bodyToMono(CaseDetailResponse[].class)
			.onErrorResume(WebClientResponseException.class, e -> {
		        log.error("Error calling case detail API: {}", e.getMessage());
		        return Mono.just(new CaseDetailResponse[0]); // ✅ คืน array ว่าง
		    })
			.block();
		
		return caseDetailResponse;
	}
	
	private void logClientSent(String dataSetId, String functionName, String parameters, String uri) {
		if (clientSentLogRepository != null) {
			ClientSentLogEntity entity = mapper.mapClientSentLogEntity(dataSetId, functionName, parameters, uri);
//			log.info("ClientSentLogEntity = " + entity);
			clientSentLogRepository.save(entity); // sava
		} else {
			log.warn("clientSentLogRepository not initialize skip saving logClientSent");
		}
	}

//	private void logClientReceive(String comment, Integer dataSize, HttpStatus status) {
//		if (clientReceiveLogRepository != null) {
//			ClientReceiveLogEntity entity = mapper.mapClientReceiveLogEntity(comment, dataSize, status);
////			log.info("ClientReceiveLogEntity = " + entity);
//			clientReceiveLogRepository.save(entity);
//		} else {
//			log.warn("clientReceiveLogRepository not initialized skip saving logClientReceive");
//		}
//	}
}