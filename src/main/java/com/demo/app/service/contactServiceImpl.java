package com.demo.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.app.model.Contact;
import com.demo.app.repository.contactRepository;

@Service
public class contactServiceImpl implements contactService {
    
	@Autowired
	private contactRepository contactrepository;

	@Override
	public Contact save(Contact contact) {
		return contactrepository.save(contact);
	}

	@Override
	public List<Contact> getAll() {
		return contactrepository.findAll();
	}

	@Override
	public Contact getById(int id) {
		return contactrepository.findById(id).orElse(null);
	}

	@Override
	public Contact update(int id, Contact contact) {
		Contact existing = getById(id);

		existing.setName(contact.getName());
		existing.setEmail(contact.getEmail());
		existing.setContactNo(contact.getContactNo());

		return contactrepository.save(existing);
	}
	
	@Override
	public void delete(int id) {
		contactrepository.deleteById(id);	
	}
}
