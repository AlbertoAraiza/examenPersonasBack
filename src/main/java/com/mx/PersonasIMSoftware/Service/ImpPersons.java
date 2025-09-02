package com.mx.PersonasIMSoftware.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mx.PersonasIMSoftware.Dao.PersonsDao;
import com.mx.PersonasIMSoftware.Entities.Persons;

@Service
public class ImpPersons implements IPersons {
	@Autowired
	private PersonsDao dao;
	private String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";

	@Override
	public String savePersons(Persons person) {
		String message = "";
		person.setName(person.getName().trim());
		person.setEmail(person.getEmail().trim());
		if (person.getName().isBlank() || person.getName().length() > 50) {
			message = "El nombre excede el tamaño máximo de 50 caracteres.";
		} else if (!person.getEmail().matches(emailRegex)) {
			message = "Formato de correo electrónico inválido.";
		}else {
			try {
				int result = dao.savePerson(person.getName(), person.getAge(), person.getEmail());
				if (result > 0) {
					message = "ok";
				} else {
					message = "Ha ocurrido un error";
				}
			} catch (Exception e) {
				message = "Ha ocurrido un error: " + e.getLocalizedMessage();
			}
		}
		return message;
	}

	@Override
	public List<Persons> listPersons() throws Exception {
		return dao.listPersons();
	}

}
