package com.oq.contactmanagement.controller;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.oq.contactmanagement.entity.Contact;
import com.oq.contactmanagement.service.ContactService;

@Controller
public class ContactController {

    private final ContactService service;

    public ContactController(ContactService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(required = false) String keyword,
            Model model) {

        Page<Contact> contactPage =
                service.getContacts(page, keyword);

        model.addAttribute(
                "contacts",
                contactPage.getContent());

        model.addAttribute(
                "currentPage",
                page);

        model.addAttribute(
                "totalPages",
                contactPage.getTotalPages());

        model.addAttribute(
                "keyword",
                keyword);

        return "contacts";
    }

    @GetMapping("/add")
    public String addForm(Model model) {

        model.addAttribute(
                "contact",
                new Contact());

        return "add-contact";
    }

    @PostMapping("/save")
    public String save(
            @ModelAttribute Contact contact) {

        service.saveContact(contact);

        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String edit(
            @PathVariable Long id,
            Model model) {

        model.addAttribute(
                "contact",
                service.getContactById(id));

        return "edit-contact";
    }

    @PostMapping("/update")
    public String update(
            @ModelAttribute Contact contact) {

        service.updateContact(contact);

        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String delete(
            @PathVariable Long id) {

        service.deleteContact(id);

        return "redirect:/";
    }
}