package com.ozandgtn.exception_management.handler;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class ApiErorr<E> {

	private Integer status ; 
	
	private Exception<E> exception;
	
	
	
	
	
	
	
}
