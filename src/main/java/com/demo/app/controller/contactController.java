package com.demo.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.app.model.Contact;
import com.demo.app.service.contactService;

@RestController
@RequestMapping("/api/contacts")
public class contactController {

	@Autowired
	private contactService contactservice;

	// Add new contact

	@PostMapping
	public Contact addContacts(@RequestBody Contact contact) {
		return contactservice.save(contact);
	}

	// Get All Data

	@GetMapping
	public List<Contact> getAllContacts() {
		return contactservice.getAll();
	}

	// Get By Id

	@GetMapping("/{id}")
	public Contact getContacts(@PathVariable int id) {
		return contactservice.getById(id);
	}

	// Update Contact

	@PutMapping("/{id}")
	public Contact updateContacts(@PathVariable int id, @RequestBody Contact contact) {
		return contactservice.update(id, contact);
	}
	
	// Delete Contact
	
	@DeleteMapping("/{id}")
	public String deleteContacts(@PathVariable int id) {
		contactservice.delete(id);
		return "Contact Deleted Succesfully";
	}
}
