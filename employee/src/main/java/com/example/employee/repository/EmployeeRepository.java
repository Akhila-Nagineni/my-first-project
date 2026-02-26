package com.example.employee.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.employee.entity.Employee;
import com.example.employee.entity.EmployeeResponse;

@Repository
public interface EmployeeRepository extends MongoRepository<Employee, Integer> {
	
	Optional<EmployeeResponse> findById(int id);

}
