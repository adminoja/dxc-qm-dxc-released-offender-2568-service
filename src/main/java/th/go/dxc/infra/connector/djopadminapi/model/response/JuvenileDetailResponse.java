package th.go.dxc.infra.connector.djopadminapi.model.response;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.annotation.Generated;
import javax.persistence.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@JsonInclude(JsonInclude.Include.NON_NULL)
//@JsonPropertyOrder({})
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Data
@Generated("jsonschema2pojo")
public class JuvenileDetailResponse {
	@JsonProperty("CMSTJUVENILEREF")
	private String cmstJuvenileRef;
	@JsonProperty("JVNID")
	private String jvnId;
	@JsonProperty("JVNCARDID")
	private String jvnCardId;
	@JsonProperty("JVNTITLENAME")
	private String jvnTitleName;
	@JsonProperty("JVNFNAME")
	private String jvnFname;
	@JsonProperty("JVNLNAME")
	private String jvnLname;
	@JsonProperty("JVNBIRTHDATE")
	private String jvnBirthDate;
	@JsonProperty("JVNSEX")
	private String jvnSex;
	@JsonProperty("JVNSTATUS")
	private String jvnStatus;
	@JsonProperty("JVNNICKNAME")
	private String jvnNickName;
	@JsonProperty("JVNNUMBERCHILD")
	private String jvnNumberChild;
	@JsonProperty("JVNNUMBERBROSIS")
	private String jvnNumberBroSis;
	@JsonProperty("JVNHISEDUFLAG")
	private String jvnHisEduflag;
	@JsonProperty("JVNEDUSTATUS")
	private String jvnEduStatus;
	@JsonProperty("EDUCATION")
	private String eduCation;
	@JsonProperty("EDUSTATUSACADEMY")
	private String eduStatusAcademy;
	@JsonProperty("JVNNATIONNAME")
	private String jvnNationName;
	@JsonProperty("JVNRACENAME")
	private String jvnRaceName;
	@JsonProperty("JVNRELIGIONNAME")
	private String jvnReligionName;
	@JsonProperty("JVNOCCUPATIONSTATUS")
	private String jvnOccupationStatus;
	@JsonProperty("JVNOCCUPATIONSTATUSNAME")
	private String jvnOccupationStatusName;
	@JsonProperty("JVNOCCUPATIONNAME")
	private String jvnOccupationName;
	@JsonProperty("JVNHOUSENO")
	private String jvnHouseNo;
	@JsonProperty("JVNLIVEHOUSENO")
	private String jvnLiveHouseNo;
	@JsonProperty("JVNLIVEPROVINCE")
	private String jvnLiveProvince;
	@JsonProperty("JVNLINENAME")
	private String jvnLineName;
	@JsonProperty("LIVERELATIONNAME")
	private String liveRelationName;
	@JsonProperty("LIVERELATIONCODE")
	private String liveRelationCode;
	@JsonProperty("CREATEDATE")
	private String createDate;
	@JsonProperty("UPDATEDATE ")
	private String updateDate;
	@JsonIgnore
	private Map<String, Object> additionalProperties = new HashMap<String, Object>();
//	
//	@JsonProperty("CMSTJUVENILEREF")
//	public String getCmstJuvenileRef() {
//		return cmstJuvenileRef;
//	}
//	
//	@JsonProperty("CMSTJUVENILEREF")
//	public void setCmstJuvenileRef(String cmstJuvenileRef) {
//		this.cmstJuvenileRef = cmstJuvenileRef;
//	}
//	
//	@JsonProperty("JVNID")
//	public String getJvnId() {
//		return jvnId;
//	}
//	
//	@JsonProperty("JVNID")
//	public void setJvnId(String jvnId) {
//		this.jvnId = jvnId;
//	}
//	
//	@JsonProperty("JVNCARDID")
//	public String getJvnCardId() {
//		return jvnCardId;
//	}
//	
//	@JsonProperty("JVNCARDID")
//	public void setJvnCardId(String jvnCardId) {
//		this.jvnCardId = jvnCardId;
//	}
//	
//	@JsonProperty("JVNTITLENAME")
//	public String getJvnTitleName() {
//		return jvnTitleName;
//	}
//	
//	@JsonProperty("JVNTITLENAME")
//	public void setJvnTitleName(String jvnTitleName) {
//		this.jvnTitleName = jvnTitleName;
//	}
//	
//	@JsonProperty("JVNFNAME")
//	public String getJvnFname() {
//		return jvnFname;
//	}
//	
//	@JsonProperty("JVNFNAME")
//	public void setJvnFname(String jvnFname) {
//		this.jvnFname = jvnFname;
//	}
//	
//	@JsonProperty("JVNLNAME")
//	public String getJvnLname() {
//		return jvnLname;
//	}
//	
//	@JsonProperty("JVNLNAME")
//	public void setJvnLname(String jvnLname) {
//		this.jvnLname = jvnLname;
//	}
//	
//	@JsonProperty("JVNBIRTHDATE")
//	public String getJvnBirthDate() {
//		return jvnBirthDate;
//	}
//	
//	@JsonProperty("JVNBIRTHDATE")
//	public void setJvnBirthDate(String jvnBirthDate) {
//		this.jvnBirthDate = jvnBirthDate;
//	}
//	
//	@JsonProperty("JVNSEX")
//	public String getJvnSex() {
//		return jvnSex;
//	}
//	
//	@JsonProperty("JVNSEX")
//	public void setJvnSex(String jvnSex) {
//		this.jvnSex = jvnSex;
//	}
//	
//	@JsonProperty("JVNSTATUS")
//	public String getJvnStatus() {
//		return jvnStatus;
//	}
//	
//	@JsonProperty("JVNSTATUS")
//	public void setJvnStatus(String jvnStatus) {
//		this.jvnStatus = jvnStatus;
//	}
//	
//	@JsonProperty("JVNNICKNAME")
//	public String getJvnNickName() {
//		return jvnNickName;
//	}
//	
//	@JsonProperty("JVNNICKNAME")
//	public void setJvnNickName(String jvnNickName) {
//		this.jvnNickName = jvnNickName;
//	}
//	
//	@JsonProperty("JVNNUMBERCHILD")
//	public String getJvnNumberChild() {
//		return jvnNumberChild;
//	}
//	
//	@JsonProperty("JVNNUMBERCHILD")
//	public void setJvnNumberChild(String jvnNumberChild) {
//		this.jvnNumberChild = jvnNumberChild;
//	}
//	
//	@JsonProperty("JVNNUMBERBROSIS")
//	public String getJvnNumberBroSis() {
//		return jvnNumberBroSis;
//	}
//	
//	@JsonProperty("JVNNUMBERBROSIS")
//	public void setJvnNumberBroSis(String jvnNumberBroSis) {
//		this.jvnNumberBroSis = jvnNumberBroSis;
//	}
//	
//	@JsonProperty("JVNHISEDUFLAG")
//	public String getJvnHisEduflag() {
//		return jvnHisEduflag;
//	}
//	
//	@JsonProperty("JVNHISEDUFLAG")
//	public void setJvnHisEduflag(String jvnHisEduflag) {
//		this.jvnHisEduflag = jvnHisEduflag;
//	}
//	
//	@JsonProperty("JVNEDUSTATUS")
//	public String getJvnEduStatus() {
//		return jvnEduStatus;
//	}
//	
//	@JsonProperty("JVNEDUSTATUS")
//	public void setJvnEduStatus(String jvnEduStatus) {
//		this.jvnEduStatus = jvnEduStatus;
//	}
//	
//	@JsonProperty("EDUCATION")
//	public String getEduCation() {
//		return eduCation;
//	}
//	
//	@JsonProperty("EDUCATION")
//	public void setEduCation(String eduCation) {
//		this.eduCation = eduCation;
//	}
//	
//	@JsonProperty("EDUSTATUSACADEMY")
//	public String getEduStatusAcademy() {
//		return eduStatusAcademy;
//	}
//	
//	@JsonProperty("EDUSTATUSACADEMY")
//	public void setEduStatusAcademy(String eduStatusAcademy) {
//		this.eduStatusAcademy = eduStatusAcademy;
//	}
//	
//	@JsonProperty("JVNNATIONNAME")
//	public String getJvnNationName() {
//		return jvnNationName;
//	}
//	
//	@JsonProperty("JVNNATIONNAME")
//	public void setJvnNationName(String jvnNationName) {
//		this.jvnNationName = jvnNationName;
//	}
//	
//	@JsonProperty("JVNRACENAME")
//	public String getJvnRaceName() {
//		return jvnRaceName;
//	}
//	
//	@JsonProperty("JVNRACENAME")
//	public void setJvnRaceName(String jvnRaceName) {
//		this.jvnRaceName = jvnRaceName;
//	}
//	
//	@JsonProperty("JVNRELIGIONNAME")
//	public String getJvnReligionName() {
//		return jvnReligionName;
//	}
//	
//	@JsonProperty("JVNRELIGIONNAME")
//	public void setJvnReligionName(String jvnReligionName) {
//		this.jvnReligionName = jvnReligionName;
//	}
//	
//	@JsonProperty("JVNOCCUPATIONSTATUS")
//	public String getJvnOccupationStatus() {
//		return jvnOccupationStatus;
//	}
//	
//	@JsonProperty("JVNOCCUPATIONSTATUS")
//	public void setJvnOccupationStatus(String jvnOccupationStatus) {
//		this.jvnOccupationStatus = jvnOccupationStatus;
//	}
//	
//	@JsonProperty("JVNOCCUPATIONSTATUSNAME")
//	public String getJvnOccupationStatusName() {
//		return jvnOccupationStatusName;
//	}
//	
//	@JsonProperty("JVNOCCUPATIONSTATUSNAME")
//	public void setJvnOccupationStatusName(String jvnOccupationStatusName) {
//		this.jvnOccupationStatusName = jvnOccupationStatusName;
//	}
//	
//	@JsonProperty("JVNOCCUPATIONNAME")
//	public String getJvnOccupationName() {
//		return jvnOccupationName;
//	}
//	
//	@JsonProperty("JVNOCCUPATIONNAME")
//	public void setJvnOccupationName(String jvnOccupationName) {
//		this.jvnOccupationName = jvnOccupationName;
//	}
//	
//	@JsonProperty("JVNHOUSENO")
//	public String getJvnHouseNo() {
//		return jvnHouseNo;
//	}
//	
//	@JsonProperty("JVNHOUSENO")
//	public void setJvnHouseNo(String jvnHouseNo) {
//		this.jvnHouseNo = jvnHouseNo;
//	}
//	
//	@JsonProperty("JVNLIVEHOUSENO")
//	public String getJvnLiveHouseNo() {
//		return jvnLiveHouseNo;
//	}
//	
//	@JsonProperty("JVNLIVEHOUSENO")
//	public void setJvnLiveHouseNo(String jvnLiveHouseNo) {
//		this.jvnLiveHouseNo = jvnLiveHouseNo;
//	}
//	
//	@JsonProperty("JVNLIVEPROVINCE")
//	public String getJvnLiveProvince() {
//		return jvnLiveProvince;
//	}
//	
//	@JsonProperty("JVNLIVEPROVINCE")
//	public void setJvnLiveProvince(String jvnLiveProvince) {
//		this.jvnLiveProvince = jvnLiveProvince;
//	}
//	
//	@JsonProperty("JVNLINENAME")
//	public String getJvnLineName() {
//		return jvnLineName;
//	}
//	
//	@JsonProperty("JVNLINENAME")
//	public void setJvnLineName(String jvnLineName) {
//		this.jvnLineName = jvnLineName;
//	}
//	
//	@JsonProperty("LIVERELATIONNAME")
//	public String getLiveRelationName() {
//		return liveRelationName;
//	}
//	
//	@JsonProperty("LIVERELATIONNAME")
//	public void setLiveRelationName(String liveRelationName) {
//		this.liveRelationName = liveRelationName;
//	}
//	
//	@JsonProperty("LIVERELATIONCODE")
//	public String getLiveRelationCode() {
//		return liveRelationCode;
//	}
//	
//	@JsonProperty("LIVERELATIONCODE")
//	public void setLiveRelationCode(String liveRelationCode) {
//		this.liveRelationCode = liveRelationCode;
//	}
//	
//	@JsonProperty("CREATEDATE")
//	public String getCreateDate() {
//		return createDate;
//	}
//	
//	@JsonProperty("CREATEDATE")
//	public void setCreateDate(String createDate) {
//		this.createDate = createDate;
//	}
//	
//	@JsonProperty("UPDATEDATE ")
//	public String getUpdateDate() {
//		return updateDate;
//	}
//	
//	@JsonProperty("UPDATEDATE ")
//	public void setUpdateDate(String updateDate) {
//		this.updateDate = updateDate;
//	}
//	
//	@JsonAnyGetter
//	public Map<String, Object> getAdditionalProperties() {
//		return additionalProperties;
//	}
//	
//	@JsonAnySetter
//	public void setAdditionalProperties(Map<String, Object> additionalProperties) {
//		this.additionalProperties = additionalProperties;
//	}
	
}
