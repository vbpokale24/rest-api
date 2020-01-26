package com.org.resources.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.org.persistence.model.Person;
import com.org.persistence.repository.PersonRepository;
import com.org.resources.controller.interfaces.IDeleteCustomerDelegate;

@RestController
@RequestMapping(value = "/personmanagement/v1")
public class DeleteCustomerDelegate implements IDeleteCustomerDelegate{

	@Autowired
	PersonRepository personRepository;
	
	
	@Override 
	@RequestMapping( value = "/person/{person_id}", method = RequestMethod.DELETE)
    public ResponseEntity<Person> deletePersonById(@PathVariable(value="person_id") final Integer person_id) {
		System.out.println("Delete ID-->" +person_id);
		personRepository.deleteById(person_id);
		return new ResponseEntity<Person>(HttpStatus.ACCEPTED);
	}
}
