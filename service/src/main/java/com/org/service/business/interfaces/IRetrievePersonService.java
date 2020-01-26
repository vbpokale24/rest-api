package com.org.service.business.interfaces;

import java.util.List;

import com.org.service.model.PersonResourceModel;

public interface IRetrievePersonService {

	public PersonResourceModel getPersonById( Integer id);
	 public List<PersonResourceModel> getAllPerson();
}
