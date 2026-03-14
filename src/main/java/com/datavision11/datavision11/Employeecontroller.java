package com.datavision11.datavision11;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Employeecontroller {
@Autowired
 private Employeeservices es;

@PostMapping("/add")
public Employee saveEmployee(@RequestBody Employee employee) {
   return es.addEmployee(employee);
   }

@PutMapping("/update/{id}")
public Employee updateemployee(@PathVariable int id,Employee employee) {
	return es.updateEmployee(id, employee);
	
}
@GetMapping("/all")
public List<Employee> getallemployee(Employee employee) {
	return es.getallEmployee(employee);
	
}
@DeleteMapping("delete")
public String deleteemployee(@PathVariable int id) {
	 es.DeleteEmployee(id);
	 return "Emploee deleted Succesfully";
	
}
}
