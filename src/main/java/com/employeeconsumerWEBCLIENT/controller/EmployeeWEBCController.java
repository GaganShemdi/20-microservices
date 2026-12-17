package com.employeeconsumerWEBCLIENT.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;

import com.employeeconsumerWEBCLIENT.dto.Employee;
import com.employeeconsumerWEBCLIENT.dto.LoginRequest;

@RestController
@CrossOrigin("*")
@RequestMapping("/v2/consumer")
public class EmployeeWEBCController {

    private final WebClient webClient;
    private static final String URL = "/employeereactsql/employees";
    
//    @Autowired
//    DiscoveryClient ds;

  
    public EmployeeWEBCController(@LoadBalanced WebClient.Builder webClientBuilder) {

//    	List<ServiceInstance> ll = ds.getInstances("EMPLOYEEREACTSQL");
//    	ServiceInstance ss = ll.get(0);
    	
        this.webClient = WebClient.builder()
                .baseUrl("http://EMPLOYEEREACTSQL")
                .build();
    }

    
    @PostMapping("/register")
    public ResponseEntity<Employee> register(
            @RequestBody Employee employee) {

        Employee savedEmployee = webClient.post()
                .uri(URL + "/register")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(employee)
                .retrieve()
                .bodyToMono(Employee.class)
                .block();

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedEmployee);
    }

  
    @PostMapping("/login")
    public ResponseEntity<Employee> login(
            @RequestBody LoginRequest request) {

        Employee employee = webClient.post()
                .uri(URL + "/login")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .retrieve()
                .bodyToMono(Employee.class)
                .block();

        return ResponseEntity.ok(employee);
    }

   
    @GetMapping
    public ResponseEntity<List<Employee>> viewAll() {

        List<Employee> employees = webClient.get()
                .uri(URL)
                .retrieve()
                .bodyToMono(
                    new ParameterizedTypeReference<List<Employee>>() {}
                )
                .block();

        return ResponseEntity.ok(employees);
    }

   
    @GetMapping("/search")
    public ResponseEntity<List<Employee>> search(
            @RequestParam(required = false) String keyword) {

        List<Employee> employees = webClient.get()
                .uri(URL + "/search?keyword={keyword}", keyword)
                .retrieve()
                .bodyToMono(
                    new ParameterizedTypeReference<List<Employee>>() {}
                )
                .block();

        return ResponseEntity.ok(employees);
    }
  
   
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getById(
            @PathVariable Long id) {

        Employee employee = webClient.get()
                .uri(URL + "/{id}", id)
                .retrieve()
                .bodyToMono(Employee.class)
                .block();

        return ResponseEntity.ok(employee);
    }

  
    @PutMapping("/{id}")
    public ResponseEntity<Employee> update(
            @RequestBody Employee employee,
            @PathVariable Long id) {

        Employee updatedEmployee = webClient.put()
                .uri(URL + "/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(employee)
                .retrieve()
                .bodyToMono(Employee.class)
                .block();

        return ResponseEntity.ok(updatedEmployee);
    }

   
   
    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(
            @PathVariable Long id) {

        String response = webClient.delete()
                .uri(URL + "/{id}", id)
                .retrieve()
                .bodyToMono(String.class)
                .block();

        return ResponseEntity.ok(response);
    }
}