package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;
import com.example.demo.repo.EmployeeRepository;






@Service
public class EmployeeService {

	private final EmployeeRepository repository;
	
	public EmployeeService(EmployeeRepository repository)
	{
		this.repository = repository;
	}
	
	public Employee saveEmployee(Employee employee)
	{
		return repository.save(employee);
	}
	
	public List<Employee> getAllEmployees() {
	    return repository.findAll();
	}
}