package th.go.dxc.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DxcReleasedOffender2568Api {
	
	@GetMapping("/hello")
	public String findAll() {
		return "Hello wold";
	}
}
