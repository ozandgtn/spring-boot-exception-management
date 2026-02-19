package com.ozandgtn.exception_management.service;

import com.ozandgtn.exception_management.dto.DtoEmployee;
import com.ozandgtn.exception_management.model.Employee;

public interface IEmployeeService {

	
	public DtoEmployee findEmployeeById(Long id);
}
