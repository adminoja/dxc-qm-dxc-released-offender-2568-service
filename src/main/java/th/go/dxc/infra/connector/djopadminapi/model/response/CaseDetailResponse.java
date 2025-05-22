package th.go.dxc.infra.connector.djopadminapi.model.response;

import java.time.LocalDateTime;

import javax.persistence.Entity;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Data
public class CaseDetailResponse {
	@JsonProperty("CMSTCASEMAINREF")
	private String cmstCaseMainRef;
	@JsonProperty("CMSTJUVENILEREF")
	private String cmstJuvenileRef;
	@JsonProperty("OCCURADDRESS")
	private String occurAddress;
	@JsonProperty("OCCURAMPCODE")
	private String occurAmpCode;
	@JsonProperty("OCCURPROVCODE")
	private String occurProvCode;
	@JsonProperty("OCCURAMPNAME")
	private String occurAmpName;
	@JsonProperty("OCCURPROVNAME")
	private String occurProvName;
	@JsonProperty("CATCHDATE")
	private String catchDate;
	@JsonProperty("POLICEDOCID")
	private String policeDocId;
	@JsonProperty("POLICESTATIONCODE")
	private String policeStationCode;
	@JsonProperty("POLICESTATIONNAME")
	private String policeStationName;
	@JsonProperty("JUDGMENTDATE")
	private String judgmentDate;
	@JsonProperty("ALLEGATIONCODE")
	private String allegationCode;
	@JsonProperty("ALLEGATIONNAME")
	private String allegationName;
	@JsonProperty("OFFENSECODE")
	private String offenseCode;
	@JsonProperty("OFFENSENAME")
	private String offenseName;
	@JsonProperty("BLACKCASENUM")
	private String blackCaseNum;
	@JsonProperty("REDCASENUM")
	private String redCaseNum;
	@JsonProperty("COURTCORD")
	private String courtCord;
	@JsonProperty("COURTNAME")
	private String courtName;
	@JsonProperty("CASENO")
	private String caseNo;
	@JsonProperty("CASEYEAR")
	private String caseYear;
	@JsonProperty("RECEIVEDATE")
	private String receiveDate;
	@JsonProperty("COURT_DOCUMENT")
	private String courtDocument;
	
//	@JsonProperty("CMSTCASEMAINREF")
//	private String receiveTime;
	
	@JsonProperty("POLICEDOCDATE")
	private String policeDocDate;
	@JsonProperty("RN635COUNT")
	private String rn635Count;
	@JsonProperty("RN532STATUS")
	private String rn532Status;
	@JsonProperty("DRUGNAME")
	private String drugName;
	@JsonProperty("RN640STATUS")
	private String rn640Status;
	@JsonProperty("RN46CHK")
	private String rn46Chk;
	@JsonProperty("RN47CHK")
	private String rn47Chk;
	@JsonProperty("TRUTHDOCUMENTSTATUS")
	private String truthDocumentStatus;
	@JsonProperty("TRUTHDOCUMENTDATE")
	private String truthDocumentDate;
	@JsonProperty("UNITID")
	private String unitId;
	@JsonProperty("UNITABBNAME")
	private String unitAbbName;
	@JsonProperty("PRACTICEPLACE")
	private String practicePlace;
	@JsonProperty("PENALTYDESC")
	private String penaltyDesc;
	
//	@JsonProperty("CMSTCASEMAINREF")
//	private String courtCode;
	
	@JsonProperty("INFORMSTATUS")
	private String informStatus;
	@JsonProperty("PRACTICEPLACENAME")
	private String practicePlaceName;
	@JsonProperty("PRACTICEPROVCODE")
	private String practiceProvCode;
	@JsonProperty("PRACTICEPROVNAME")
	private String practiceProvName;
	@JsonProperty("DELIVERYDATE")
	private String deliveryDate;
	@JsonProperty("EVENJVNAGE")
	private String evenJvnAge;
	@JsonProperty("GROUPNAME")
	private String groupName;
	@JsonProperty("GROUPID")
	private String groupId;
	@JsonProperty("WORDNAME")
	private String wordName;
	@JsonProperty("CASESTATUSNAME")
	private String caseStatusName;
	@JsonProperty("CONTROLSTATUS")
	private String controlStatus;
	@JsonProperty("REGISTER_DATE")
	private String registerDate;
	@JsonProperty("EXIT_FLAG")
	private String exitFlag;
	@JsonProperty("EXIT_DATE")
	private String exitDate;
	@JsonProperty("OCCUR_DATE_ST")
	private String occurDateStart;
	@JsonProperty("OCCUR_DATE_END")
	private String occurDateEnd;
}
