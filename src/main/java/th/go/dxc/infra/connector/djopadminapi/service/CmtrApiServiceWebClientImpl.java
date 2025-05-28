package th.go.dxc.infra.connector.djopadminapi.service;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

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
import th.go.dxc.infra.connector.djopadminapi.model.request.RequestSoapEnvelope;
import th.go.dxc.infra.connector.djopadminapi.model.request.RequesterDetails;
import th.go.dxc.infra.connector.djopadminapi.model.response.CaseDetailResponse;
import th.go.dxc.infra.connector.djopadminapi.model.response.JuvenileDetailResponse;
import th.go.dxc.infra.connector.djopadminapi.util.CmtrApiServiceMapper;
import th.go.dxc.infra.datasources.log.entity.ClientReceiveLogEntity;
import th.go.dxc.infra.datasources.log.entity.ClientSentLogEntity;
import th.go.dxc.infra.datasources.log.repository.ClientReceiveLogRepository;
import th.go.dxc.infra.datasources.log.repository.ClientSentLogRepository;
import th.go.dxc.share.exception.BadGatewayException;

@Slf4j
public class CmtrApiServiceWebClientImpl implements CmtrApiService {
	private final static String CMTR_API_URL_JUVENILE_DETAIL = "/cmtr-api/api/getJuvenileDetail/";
	private final static String CMTR_API_URL_CASE_DETAIL = "/cmtr-api/api/getCaseDetail/";
	private final WebClient webClient;
	private final CmtrApiServiceMapper mapper;
	private final String serviceUrl;
	private final ClientSentLogRepository clientSentLogRepository;
	private ClientReceiveLogRepository clientReceiveLogRepository;

	@Autowired
	public CmtrApiServiceWebClientImpl(WebClient.Builder webClientBuilder, CmtrApiServiceMapper mapper,
			DjopAdminApiConfigurationProperties properties, ClientSentLogRepository clientSentLogRepository,
			ClientReceiveLogRepository clientReceiveLogRepository) {
		super();
		this.mapper = mapper;
		this.clientSentLogRepository = clientSentLogRepository;
		this.clientReceiveLogRepository = clientReceiveLogRepository;
		this.serviceUrl = properties.getBaseUrl() + CMTR_API_URL_JUVENILE_DETAIL;
		HttpClient httpClient = HttpClient.create().wiretap("reactor.netty.http.client.HttpClient", LogLevel.DEBUG,
				AdvancedByteBufFormat.TEXTUAL);
		this.webClient = webClientBuilder.baseUrl(properties.getBaseUrl())
				.defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
				.defaultHeader(HttpHeaders.AUTHORIZATION, properties.getAuthorization())
				.clientConnector(new ReactorClientHttpConnector(httpClient)).build();
	}

	private String safelyMapXml(RequestSoapEnvelope request) throws BadGatewayException {
		try {
			return mapper.mapSoapXml(request);
		} catch (JsonProcessingException e) {
			throw new BadGatewayException("XML mapping failed: " + e.getMessage());
		}
	}

