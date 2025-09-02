package com.mx.PersonasIMSoftware.Dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mx.PersonasIMSoftware.Entities.Persons;

import jakarta.transaction.Transactional;

@Repository
public interface PersonsDao extends JpaRepository<Persons, Integer> {
	@Modifying
	@Transactional
	@Query(nativeQuery = true, value = "INSERT INTO PERSONS VALUES (0, :NAME, :AGE, :EMAIL)")
	public int savePerson(@Param(value = "NAME") String name, @Param(value = "AGE") int age,
			@Param(value = "EMAIL") String email);

	@Query(nativeQuery = true, value = "SELECT * FROM PERSONS")
	public List<Persons> listPersons();
}
