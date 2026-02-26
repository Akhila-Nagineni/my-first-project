package com.example.employee.service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.employee.entity.AddressResponse;
import com.example.employee.entity.EmployeeResponse;
import com.example.employee.feignClient.AddressClient;
import com.example.employee.repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	@Autowired
	public EmployeeRepository employeeRepo;
	
	@Autowired
	private AddressClient addressClient;
	
	@Autowired
	private ModelMapper mapper;

	public EmployeeResponse getEmployeeById(int id) {
//		Employee employee=employeeRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException
//				("User not found with id : " + id));
//		return employee;
		 Optional<EmployeeResponse> employee = employeeRepo.findById(id);
	        EmployeeResponse employeeResponse = mapper.map(employee, EmployeeResponse.class);

	        // Using FeignClient
	        ResponseEntity<AddressResponse> addressResponse = addressClient.getEmployeeAddressById(id);
	        employeeResponse.setAddressResponse(addressResponse.getBody());

	        return employeeResponse;
	}

}
