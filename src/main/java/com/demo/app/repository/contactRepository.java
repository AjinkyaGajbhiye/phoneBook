package com.demo.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.app.model.Contact;

public interface contactRepository extends JpaRepository<Contact, Integer> {

}
