package com.ozandgtn.exception_management.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor


public class RootEntity<T> {

	private boolean result;
	
	private String erorrMessage;
	
	private T  data ; 
	
	
	public static <T> RootEntity<T>  ok(T data){
		RootEntity<T> rootEntity = new RootEntity<T>();
		rootEntity.setData(data);
		rootEntity.setResult(true);
		rootEntity.setErorrMessage(null);		
		return rootEntity;
	}
	
	public static <T> RootEntity<T>  erorr(String erorrMessage){
		RootEntity<T> rootEntity = new RootEntity<T>();
		rootEntity.setData(null);
		rootEntity.setResult(false); 
		rootEntity.setErorrMessage(null);		
		return rootEntity;
	}
	
	
}
