package com.mx.PersonasIMSoftware.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.PersonasIMSoftware.Entities.Persons;
import com.mx.PersonasIMSoftware.Response.Response;
import com.mx.PersonasIMSoftware.Service.ImpPersons;

import jakarta.validation.Valid;

@RestController
@RequestMapping(path = "api")
@CrossOrigin("*")
public class ApiPersons {
	@Autowired
	private ImpPersons imp;

	// URL: http://localhost:9011/api/read
	@GetMapping(path = "read")
	public ResponseEntity<?> read() {
		try {
			return ResponseEntity.status(HttpStatus.OK).body(imp.listPersons());
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Ha ocurrido un error: " + e.getLocalizedMessage());
		}
	}
	
	// URL: http://localhost:9011/api/save
	@PostMapping("save")
	public ResponseEntity<?> save(@Valid @RequestBody Persons person){
		String message = imp.savePersons(person);
		Response res = new Response(message);
		if (message == "ok") {
			return ResponseEntity.status(HttpStatus.OK).body(res);
		}else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
		}
	}
}
