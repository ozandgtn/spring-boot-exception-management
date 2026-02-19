package com.ozandgtn.exception_management.controller;

import com.ozandgtn.exception_management.dto.DtoEmployee;
import com.ozandgtn.exception_management.model.RootEntity;

public interface IEmployeeController {

	
	public RootEntity<DtoEmployee> findEmployeeById(Long id);
}
