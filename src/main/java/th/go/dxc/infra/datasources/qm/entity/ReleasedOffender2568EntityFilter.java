package th.go.dxc.infra.datasources.qm.entity;

import java.time.LocalDate;

import lombok.Data;

@Data
public class ReleasedOffender2568EntityFilter {
	private Integer id;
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
	private LocalDate importDate;
	private String dataSource;
}
