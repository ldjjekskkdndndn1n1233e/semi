package com.kh.semi.exption;

import javax.security.auth.login.FailedLoginException;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.kh.semi.exption.model.dto.ErrorResponse;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
public class GlobalExptionHandler {

	@ExceptionHandler(DuplicateIdExcepion.class)
	public ResponseEntity<ErrorResponse> handleDuplicateId(DuplicateIdExcepion e){
		return ResponseEntity.badRequest().body(new ErrorResponse(400, e.getMessage(), null));


}
	@ExceptionHandler(FailedLoginException.class)
	public ResponseEntity<ErrorResponse> hadleFailInsertMember(FailedLoginException e){
		return ResponseEntity.badRequest().body(new ErrorResponse(400, e.getMessage(), null));
	}
	
	
}

