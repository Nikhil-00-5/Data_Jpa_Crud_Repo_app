package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.example.service.empService;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
		empService empservice = context.getBean(empService.class);
		
		//empservice.saveEmployee();
		//empservice.saveMaltipleEmp();
		//empservice.getEmp(3);
		//empservice.getEmps();
		//empservice.getAllEmps();
		//empservice.getEmpsByDept("dev");
		//empservice.getEmpsByGender("female");
		//empservice.getEmpsByGenderAndDept("Male","depOps");
		
		//empservice.CoustomAllEmpRecord();
		//empservice.CoustomEmpById(2);
		//empservice.CostomInsert(8,"devOps","Ram","Male",55000.00);
		//empservice.CostomUpdate(7,62000.00);
		
	}

}
