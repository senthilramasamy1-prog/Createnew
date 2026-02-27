package com.example.demo.Controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.Employee;

@RestController
@CrossOrigin(origins="http://localhost:4200") // allow angular

public class EmployeeController {
	
	@GetMapping("/employees")
	
	public List<Employee> getEmployees()
	{
		return Arrays.asList(
				
				new Employee(1,"Senthil"),
				new Employee(2,"Hari"),
				new Employee(3,"Ramu"),
				new Employee(4,"Murugan"));
				

}
}
