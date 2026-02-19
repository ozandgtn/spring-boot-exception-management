package com.ozandgtn.exception_management;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.ozandgtn.exception_management.dto.DtoEmployee;
import com.ozandgtn.exception_management.service.IEmployeeService;

@SpringBootTest
class ExceptionManagementApplicationTests {

	@Autowired
	private IEmployeeService employeeService;
	
	@BeforeEach
	public void beforeEach() {
		System.out.println("BEFORE EACH ÇALIŞTI");
	}
	
	
	
	@Test
	public void testFindEmployeeById() {
		DtoEmployee dtoEmployee = employeeService.findEmployeeById(2L);
		if (dtoEmployee!=null) {
			System.out.println("İSİM " + dtoEmployee.getName());
		}
	}
	
	@AfterEach
	public void afterEach() {
		System.out.println("AFTER EACH ÇALIŞTI");
	}

}
