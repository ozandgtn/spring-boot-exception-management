package com.ozandgtn.exception_management.handler;

import java.net.Inet4Address;
import java.net.UnknownHostException;
import java.util.Date;
import com.ozandgtn.exception_management.handler.Exception;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import com.ozandgtn.exception_management.exception.BaseException;

@ControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(value = {BaseException.class})
	public ResponseEntity<ApiErorr> handleBaseException(BaseException exception , WebRequest request) {
		return ResponseEntity.badRequest().body(creatApiErorr(exception.getMessage(), request));
	}

	public <E> ApiErorr <E> creatApiErorr(E message  , WebRequest request){
		ApiErorr<E> apiErorr = new ApiErorr<>();
		apiErorr.setStatus(HttpStatus.BAD_REQUEST.value());
		Exception<E> exception = new Exception<>();
		exception.setCreateTime(new Date().toString());
		exception.setHostName(getHostName());
		exception.setPath(request.getDescription(false));
		exception.setMessage(message);
		
	
		apiErorr.setException(exception);
		
		return apiErorr;
	}
	
	private String getHostName() {
		try {
			return Inet4Address.getLocalHost().getHostName();
		} catch (UnknownHostException e) {
			System.out.println("HATA OLUŞTU " + e.getMessage());
		}
		
		return null;
	}
	
	
	
}
