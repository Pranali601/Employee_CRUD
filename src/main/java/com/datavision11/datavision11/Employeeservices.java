package com.datavision11.datavision11;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Employeeservices {

	@Autowired
	Employeerepo e;
	
	public Employee addEmployee(Employee employee) {
		return e.save(employee);
	}
	
	public List<Employee>getallEmployee(Employee employee){
		return e.findAll();
		
	}
	public Employee updateEmployee(int id,Employee employee) {
        Employee existing = e.findById(id);
        
		if(existing!=null) {
			existing.setName(employee.getName());
			existing.setDepartment(employee.getDepartment());
			existing.setSalaray(employee.getSalaray());
			return e.save(existing);
		}
		return null;
		
	}
	public Employee DeleteEmployee(int id) {
		
		return e.delete(id);
	}
}
