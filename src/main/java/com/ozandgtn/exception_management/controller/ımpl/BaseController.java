package com.ozandgtn.exception_management.controller.ımpl;

import com.ozandgtn.exception_management.model.RootEntity;

public class BaseController {

	public <T> RootEntity<T> ok(T data){
		return  RootEntity.ok(data);
	}
	
	
    public <T> RootEntity<T> erorr(String erorrMessage){
		return  RootEntity.erorr(erorrMessage);
	}
	
}
