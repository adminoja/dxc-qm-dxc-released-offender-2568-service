package th.go.dxc.api.controller;

import javax.validation.Valid;

import org.springdoc.api.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.tags.Tags;
import th.go.dxc.app.model.ReleasedOffender2568;
import th.go.dxc.app.model.ReleasedOffender2568Filter;
import th.go.dxc.app.service.ReleasedOffender2568Service;
import th.go.dxc.share.commons.dto.PageDto;
import th.go.dxc.share.commons.dto.PageRequestDto;
import th.go.dxc.share.commons.util.ObjectMapperService;
import th.go.dxc.share.dto.ErrorDto;

@Tags(value = { @Tag(name = "บริการค้นหาข้อมูล บุคคลพ้นโทษ") })
@RestController
@RequestMapping("/api/qm/v2/dxc/released-offender2568")
public class DxcReleasedOffender2568Api {
	private final ReleasedOffender2568Service service;
	private final ObjectMapperService mapper;
	
	public  DxcReleasedOffender2568Api(ReleasedOffender2568Service service, ObjectMapperService mapper) {
		super();
		this.service = service;
		this.mapper = mapper;
	}
	
	@Operation(summary = "บริการค้นหาข้อมูล บุคคลพ้นโทษ บูรณาการ",security = @SecurityRequirement(name="bearerAuth"))
	@ApiResponses({
		@ApiResponse(responseCode = "200",description = "ระบบทำงานปกติ"),
		
		@ApiResponse(responseCode = "400",description = "เรียกใช้งานไม่ถูกต้อง"
		,content = @Content(mediaType = "application/json"
		, schema = @Schema(implementation = ErrorDto.class))),

		@ApiResponse(responseCode = "401",description = "การยืนยันตัวตนไม่ถูกต้อง Token หรือ รหัสยืนยันตัวตนมีปัญหา"
		,headers = {@Header(name = "www-authenticate",description = "รายละเอียดข้อผิดพลาด (ถ้ามี)")}
		,content = @Content(schema = @Schema(hidden=true))),

		@ApiResponse(responseCode = "403",description = "ไม่มีสิทธิในการใช้บริการ"
		,content = @Content(mediaType = "application/json"
		, schema = @Schema(implementation = ErrorDto.class))),
		
		@ApiResponse(responseCode = "500",description = "ระบบทำงานผิดพลาด กรุณาติดต่อผู้ดูแลระบบ"
		,content = @Content(mediaType = "application/json"
		, schema = @Schema(implementation = ErrorDto.class)))
	})
	@GetMapping("")
	public PageDto<ReleasedOffender2568> findAll(@Valid @ParameterObject ReleasedOffender2568Filter filter, @Valid @ParameterObject PageRequestDto pageableDto) {
		Pageable pageable = mapper.mapPageable(pageableDto);
		Page<ReleasedOffender2568> resultPage = service.findAll(filter, pageable);

		if (resultPage == null || resultPage.isEmpty()) {
			// ให้ Spring คืน status 404 และ Interceptor จะได้สถานะไปบันทึก
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No data found");
		}
		
		return mapper.mapPageDto(resultPage);
	}
}
