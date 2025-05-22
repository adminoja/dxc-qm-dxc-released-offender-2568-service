package th.go.dxc.app.model;

import java.util.ArrayList;
import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "ข้อมูลเด็กและเยาวชน")
public class JuvenileDetail {
	@ApiModelProperty("เลขอ้างอิงข้อมูลเด็ก")
	private String cmstJuvenileRef;
	@ApiModelProperty("เลขประจาตัวเด็กและเยาวชน")
	private String jvnId;
	@ApiModelProperty("เลขประจาตัวประชาชน")
	private String jvnCardId;
	@ApiModelProperty("คำนำหน้าชื่อ")
	private String jvnTitleName;
	@ApiModelProperty("ชื่อ")
	private String jvnFname;
	@ApiModelProperty("นามสกุล")
	private String jvnLname;
	@ApiModelProperty("วันเดือนปีเกิด")
	private String jvnBirthDate;
	@ApiModelProperty("เพศ")
	private String jvnSex;
	@ApiModelProperty("สถานะภาพ")
	private String jvnStatus;
	@ApiModelProperty("ชื่อเล่น")
	private String jvnNickName;
	@ApiModelProperty("เด็กหรือเยาวชนเป็นบุตรคนท")
	private String jvnNumberChild;
	@ApiModelProperty("ในจำนวนบุตร")
	private String jvnNumberBroSis;
	@ApiModelProperty("ประวัติการศึกษา")
	private String jvnHisEduflag;
	@ApiModelProperty("ปัจจบันกำลังศึกษา ระดับชั้น")
	private String jvnEduStatus;
	@ApiModelProperty("ระดับการศึกษา(ระดับการศึกษา สูงสุด)")
	private String eduCation;
	@ApiModelProperty("ชื่อสถานศึกษา")
	private String eduStatusAcademy;
	@ApiModelProperty("สัญชาติ")
	private String jvnNationName;
	@ApiModelProperty("รหัสเชื้อชาติ")
	private String jvnRaceName;
	@ApiModelProperty("ศาสนา")
	private String jvnReligionName;
	@ApiModelProperty("การประกอบสัมมาชีพ")
	private String jvnOccupationStatus;
	@ApiModelProperty("ลักษณะงาน")
	private String jvnOccupationStatusName;
	@ApiModelProperty("อาชีพ")
	private String jvnOccupationName;
	@ApiModelProperty("บ้านเลขที่ตามทะเบียนบ้านของเด็ก")
	private String jvnHouseNo;
	@ApiModelProperty("บ้านเลขที่ของคนที่เด็กอาศัยอยู่ด้วย")
	private String jvnLiveHouseNo;
	@ApiModelProperty("จังหวัดที่อยู่ของคนที่เด็กอาศัยอยู่ด้วย")
	private String jvnLiveProvince;
	@ApiModelProperty("ชื่อของคนทีเด็กอาศัยอยู่ด้วย")
	private String jvnLineName;
	@ApiModelProperty("ความสัมพันธ์ของผู้ที่อาศัยอยู่ด้วย")
	private String liveRelationName;
	@ApiModelProperty("รหัสความสัมพันธ์ของผู้ที่อาศัยอยู่ด้วย")
	private String liveRelationCode;
	@ApiModelProperty("วันที่บันทึกข้อมูลเด็ก")
	private String createDate;
	@ApiModelProperty("วันที่แก้ไขข้อมูลเด็ก")
	private String updateDate;
	
}
