package th.go.dxc.app.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "ข้อมูลบุคคลพ้นโทษ")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ReleasedOffender2568 {
	@Schema(description = "")
	private Integer id;
	@Schema(description = "")
	private LocalDate releaseDate;
	@Schema(description = "")
	private String departmentName;
	@Schema(description = "")
	private String undecidedCaseId;
	@Schema(description = "")
	private String decidedCaseId;
	@Schema(description = "")
	private String caseName;
	@Schema(description = "")
	private String allegation;
	@Schema(description = "")
	private String citizenCardNumber;
	@Schema(description = "")
	private String firstName;
	@Schema(description = "")
	private String lastName;
	@Schema(description = "")
	private String releaseDetail;
	@Schema(description = "")
	private LocalDateTime importDate;
	@Schema(description = "")
	private String dataSource;
	
}
