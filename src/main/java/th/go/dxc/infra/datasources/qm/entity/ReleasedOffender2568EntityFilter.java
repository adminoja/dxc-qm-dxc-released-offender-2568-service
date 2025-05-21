package th.go.dxc.infra.datasources.qm.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ReleasedOffender2568EntityFilter {
	private Long id;
	private LocalDate releaseDate;
	private String departmentName;
	private String undecidedCaseId;
	private String decidedCaseId;
	private String caseName;
	private String allegation;
	private String citizenCardNumber;
	private String firstName;
	private String lastName;
	private String releaseDetail;
	private LocalDateTime importDate;
	private String dataSource;
}