	@Override
	public JuvenileDetailResponse[] findJuvenileDetail(RequesterDetails requesterDetails) {
		String requestXml = null;
		try {
			requestXml = safelyMapXml(mapper.mapGetJuvenileRequest(requesterDetails.getIdCardNo()));
		} catch (BadGatewayException e) {
			log.error("XML mapping failed", e);
		}

		String dataSetId = "djop-juvenile-offender-new";
		String functionName = "getJuvenileDetail";
		String paramepers = "idCardNo=" + requesterDetails.getIdCardNo();
		logClientSent(dataSetId, functionName, paramepers, serviceUrl);

//		AtomicReference<HttpStatus> status = new AtomicReference<>(HttpStatus.OK);
//		AtomicReference<String> errorComment = new AtomicReference<>(null);
		
//		HttpStatus status = HttpStatus.OK;
//		String comment = null;

		JuvenileDetailResponse[] juvenileDetailResponse = null;
		juvenileDetailResponse = webClient.get().uri(CMTR_API_URL_JUVENILE_DETAIL + requesterDetails.getIdCardNo())
				.retrieve()
//				.onStatus(HttpStatus::isError,
//						clientResponse -> clientResponse.bodyToMono(String.class)
//								.flatMap(errorResponseBody -> Mono.error(
//										new ResponseStatusException(clientResponse.statusCode(), errorResponseBody))))
//				.bodyToMono(JuvenileDetailResponse[].class).doOnError(ResponseStatusException.class, error -> {
//					log.debug("error = {}", error.getReason());
//					logClientReceive(error.getReason(), 0, error.getStatus());
//				}).doOnError(Exception.class, error -> {
//					log.debug("error = {}", error.getMessage());
//					logClientReceive(error.getMessage(), 0, HttpStatus.OK);
//				}).onErrorResume(e -> Mono.just(new JuvenileDetailResponse[0]))

//				.onStatus(HttpStatus::isError,
//						clientResponse -> clientResponse.bodyToMono(String.class).flatMap(errorBody -> {
////	            	status.set(HttpStatus.OK);
////	                errorComment.set(errorBody);
//							return Mono.error(new ResponseStatusException(clientResponse.statusCode(), errorBody));
//						}))
//				.bodyToMono(JuvenileDetailResponse[].class).onErrorResume(e -> {
//					if (e instanceof ResponseStatusException) {
//						errorComment.set(((ResponseStatusException) e).getReason());
//						status.set(((ResponseStatusException) e).getStatus());
//						log.warn("Error from juvenile API: {}", ((ResponseStatusException) e).getReason());
//					} else {
//						errorComment.set(e.getMessage());
//						status.set(HttpStatus.OK);
//						log.warn("Unexpected error: {}", e.getMessage());
//					}
//					return Mono.just(new JuvenileDetailResponse[0]);
//				})

				.onStatus(HttpStatus::isError,
						clientResponse -> clientResponse.bodyToMono(String.class)
								.flatMap(errorResponseBody -> Mono.error(
										new ResponseStatusException(clientResponse.statusCode(), errorResponseBody))))
				.bodyToMono(JuvenileDetailResponse[].class)
				// Log กรณี ResponseStatusException
				.doOnError(ResponseStatusException.class, error -> {
					log.debug("error = {}", error.getReason());
					logClientReceive(error.getReason(), 0, error.getStatus());
				})
				// Log ทุกกรณี error อื่น
				.doOnError(Exception.class, error -> {
					log.debug("error = {}", error.getMessage());
					logClientReceive(error.getMessage(), 0, HttpStatus.OK);
				})
				.block();

		
//		try {
//		    juvenileDetailResponse = webClient.get()
//		        .uri(CMTR_API_URL_JUVENILE_DETAIL + requesterDetails.getIdCardNo())
//		        .retrieve()
//		        .onStatus(HttpStatus::isError, clientResponse ->
//		            clientResponse.bodyToMono(String.class).flatMap(errorBody -> {
//		            	status.set(clientResponse.statusCode());
//		                errorComment.set(errorBody);
//		                return Mono.error(new ResponseStatusException(status.get(), errorBody));
//		            }))
//		        .bodyToMono(JuvenileDetailResponse[].class)
//		        .block();
//		} catch (ResponseStatusException e) {
////		    status = e.getStatus();
////		    comment = e.getReason();
//			log.error("Status = {}", e.getStatus());
//			logClientReceive(e.getReason(), 0, e.getStatus());
////		    juvenileDetailResponse = new JuvenileDetailResponse[0];
//		} catch (Exception e) {
////		    status = HttpStatus.INTERNAL_SERVER_ERROR;
////		    comment = e.getMessage();
//			log.error("Message = {}", e.getMessage());
//		    logClientReceive(e.getMessage(), 0, HttpStatus.OK);
////		    juvenileDetailResponse = new JuvenileDetailResponse[0];
//		}
		
		
//		log.info("juvenileDetailResponse = {}", Arrays.toString(juvenileDetailResponse));

//		if (juvenileDetailResponse != null && juvenileDetailResponse.length > 0) {
			String comment = (requestXml != null && requestXml.length() > 100 ? requestXml.substring(0, 100) + "..."
					: requestXml);
			Integer size = (juvenileDetailResponse != null ? juvenileDetailResponse.length : 0);
//		String comment = (size > 0)
//				? (requestXml != null && requestXml.length() > 100 ? requestXml.substring(0, 100) + "..." : requestXml)
//				: errorComment.get();
			logClientReceive(comment, size, HttpStatus.OK);
//		}
		return juvenileDetailResponse;
	}

	@Override
	public CaseDetailResponse[] findCaseDetail(RequesterDetails requesterDetails) {
//		cmstJuvenileRef = "209614";
		CaseDetailResponse[] caseDetailResponse = webClient.get()
				.uri(CMTR_API_URL_CASE_DETAIL + requesterDetails.getCmstJuvenileRef()).retrieve()
				.onStatus(HttpStatus::is4xxClientError, response -> {
					if (response.statusCode() == HttpStatus.NOT_FOUND) {
						log.warn("Case detail not found for id {}", requesterDetails.getCmstJuvenileRef());
					}
					return Mono.error(new RuntimeException("Client error: " + response.statusCode()));
				}).bodyToMono(CaseDetailResponse[].class).onErrorResume(WebClientResponseException.class, e -> {
					log.error("Error calling case detail API: {}", e.getMessage());
					return Mono.just(new CaseDetailResponse[0]); // คืน array ว่าง
				}).block();

		return caseDetailResponse;
	}

	private void logClientSent(String dataSetId, String functionName, String parameters, String uri) {
		if (clientSentLogRepository != null) {
			ClientSentLogEntity entity = mapper.mapClientSentLogEntity(dataSetId, functionName, parameters, uri);
			if (log.isDebugEnabled()) { // ตรวจสอบว่า ระดับ log "DEBUG" ถูกเปิดใช้งานอยู่หรือไม่
				log.debug("ClientSentLogEntity = " + entity);
			}
//			log.info("ClientSentLogEntity = {}",entity);
			clientSentLogRepository.save(entity); // sava
		} else {
			log.warn("clientSentLogRepository not initialize skip saving logClientSent");
		}
	}

	private void logClientReceive(String comment, Integer dataSize, HttpStatus status) {
		if (clientReceiveLogRepository != null) {
			ClientReceiveLogEntity entity = mapper.mapClientReceiveLogEntity(comment, dataSize, status);
			log.debug("ClientReceiveLogEntity = " + entity);
//			log.info("ClientReceiveLogEntity = {}",entity);
			clientReceiveLogRepository.save(entity);
		} else {
			log.warn("clientReceiveLogRepository not initialized skip saving logClientReceive");
		}
	}
}