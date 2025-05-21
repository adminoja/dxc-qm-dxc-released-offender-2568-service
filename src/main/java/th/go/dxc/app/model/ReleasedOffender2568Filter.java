package th.go.dxc.app.model;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "เงื่อนไขการค้นหาข้อมูล")
@Data
public class ReleasedOffender2568Filter {
	@Parameter(description = "เลขบัตรประชาชน")
	private String citizenCardNumber;
	@Parameter(description = "ชื่อ")
	private String firstName;
	@Parameter(description = "นามสกุล")
	private String lastName;
}
