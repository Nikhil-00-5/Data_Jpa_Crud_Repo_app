package com.example.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.transaction.annotation.Transactional;

import com.example.entity.employee;

public interface empRepo extends CrudRepository<employee, Integer> {
	
	@Query("from employee where empId = :id")
	public employee getEmpbyId(int id);
	
	@Query("from employee")
	public List<employee> getAllEmpRecord(); 
	
	@Modifying
    @Transactional
	@Query(value="insert into employee ( empId, deptName, name, gender, salary) values( :empId, :deptName, :name, :gender,  :salary)")
	public void insertEmp(Integer empId, String deptName, String name, String gender , double salary);
	
	@Modifying
	@Transactional
	@Query(value="update employee e set e.salary = :salary where e.empId = :empId")
	public void updateEmp(Integer empId, double salary);
	
   // select * from employee where emp_dept = :dept;
	public List<employee> findByDeptName(String dept); 
	
	// select * from employee where emp_gender = :gender
	public List<employee> findByGender(String gender);
	
	// select * from employee where emp_gender = :gender and emp_dept = :dept;
	public List<employee> findByGenderAndDeptName(String gender, String dept);
	
	

}
