package com.oq.contactmanagement.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.oq.contactmanagement.entity.Contact;

public interface ContactRepository extends JpaRepository<Contact, Long> {

    Page<Contact> findByNameContainingIgnoreCase(
            String keyword,
            Pageable pageable
    );
}