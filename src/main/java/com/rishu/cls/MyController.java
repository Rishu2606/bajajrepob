package com.rishu.cls;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {
	
	@GetMapping("/first")
	public String getData() {

	    System.out.println("GET Method Called");

	    return "Hello from GET Method";
	}
	
	@PostMapping("/sec")
	public String Stra() {
		return " hello guys from pot";
	}
	
	@PutMapping("/third")
	public String Stra3() {
		return " hello guys from pot put";
	}

}
