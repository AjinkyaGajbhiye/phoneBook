package com.demo.app.service;

import java.util.List;

import com.demo.app.model.Contact;

public interface contactService {


	Contact save(Contact contact);

	List<Contact> getAll();

	Contact getById(int id);

	Contact update(int id, Contact contact);

	void delete(int id);

}
