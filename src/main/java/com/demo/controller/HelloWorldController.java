package com.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {
	@GetMapping("/message")
public String getMessage() {
	return "hello world i am vishal";
}
@PostMapping("/employee")
public EmployeeResponse createEmployee(
        @RequestBody EmployeeRequest request) {

    Employee employee = service.save(request);

    kafkaProducer.send(
        "employee-topic",
        employee.getEmail());

    return new EmployeeResponse(employee);
}
}
