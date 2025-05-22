package th.go.dxc.app.model;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "ข้อมูลคดี")
public class CaseDetail {
	@ApiModelProperty("เลขอ้างอิงรับคดี")
	private String cmstCaseMainRef;
	@ApiModelProperty("อ้างอิงเลขประจำตัวเด็ก")
	private String cmstJuvenileRef;
	@ApiModelProperty("สถานที่เกิดเหตุ")
	private String occurAddress;
	@ApiModelProperty("รหัสอำเภอของสถานที่เกิดเหตุ")
	private String occurAmpCode;
	@ApiModelProperty("รหัสจังหวัดของสถานที่เกิดเหตุ")
	private String occurProvCode;
	@ApiModelProperty("ชื่ออำเภอของสถานที่เกิดเหตุ")
	private String occurAmpName;
	@ApiModelProperty("ชื่อจังหวัดของสถานที่เกิดเหตุ")
	private String occurProvName;
	@ApiModelProperty("วันเดือนปี")
	private String catchDate;
	@ApiModelProperty("เลขที่เอกสารของตำรวจ")
	private String policeDocId;
	@ApiModelProperty("รหัสสถานีตำรวจ")
	private String policeStationCode;
	@ApiModelProperty("ชื่อสถานีตำรวจ")
	private String policeStationName;
	@ApiModelProperty("วันที่ทำการตัดสินคด")
	private String judgmentDate;
	@ApiModelProperty("รหัสข้อหาหลัก")
	private String allegationCode;
	@ApiModelProperty("ชื่อข้อหาหลัก")
	private String allegationName;
	@ApiModelProperty("รหัสหมวดข้อหา")
	private String offenseCode;
	@ApiModelProperty("ชื่อหมวดข้อหา")
	private String offenseName;
	@ApiModelProperty("เลขคดีดำ")
	private String blackCaseNum;
	@ApiModelProperty("เลขคดีแดง")
	private String redCaseNum;
	@ApiModelProperty("รหัสศาล")
	private String courtCord;
	@ApiModelProperty("ชื่อศาล")
	private String courtName;
	@ApiModelProperty("เลขคดีของแต่ละหน่วยงาน")
	private String caseNo;
	@ApiModelProperty("ปีของเลขคดี")
	private String caseYear;
	@ApiModelProperty("วันที่รับตัว")
	private String receiveDate;
	@ApiModelProperty("เลขที่เอกสารของศาล")
	private String courtDocument;
	
//	@ApiModelProperty("CMSTCASEMAINREF")
//	private String receiveTime;
	
	@ApiModelProperty("ลงวันที่เอกสารของตำรวจ")
	private String policeDocDate;
	@ApiModelProperty("เด็ก/เยาวชนถูกดำเนินคดีครั้งนี้เป็นครั้งที่")
	private String rn635Count;
	@ApiModelProperty("การใช้ยา")
	private String rn532Status;
	@ApiModelProperty("ชื่อยาเสพติด ขั้นด้วย")
	private String drugName;
	@ApiModelProperty("คู่คดีที่ร่วมกระทำผิดในครั้งนี้")
	private String rn640Status;
	@ApiModelProperty("ในชั้น พงส เด็ก/เยาวชนให้การ(ไม่ให้การ/ปฏิเสธ/ภาคเสธ/รับสารภาพ)")
	private String rn46Chk;
	@ApiModelProperty("ในชั้น พคป เด็ก/เยาวชนให้การ(ปฏิเสธ/ภาคเสธ/รับสารภาพ)")
	private String rn47Chk;
	@ApiModelProperty("สถานะส่งรายงานข้อเท็จจริง")
	private String truthDocumentStatus;
	@ApiModelProperty("วันที่ส่งรายงานข้อเท็จจริง")
	private String truthDocumentDate;
	@ApiModelProperty("รหัสหน่วยงาน")
	private String unitId;
	@ApiModelProperty("ชื่อย่อหน่วยงาน")
	private String unitAbbName;
	@ApiModelProperty("รหัสสถานที่ทำการฝึกอบรม")
	private String practicePlace;
	@ApiModelProperty("อัตราโทษ")
	private String penaltyDesc;
	
//	@ApiModelProperty("CMSTCASEMAINREF")
//	private String courtCode;
	
	@ApiModelProperty("การถูกดำเนินคดี")
	private String informStatus;
	@ApiModelProperty("ชื่อสถานที่ทำการฝึกอบรม")
	private String practicePlaceName;
	@ApiModelProperty("รหัสจังหวัดสถานที่ฝึกอบรม")
	private String practiceProvCode;
	@ApiModelProperty("ชื่อจังหวัดสถานที่ฝึกอบรม")
	private String practiceProvName;
	@ApiModelProperty("วันที่ส่งตัวไปฝึกอบรม")
	private String deliveryDate;
	@ApiModelProperty("อายุ ณ กระทำผิด")
	private String evenJvnAge;
	@ApiModelProperty("ชื่อกลุ่มคำพิพากษาหลัก")
	private String groupName;
	@ApiModelProperty("รหัสกลุ่มคำพิพากษาหลัก")
	private String groupId;
	@ApiModelProperty("ชื่อคำพิพากษา")
	private String wordName;
	@ApiModelProperty("ชื่อสถานะคดี")
	private String caseStatusName;
	@ApiModelProperty("สถานะคดี")
	private String controlStatus;
	@ApiModelProperty("วันที่รับตัวเข้า ศูนย์ฝึกฯ")
	private String registerDate;
	@ApiModelProperty("สถานะปล่อยตัวในคดี")
	private String exitFlag;
	@ApiModelProperty("วันที่ปล่อยตัว ในคดี")
	private String exitDate;
	@ApiModelProperty("วันที่เกิดเหตุ")
	private String occurDateStart;
	@ApiModelProperty("วันที่สิ้นสุดการเกิดเหตุ")
	private String occurDateEnd;
}
