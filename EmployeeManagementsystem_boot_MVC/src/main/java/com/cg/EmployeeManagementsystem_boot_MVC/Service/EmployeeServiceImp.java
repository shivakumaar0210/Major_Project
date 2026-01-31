package com.cg.EmployeeManagementsystem_boot_MVC.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.EmployeeManagementsystem_boot_MVC.Entity.Employee;
import com.cg.EmployeeManagementsystem_boot_MVC.Repository.EmployeeRepository;

@Service
public class EmployeeServiceImp implements EmployeeService{
	@Autowired
	EmployeeRepository repo;

	@Override
	public List<Employee> getAll() {
		// TODO Auto-generated method stub
		List<Employee>list = repo.findAll();
		return list;
	}

	@Override
	public Employee getEmployees(long id) {
		// TODO Auto-generated method stub
		Employee e=repo.findById(id).get();
		return e;
	}

	@Override
	public void saveEmployee(Employee e) {
		// TODO Auto-generated method stub
		repo.save(e);
		
	}

	@Override
	public Employee updateEmployee(long id, Employee e) {
		// TODO Auto-generated method stub
		Employee e1=repo.findById(id).get();
		e1.setName(e.getName());
		e1.setDepartment(e.getDepartment());
		e1.setEmail(e.getEmail());
		e1.setId(e.getId());
		e1.setMob_num(e.getMob_num());
		repo.save(e1);
		return e1;
	}

	@Override
	public void deleteEmployee(long id) {
		Employee e=repo.findById(id).get();
		repo.delete(e);
		// TODO Auto-generated method stub
		
	}

	
}
