package com.demo.service;
import com.demo.repository.LocationRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.dto.EmployeeDto;
import com.demo.entity.Employee;
import com.demo.entity.Location;
import com.demo.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final LocationRepository locationRepository;
	
	@Autowired
	private EmployeeRepository employeeRepository;

    EmployeeService(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }
	
	public void saveEmployee(EmployeeDto dto) {
		Employee e = new Employee();
		BeanUtils.copyProperties(dto, e);
		employeeRepository.save(e);
		
		Location l = new Location();
		BeanUtils.copyProperties(dto, l);
		locationRepository.save(l);
		
		
		
	}

}
