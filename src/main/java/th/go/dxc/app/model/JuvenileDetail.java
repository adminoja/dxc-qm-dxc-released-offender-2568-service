package th.go.dxc.app.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "ข้อมูลเด็กและเยาวชน")
public class JuvenileDetail {

  @Schema(description = "เลขอ้างอิงข้อมูลเด็ก")
  private String cmstJuvenileRef;

  @Schema(description = "เลขประจาตัวเด็กและเยาวชน")
  private String jvnId;

  @Schema(description = "เลขประจาตัวประชาชน")
  private String jvnCardId;

  @Schema(description = "คำนำหน้าชื่อ")
  private String jvnTitleName;

  @Schema(description = "ชื่อ")
  private String jvnFname;

  @Schema(description = "นามสกุล")
  private String jvnLname;

  @Schema(description = "วันเดือนปีเกิด")
  private String jvnBirthDate;

  @Schema(description = "เพศ")
  private String jvnSex;

  @Schema(description = "สถานะภาพ")
  private String jvnStatus;

  @Schema(description = "ชื่อเล่น")
  private String jvnNickName;

  @Schema(description = "เด็กหรือเยาวชนเป็นบุตรคนท")
  private String jvnNumberChild;

  @Schema(description = "ในจำนวนบุตร")
  private String jvnNumberBroSis;

  @Schema(description = "ประวัติการศึกษา")
  private String jvnHisEduflag;

  @Schema(description = "ปัจจบันกำลังศึกษา ระดับชั้น")
  private String jvnEduStatus;

  @Schema(description = "ระดับการศึกษา(ระดับการศึกษา สูงสุด)")
  private String eduCation;

  @Schema(description = "ชื่อสถานศึกษา")
  private String eduStatusAcademy;

  @Schema(description = "สัญชาติ")
  private String jvnNationName;

  @Schema(description = "รหัสเชื้อชาติ")
  private String jvnRaceName;

  @Schema(description = "ศาสนา")
  private String jvnReligionName;

  @Schema(description = "การประกอบสัมมาชีพ")
  private String jvnOccupationStatus;

  @Schema(description = "ลักษณะงาน")
  private String jvnOccupationStatusName;

  @Schema(description = "อาชีพ")
  private String jvnOccupationName;

  @Schema(description = "บ้านเลขที่ตามทะเบียนบ้านของเด็ก")
  private String jvnHouseNo;

  @Schema(description = "บ้านเลขที่ของคนที่เด็กอาศัยอยู่ด้วย")
  private String jvnLiveHouseNo;

  @Schema(description = "จังหวัดที่อยู่ของคนที่เด็กอาศัยอยู่ด้วย")
  private String jvnLiveProvince;

  @Schema(description = "ชื่อของคนทีเด็กอาศัยอยู่ด้วย")
  private String jvnLineName;

  @Schema(description = "ความสัมพันธ์ของผู้ที่อาศัยอยู่ด้วย")
  private String liveRelationName;

  @Schema(description = "รหัสความสัมพันธ์ของผู้ที่อาศัยอยู่ด้วย")
  private String liveRelationCode;

  @Schema(description = "วันที่บันทึกข้อมูลเด็ก")
  private String createDate;

  @Schema(description = "วันที่แก้ไขข้อมูลเด็ก")
  private String updateDate;
}
