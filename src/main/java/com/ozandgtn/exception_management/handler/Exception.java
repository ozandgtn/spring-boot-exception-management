package com.ozandgtn.exception_management.handler;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Exception<E> {

	private String hostName;
	
	private String path;
	
	private String createTime;
	
	private E message;
	
	
			
	
}
