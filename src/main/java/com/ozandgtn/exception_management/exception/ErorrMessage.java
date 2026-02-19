package com.ozandgtn.exception_management.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class ErorrMessage {

	private MessageType messageType;
	
	private String ofStatic;
	
	public String prepareErrorMessage() {
		StringBuilder builder = new StringBuilder();
		builder.append(messageType.getMessage());
		if (ofStatic != null) {
		    builder.append(" : " + ofStatic);
		}
		
		return builder.toString();
	}
	
	
}
