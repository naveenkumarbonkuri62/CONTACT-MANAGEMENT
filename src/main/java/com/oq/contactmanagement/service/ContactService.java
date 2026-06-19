package com.oq.contactmanagement.service;

import org.springframework.data.domain.Page;

import com.oq.contactmanagement.entity.Contact;

public interface ContactService {

    Contact saveContact(Contact contact);

    Page<Contact> getContacts(
            int pageNo,
            String keyword);

    Contact getContactById(Long id);

    Contact updateContact(Contact contact);

    void deleteContact(Long id);
}