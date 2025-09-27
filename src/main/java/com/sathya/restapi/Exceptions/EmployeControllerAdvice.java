package com.sathya.restapi.Exceptions;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.sathya.restapi.models.APIErrorResponse;
@RestControllerAdvice
public class EmployeControllerAdvice {
	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<APIErrorResponse>handleNotFound(EmployeeNotFoundException ex){
		APIErrorResponse apiErrorResponse=new APIErrorResponse();
		apiErrorResponse.setStatuscode(HttpStatus.NOT_FOUND.value());
		apiErrorResponse.setMessage(ex.getMessage());
		apiErrorResponse.setDateTime(LocalDateTime.now());

		return ResponseEntity.status(HttpStatus.NOT_FOUND) 
				.header("error info", "the employee not Found")
				.body(apiErrorResponse);
		
		
	}
	@ExceptionHandler(IllegalDepartmentArgumentException.class)
	public ResponseEntity<APIErrorResponse>handleNotFound(IllegalDepartmentArgumentException ex){
		APIErrorResponse apiErrorResponse=new APIErrorResponse();
		apiErrorResponse.setStatuscode(HttpStatus.BAD_REQUEST.value());
		apiErrorResponse.setMessage(ex.getMessage());
		apiErrorResponse.setDateTime(LocalDateTime.now());

		return ResponseEntity.status(HttpStatus.BAD_REQUEST) 
				.header("error info", "Invalid MethodArgument")
				.body(apiErrorResponse);
		
		

	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String,String>> handleNotFound(MethodArgumentNotValidException ex){
		Map<String,String> errorMessage = new HashMap<>();
		
		//collect the field errors
	ex.getBindingResult()
	.getAllErrors()
	.forEach(error->{
		String fieldName=((FieldError)error).getField();
		String Message=error.getDefaultMessage();
		errorMessage.put(fieldName,Message);
	});
	return ResponseEntity.status(HttpStatus.BAD_REQUEST)
			.header("error info", "validations are fail")
			.body(errorMessage);
	
		
	}
		
		
		

		
}

