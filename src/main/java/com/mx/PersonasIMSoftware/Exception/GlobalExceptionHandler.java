package com.mx.PersonasIMSoftware.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.mx.PersonasIMSoftware.Response.Response;

@ControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<Response> handleNotReadableException(HttpMessageNotReadableException ex){
		System.out.println(ex.getMessage());
		Response res = new Response("Cuerpo invalido");
		if (ex.getMessage().contains("Cannot deserialize value of type `int`")) {
			res.setMessage("Edad invalida");
		}
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
	}
}
