package com.cg.EmployeeManagementsystem_boot_MVC.Service;

import java.util.List;

import com.cg.EmployeeManagementsystem_boot_MVC.Entity.Employee;

public interface EmployeeService {
	
	public List<Employee> getAll();
	
	public Employee getEmployees(long id);
	
	public void saveEmployee(Employee e);
	
	public Employee updateEmployee(long id, Employee e);
	
	public void deleteEmployee(long id);
	

}
