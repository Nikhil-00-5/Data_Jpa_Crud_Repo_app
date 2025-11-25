package com.example.service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.entity.employee;
import com.example.repository.empRepo;

@Service
public class empService {
	
	private empRepo emprepo;
	public empService(empRepo emprepo) {
		this.emprepo=emprepo;
	}
	
	public void saveEmployee() {
		employee e = new employee();
		e.setEmpId(4);
		e.setName("Rudra");
		e.setGender("Male");
		e.setDeptName("devOps");
		e.setSalary(80000.00);
		
		emprepo.save(e);
	}
	
	public void saveMaltipleEmp() {
		
		employee e2 = new employee();
		e2.setEmpId(6);
		e2.setName("Raghav");
		e2.setGender("Male");
		e2.setDeptName("devOps");
		e2.setSalary(70000.00);
		
		employee e3 = new employee();
		e3.setEmpId(5);
		e3.setName("Radha");
		e3.setGender("Female");
		e3.setDeptName("dev");
		e3.setSalary(65000.00);
			
		List<employee> empList = Arrays.asList(e2,e3);	
		emprepo.saveAll(empList);	
	}
	
	public void getEmp(int id) {
		Optional<employee> findById=emprepo.findById(id);
		if(findById.isPresent()) {
			employee emp =findById.get();
			System.out.println(emp);
		}
	}
	
	public void getEmps(){
		System.out.println("this is findAllById");
		List<Integer> empList = Arrays.asList(2,3);
		Iterable<employee> findAllById=emprepo.findAllById(empList);
		findAllById.forEach(System.out::println);
		
		
	}
	
    public void getAllEmps(){
		System.out.println("this is findAll");
		Iterable<employee> findAll=emprepo.findAll();
		findAll.forEach(System.out::println);
    }
    
    public void getEmpsByDept(String dept) {
    	List<employee> empsByDept = emprepo.findByDeptName(dept);
    	empsByDept.forEach(System.out::println);
    }
    
    public void getEmpsByGender(String gender) {
    	List<employee> findbygender = emprepo.findByGender(gender);
    	findbygender.forEach(System.out::println);
    }
    
    public void getEmpsByGenderAndDept(String gender,String dept) {
    	List<employee> byGenderAndDeptName = emprepo.findByGenderAndDeptName(gender, dept);
    	byGenderAndDeptName.forEach(System.out::println);
    }
    
    public void CoustomEmpById(int id) {
    	employee empbyId = emprepo.getEmpbyId(id);
    	System.out.println(empbyId);
    }
    
    public void CoustomAllEmpRecord() {
    	List<employee> allEmpRecord = emprepo.getAllEmpRecord();
    	allEmpRecord.forEach(System.out::println);
    }
    
    public String CostomInsert(Integer empId, String deptName, String name, String gender , double salary) {
    	emprepo.insertEmp(empId, deptName, name, gender, salary);
    	return "Costom Query Data inserted ";	
    }
    
    public String CostomUpdate(Integer empId , double salary) {
    	emprepo.updateEmp(empId, salary);
    	return " Costom Data Updated Successfully";
    }
	
	
	
	

}
