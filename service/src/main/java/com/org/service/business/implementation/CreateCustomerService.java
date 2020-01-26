package com.org.service.business.implementation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.org.persistence.model.Person;
import com.org.persistence.repository.PersonRepository;
import com.org.service.business.interfaces.ICreateCustomerService;
import com.org.service.business.utils.MapSourceObjectToTargetObject;
import com.org.service.model.PersonResourceModel;

@Service
public class CreateCustomerService implements ICreateCustomerService{

	@Autowired
	private MapSourceObjectToTargetObject mapSourceObjectToTargetObject;
	
	@Autowired
	PersonRepository personRepository;
	
	@Override
	public PersonResourceModel addPerson(PersonResourceModel person) {
		Person personEntity = mapSourceObjectToTargetObject.mapResource(person, Person.class);
		 Person personResult = personRepository.save(personEntity);
		 return mapSourceObjectToTargetObject.mapResource(personResult,PersonResourceModel.class);
	}

}
