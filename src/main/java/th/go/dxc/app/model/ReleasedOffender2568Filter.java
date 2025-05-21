package th.go.dxc.app.model;

import java.time.LocalDate;
import java.util.Date;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "เงื่อนไขการค้นหาข้อมูล")
@Data
public class ReleasedOffender2568Filter {
	@Parameter(description = "")
	private Integer id;
	@Parameter(description = "")
	private LocalDate releaseDate;
	@Parameter(description = "")
	private String departmentName;
	@Parameter(description = "")
	private String undecidedCaseId;
	@Parameter(description = "")
	private String decidedCaseId;
	@Parameter(description = "")
	private String caseName;
	@Parameter(description = "")
	private String allegation;
	@Parameter(description = "เลขบัตรประชาชน")
	private String citizenCardNumber;
	@Parameter(description = "")
	private String firstName;
	@Parameter(description = "")
	private String lastName;
	@Parameter(description = "")
	private String releaseDetail;
	@Parameter(description = "")
	private LocalDate importDate;
	@Parameter(description = "")
	private String dataSource;
}
