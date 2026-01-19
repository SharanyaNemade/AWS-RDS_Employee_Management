package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;



@RestController
@RequestMapping("/employees")
public class EmployeeController {
	

	private final EmployeeService service;
	
	
	public EmployeeController(EmployeeService service)
	{
		this.service = service;
	}
	
	
	
	@GetMapping
	public List<Employee> getAllEmployees() {
	    return service.getAllEmployees();
	}
	
	@PostMapping
	public Employee createEmployee(@RequestBody Employee employee) {
	    return service.saveEmployee(employee);
	}
	
}