package th.go.dxc.share.security.util;

import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import io.micrometer.tracing.Span;
import io.micrometer.tracing.Tracer;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import th.go.dxc.infra.datasources.log.entity.DxcUserDetailsEntity;
import th.go.dxc.infra.datasources.log.entity.ServerReceiveLogEntity;
import th.go.dxc.infra.datasources.log.entity.ServerSentLogEntity;
import th.go.dxc.share.security.model.DxcUserDetails;
import th.go.dxc.share.security.service.SecurityService;
import th.go.dxc.share.util.mapstruct.MapperFacade;

@Component
public class ServerLogMapper {
	private final MapperFacade mapper;
	private final SecurityService securityService;
	private final Tracer tracer;
	
	public ServerLogMapper(MapperFacade mapper, SecurityService securityService, Tracer tracer) {
		super();
		this.mapper = mapper;
		this.securityService = securityService;
		this.tracer = tracer;
	}
	
	private static final String PARAM_DELIMITER = "&";
	
	private String mapParameterString(Map<String, String[]> parameters) {
		StringBuilder builder = new StringBuilder();
		if (parameters != null) {
			parameters.entrySet().forEach(entry -> buildParameterString(entry, builder));

		}
		return builder.toString();
	}
	
	private void buildParameterString(Entry<String, String[]> entry, StringBuilder builder) {
		String key = entry.getKey();
		String[] values = entry.getValue();
		if (values != null && values.length > 0) {
			for (String value : values) {
				builder.append(key).append("=").append(value).append(PARAM_DELIMITER);
			}
		}
	}
	
	private static final String DATA_SET_PATH_REGEX = "/api/qm/v2/([^\\\\/]*)/([^\\\\/]*)";
	private static final Pattern pattern = Pattern.compile(DATA_SET_PATH_REGEX);

	private String mapDataSetId(String uri) {
		String dataSetId = null;
		Matcher matcher = pattern.matcher(uri);
		if (matcher.find()) {
			if (matcher.groupCount() == 2) {
				String orgId = matcher.group(1);
				String dataId = matcher.group(2);
				dataSetId= orgId+"-"+dataId;
			}
		}
		return dataSetId;
	}
	
	public ServerReceiveLogEntity mapServerReceiveLogEntity(HttpServletRequest request) {
		ServerReceiveLogEntity serverReceiveLogEntity = new ServerReceiveLogEntity();
		int cacheLimtit = 1024 * 1024; // 1 MB
		HttpServletRequest requestWrapper = new ContentCachingRequestWrapper(request,cacheLimtit);
		Map<String, String[]> parameterMap = requestWrapper.getParameterMap();
		String requestUri = request.getRequestURI();
		serverReceiveLogEntity.setServerReceiveDataSetId(mapDataSetId(requestUri));
		serverReceiveLogEntity.setServerReceiveDateTime(OffsetDateTime.now());
//		serverReceiveLogEntity.setServerReceiveFunction(requestUri); // service อื่นปกติใช้อันนี้
		serverReceiveLogEntity.setServerReceiveFunction("/api/qm/v2/djop/juvenile-offender-2567/relesed-offender2568");
		serverReceiveLogEntity.setServerReceiveParameters(mapParameterString(parameterMap));
//		serverReceiveLogEntity.setServerReceiveUri(requestUri); // service อื่นปกติใช้อันนี้
		serverReceiveLogEntity.setServerReceiveUri("/api/qm/v2/djop/juvenile-offender-2567/relesed-offender2568");
		Span span = tracer.currentSpan();
		if (span != null) {
			serverReceiveLogEntity.setSpanId(span.context().spanId());
			serverReceiveLogEntity.setTraceId(span.context().traceId());
		}
		DxcUserDetails userDetails = securityService.getCurrentUser();
		if (userDetails != null) {
			DxcUserDetailsEntity userDetailsEntity = mapper.toDxcUserDetailsEntity(userDetails);
			serverReceiveLogEntity.setUserDetails(userDetailsEntity);
		}
		return serverReceiveLogEntity;
	}
	
	public ServerSentLogEntity mapServerSentLogEntity(HttpServletResponse response) {
		ServerSentLogEntity serverSentLogEntity = new ServerSentLogEntity();
		ContentCachingResponseWrapper responseWrapper = new ContentCachingResponseWrapper(response);
		try {
			responseWrapper.copyBodyToResponse();
			serverSentLogEntity.setServerSentDataSize(responseWrapper.getContentSize());
		} catch (IOException e) {
			e.printStackTrace();
		}
		serverSentLogEntity.setServerSentComment(null);
		serverSentLogEntity.setServerSentDateTime(OffsetDateTime.now());
		serverSentLogEntity.setServerSentStatus(HttpStatus.valueOf(responseWrapper.getStatus()));
		Span span = tracer.currentSpan();
		if (span != null) {
			serverSentLogEntity.setSpanId(span.context().spanId());
			serverSentLogEntity.setTraceId(span.context().traceId());
		}
		return serverSentLogEntity;
	}
}
