package com.org.resources.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.org.resources.controller.interfaces.ICreateCustomerDelegate;
import com.org.service.business.interfaces.ICreateCustomerService;
import com.org.service.model.PersonResourceModel;

@RestController
@RequestMapping(value = "/personmanagement/v1")
public class CreateCustomerDelegate implements ICreateCustomerDelegate{

	@Autowired
	 private ICreateCustomerService createCustomerService;
	
	@Override 
	@RequestMapping( value = "/person", method = RequestMethod.POST)
    public ResponseEntity<PersonResourceModel> addPerson(@RequestBody final PersonResourceModel person) {
		PersonResourceModel personData  = createCustomerService.addPerson(person);
		return new ResponseEntity<PersonResourceModel>(personData,HttpStatus.CREATED);
	}
	
}
