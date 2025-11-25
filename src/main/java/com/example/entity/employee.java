package com.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class employee {
	
	@Id
	private Integer empId;
	private String deptName;
	private String name;
	private String gender;
	private double salary;
	

}
