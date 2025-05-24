package th.go.dxc;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@EnabledIfSystemProperty(named = "run-sit", matches = "true")
class DxcQmDxcReleasedOffender2568ServiceApplicationTests {

	@Test
	void contextLoads() {
	}

}
