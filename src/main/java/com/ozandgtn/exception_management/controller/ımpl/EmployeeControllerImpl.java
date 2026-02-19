package com.ozandgtn.exception_management.controller.ımpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ozandgtn.exception_management.controller.IEmployeeController;
import com.ozandgtn.exception_management.dto.DtoEmployee;
import com.ozandgtn.exception_management.model.RootEntity;
import com.ozandgtn.exception_management.service.IEmployeeService;


@RestController
@RequestMapping("/rest/api/employee")
public class EmployeeControllerImpl extends BaseController implements IEmployeeController{

	@Autowired
	private IEmployeeService employeeService;
	
	
	@GetMapping("/list/{id}")
	@Override
	public RootEntity<DtoEmployee> findEmployeeById(@PathVariable(name = "id")   Long id) {
		return ok(employeeService.findEmployeeById(id));
	}

	
	


	

	
	
	

}
