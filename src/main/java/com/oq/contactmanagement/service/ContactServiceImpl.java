package com.oq.contactmanagement.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.oq.contactmanagement.entity.Contact;
import com.oq.contactmanagement.repository.ContactRepository;

@Service
public class ContactServiceImpl implements ContactService {

    private final ContactRepository repository;

    public ContactServiceImpl(ContactRepository repository) {
        this.repository = repository;
    }

    @Override
    public Contact saveContact(Contact contact) {
        return repository.save(contact);
    }

    @Override
    public Page<Contact> getContacts(
            int pageNo,
            String keyword) {

        int pageSize = 5;

        if (keyword != null && !keyword.isBlank()) {

            return repository.findByNameContainingIgnoreCase(
                    keyword,
                    PageRequest.of(pageNo - 1, pageSize)
            );
        }

        return repository.findAll(
                PageRequest.of(pageNo - 1, pageSize)
        );
    }

    @Override
    public Contact getContactById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Contact not found"));
    }

    @Override
    public Contact updateContact(Contact contact) {
        return repository.save(contact);
    }

    @Override
    public void deleteContact(Long id) {
        repository.deleteById(id);
    }
}