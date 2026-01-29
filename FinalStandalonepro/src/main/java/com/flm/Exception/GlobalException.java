package com.flm.Exception;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.flm.dop.Exception_dpo;

@ControllerAdvice
public class GlobalException {
	@ExceptionHandler(exception=ProductNotFoundException.class)
public ResponseEntity handleProductNotFound(ProductNotFoundException ex)
{
	Exception_dpo err=new Exception_dpo(ex.getMessage(), new Date(),HttpStatus.NOT_FOUND.name());
	return new ResponseEntity<>(ex.getMessage(),HttpStatus.NOT_FOUND);
}
}
