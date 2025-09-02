package com.mx.PersonasIMSoftware.Service;

import java.util.List;

import com.mx.PersonasIMSoftware.Entities.Persons;

public interface IPersons {
	public String savePersons(Persons person);

	public List<Persons> listPersons() throws Exception;
}
