package com.employeeconsumerRESTTemplate.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.employeeconsumerRESTTemplate.dto.Employee;
import com.employeeconsumerRESTTemplate.dto.LoginRequest;

@RestController
@CrossOrigin("*")
@RequestMapping("v1/consumer")
public class EmployeeConsumerController {

	@PostMapping("/register")
	public Employee register(@RequestBody Employee employee) {
		RestTemplate rt = new RestTemplate();
		return rt.postForObject("http://localhost:9092/employees/register", employee, Employee.class);
	}

	@PostMapping("/login")
	public Employee login(@RequestBody LoginRequest request) {
		RestTemplate rt = new RestTemplate();
		return rt.postForObject("http://localhost:9092/employees/login", request, Employee.class);
	}

	@GetMapping
	public List<Employee> viewAll() {
		RestTemplate rt = new RestTemplate();
		Employee[] employees = rt.getForObject("http://localhost:9092/", Employee[].class);
		return Arrays.asList(employees);
	}

	@GetMapping("/search")
	public List<Employee> search(@RequestParam(required = false) String keyword) {
		RestTemplate rt = new RestTemplate();
		Employee[] employees = rt.getForObject("http://localhost:9092/employees/search?keyword={keyword}",
				Employee[].class, keyword == null ? "" : keyword);
		return Arrays.asList(employees);
	}

	@GetMapping("/{id}")
	public Employee getById(@PathVariable Long id) {
		RestTemplate rt = new RestTemplate();
		return rt.getForObject("http://localhost:9092/employees/{id}", Employee.class, id);
	}

	@PutMapping("/{id}")
	public Employee update(@PathVariable Long id, @RequestBody Employee employee) {
		RestTemplate rt = new RestTemplate();
		return rt.exchange("http://localhost:9092/employees/{id}", HttpMethod.PUT,
				new HttpEntity<>(employee), Employee.class, id).getBody();
	}

	@DeleteMapping("/{id}")
	public boolean delete(@PathVariable Long id) {
		RestTemplate rt = new RestTemplate();
		Boolean result = rt.exchange("http://localhost:9092/employees/{id}", HttpMethod.DELETE,
				null, Boolean.class, id).getBody();
		return Boolean.TRUE.equals(result);
	}
}