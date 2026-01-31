package com.cg.EmployeeManagementsystem_boot_MVC.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cg.EmployeeManagementsystem_boot_MVC.Entity.Employee;
@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long>{
	

}
