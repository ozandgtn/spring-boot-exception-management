package com.ozandgtn.exception_management.service.ımpl;

import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ozandgtn.exception_management.dto.DtoDepartment;
import com.ozandgtn.exception_management.dto.DtoEmployee;
import com.ozandgtn.exception_management.exception.BaseException;
import com.ozandgtn.exception_management.exception.ErorrMessage;
import com.ozandgtn.exception_management.exception.MessageType;
import com.ozandgtn.exception_management.model.Department;
import com.ozandgtn.exception_management.model.Employee;
import com.ozandgtn.exception_management.repository.EmployeeRepository;
import com.ozandgtn.exception_management.service.IEmployeeService;


@Service
public class EmployeeServiceImpl implements IEmployeeService {

	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Override
	public DtoEmployee findEmployeeById(Long id) {
		DtoEmployee dtoEmployee = new DtoEmployee();
		DtoDepartment dtoDepartment = new DtoDepartment();
	  Optional<Employee> optional =	 employeeRepository.findById(id);
		if (optional.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST,  id.toString()));
		}
		
		Employee employee = optional.get();
		Department department = employee.getDepartment();
		
		BeanUtils.copyProperties(employee, dtoEmployee);
		BeanUtils.copyProperties(department, dtoDepartment);
		
		dtoEmployee.setDepartment(dtoDepartment);
		
		return  dtoEmployee;
	}

	
	
	
	
	
}

