package th.go.dxc.infra.datasources.qm.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = ReleasedOffender2568Entity.ENTITY_TABLE_NAME)
public class ReleasedOffender2568Entity {
	public static final String ENTITY_TABLE_NAME = "released_new";
	
	@Id
	@Column(name = "id")
	private Long id;
	@Column(name = "release_date")
	private LocalDate releaseDate;
	@Column(name = "department_name")
	private String departmentName;
	@Column(name = "undecided_case_id")
	private String undecidedCaseId;
	@Column(name = "decided_case_id")
	private String decidedCaseId;
	@Column(name = "case_name")
	private String caseName;
	@Column(name = "allegation")
	private String allegation;
	@Column(name = "citizen_card_number")
	private String citizenCardNumber;
	@Column(name = "first_name")
	private String firstName;
	@Column(name = "last_name")
	private String lastName;
	@Column(name = "release_detail")
	private String releaseDetail;
	@Column(name = "import_date")
	private LocalDateTime importDate;
	@Column(name = "data_source")
	private String dataSource;
}
