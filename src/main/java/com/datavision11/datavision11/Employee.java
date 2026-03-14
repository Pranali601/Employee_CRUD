package com.datavision11.datavision11;

public class Employee {
 int id;
 String name;
 String department;
 double salaray;
public Employee(int id, String name, String department, double salaray) {
	super();
	this.id = id;
	this.name = name;
	this.department = department;
	this.salaray = salaray;
}
/**
 * @return the id
 */
public int getId() {
	return id;
}
/**
 * @param id the id to set
 */
public void setId(int id) {
	this.id = id;
}
/**
 * @return the name
 */
public String getName() {
	return name;
}
/**
 * @param name the name to set
 */
public void setName(String name) {
	this.name = name;
}
/**
 * @return the department
 */
public String getDepartment() {
	return department;
}
/**
 * @param department the department to set
 */
public void setDepartment(String department) {
	this.department = department;
}
/**
 * @return the salaray
 */
public double getSalaray() {
	return salaray;
}
/**
 * @param salaray the salaray to set
 */
public void setSalaray(double salaray) {
	this.salaray = salaray;
}
@Override
public String toString() {
	return "Employee [id=" + id + ", name=" + name + ", department=" + department + ", salaray=" + salaray + "]";
}
 
	
}
