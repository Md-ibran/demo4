package com.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.demo.dto.EmployeeDto;
import com.demo.entity.Employee;
import com.demo.repository.EmployeeRepository;
import com.demo.repository.LocationRepository;
import com.demo.service.EmployeeService;

@Controller
public class Employeecontroller {

	
	@Autowired
	private EmployeeService employeeService;
	
	@Autowired
	private LocationRepository locationRepository;

    
	
	@RequestMapping("/view")
	private String viewEmployee(Employee employee) {
		return "registration";
		
	}
	
	@RequestMapping("/save")
	private String saveEmployee(
			EmployeeDto dto,
			ModelMap model) {
		model.addAttribute("bsg", "Data Successfully Saved");
		employeeService.saveEmployee(dto);
		return "registration";
		
	}

}
