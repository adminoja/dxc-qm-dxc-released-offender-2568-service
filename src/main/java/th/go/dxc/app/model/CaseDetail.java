package th.go.dxc.app.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "ข้อมูลคดี")
public class CaseDetail {

  @Schema(description = "เลขอ้างอิงรับคดี")
  private String cmstCaseMainRef;

  @Schema(description = "อ้างอิงเลขประจำตัวเด็ก")
  private String cmstJuvenileRef;

  @Schema(description = "สถานที่เกิดเหตุ")
  private String occurAddress;

  @Schema(description = "รหัสอำเภอของสถานที่เกิดเหตุ")
  private String occurAmpCode;

  @Schema(description = "รหัสจังหวัดของสถานที่เกิดเหตุ")
  private String occurProvCode;

  @Schema(description = "ชื่ออำเภอของสถานที่เกิดเหตุ")
  private String occurAmpName;

  @Schema(description = "ชื่อจังหวัดของสถานที่เกิดเหตุ")
  private String occurProvName;

  @Schema(description = "วันเดือนปี")
  private String catchDate;

  @Schema(description = "เลขที่เอกสารของตำรวจ")
  private String policeDocId;

  @Schema(description = "รหัสสถานีตำรวจ")
  private String policeStationCode;

  @Schema(description = "ชื่อสถานีตำรวจ")
  private String policeStationName;

  @Schema(description = "วันที่ทำการตัดสินคด")
  private String judgmentDate;

  @Schema(description = "รหัสข้อหาหลัก")
  private String allegationCode;

  @Schema(description = "ชื่อข้อหาหลัก")
  private String allegationName;

  @Schema(description = "รหัสหมวดข้อหา")
  private String offenseCode;

  @Schema(description = "ชื่อหมวดข้อหา")
  private String offenseName;

  @Schema(description = "เลขคดีดำ")
  private String blackCaseNum;

  @Schema(description = "เลขคดีแดง")
  private String redCaseNum;

  @Schema(description = "รหัสศาล")
  private String courtCord;

  @Schema(description = "ชื่อศาล")
  private String courtName;

  @Schema(description = "เลขคดีของแต่ละหน่วยงาน")
  private String caseNo;

  @Schema(description = "ปีของเลขคดี")
  private String caseYear;

  @Schema(description = "วันที่รับตัว")
  private String receiveDate;

  @Schema(description = "เลขที่เอกสารของศาล")
  private String courtDocument;

  @Schema(description = "ลงวันที่เอกสารของตำรวจ")
  private String policeDocDate;

  @Schema(description = "เด็ก/เยาวชนถูกดำเนินคดีครั้งนี้เป็นครั้งที่")
  private String rn635Count;

  @Schema(description = "การใช้ยา")
  private String rn532Status;

  @Schema(description = "ชื่อยาเสพติด ขั้นด้วย")
  private String drugName;

  @Schema(description = "คู่คดีที่ร่วมกระทำผิดในครั้งนี้")
  private String rn640Status;

  @Schema(description = "ในชั้น พงส เด็ก/เยาวชนให้การ(ไม่ให้การ/ปฏิเสธ/ภาคเสธ/รับสารภาพ)")
  private String rn46Chk;

  @Schema(description = "ในชั้น พคป เด็ก/เยาวชนให้การ(ปฏิเสธ/ภาคเสธ/รับสารภาพ)")
  private String rn47Chk;

  @Schema(description = "สถานะส่งรายงานข้อเท็จจริง")
  private String truthDocumentStatus;

  @Schema(description = "วันที่ส่งรายงานข้อเท็จจริง")
  private String truthDocumentDate;

  @Schema(description = "รหัสหน่วยงาน")
  private String unitId;

  @Schema(description = "ชื่อย่อหน่วยงาน")
  private String unitAbbName;

  @Schema(description = "รหัสสถานที่ทำการฝึกอบรม")
  private String practicePlace;

  @Schema(description = "อัตราโทษ")
  private String penaltyDesc;

  @Schema(description = "การถูกดำเนินคดี")
  private String informStatus;

  @Schema(description = "ชื่อสถานที่ทำการฝึกอบรม")
  private String practicePlaceName;

  @Schema(description = "รหัสจังหวัดสถานที่ฝึกอบรม")
  private String practiceProvCode;

  @Schema(description = "ชื่อจังหวัดสถานที่ฝึกอบรม")
  private String practiceProvName;

  @Schema(description = "วันที่ส่งตัวไปฝึกอบรม")
  private String deliveryDate;

  @Schema(description = "อายุ ณ กระทำผิด")
  private String evenJvnAge;

  @Schema(description = "ชื่อกลุ่มคำพิพากษาหลัก")
  private String groupName;

  @Schema(description = "รหัสกลุ่มคำพิพากษาหลัก")
  private String groupId;

  @Schema(description = "ชื่อคำพิพากษา")
  private String wordName;

  @Schema(description = "ชื่อสถานะคดี")
  private String caseStatusName;

  @Schema(description = "สถานะคดี")
  private String controlStatus;

  @Schema(description = "วันที่รับตัวเข้า ศูนย์ฝึกฯ")
  private String registerDate;

  @Schema(description = "สถานะปล่อยตัวในคดี")
  private String exitFlag;

  @Schema(description = "วันที่ปล่อยตัว ในคดี")
  private String exitDate;

  @Schema(description = "วันที่เกิดเหตุ")
  private String occurDateStart;

  @Schema(description = "วันที่สิ้นสุดการเกิดเหตุ")
  private String occurDateEnd;
}
