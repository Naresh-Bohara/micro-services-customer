package com.bway.customer_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/customer")
public class CustomerRestController {
	@GetMapping("/details")
	public String getCustomers() {
		return "Customer Details";
	}
	
	@GetMapping("/loan")
	public String customerLoanDetails() {
		
		RestTemplate temp = new RestTemplate();
		String loan = temp.getForObject("http://localhost:7070/loan/details", String.class);
		
		return loan;
	}
	
	@GetMapping("/list")
	public String getAllCustomers() {

		RestTemplate temp = new RestTemplate();
		String cus = temp.getForObject("http://localhost:8080/api/emp/list", String.class);
		
		return cus;
	}
}
