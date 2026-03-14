package com.datavision11.datavision11;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface Employeerepo extends JpaRepository<Employee, Integer> {

	Employee save(Employee employee);

	Employee findById(int id);

	Employee delete(int id);

}
