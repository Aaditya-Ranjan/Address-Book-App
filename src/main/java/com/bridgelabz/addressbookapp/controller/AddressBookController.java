package com.bridgelabz.addressbookapp.controller;

import com.bridgelabz.addressbookapp.dto.AddressBookDTO;
import com.bridgelabz.addressbookapp.model.AddressBook;
import com.bridgelabz.addressbookapp.service.IAddressBookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Section 2 - UC2 (updated)
 * Controller now delegates all model management to Service layer
 * @Autowired injects IAddressBookService via Dependency Injection
 */
@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    @Autowired
    private IAddressBookService addressBookService;

    // GET - Fetch all contacts
    @GetMapping("/")
    public ResponseEntity<List<AddressBook>> getAllContacts() {
        List<AddressBook> contacts = addressBookService.getAllContacts();
        return ResponseEntity.ok(contacts);
    }

    // GET by ID - Fetch contact by id
    @GetMapping("/get/{id}")
    public ResponseEntity<AddressBook> getContactById(@PathVariable long id) {
        AddressBook contact = addressBookService.getContactById(id);
        return ResponseEntity.ok(contact);
    }

    // POST - Create a new contact
    @PostMapping("/create")
    public ResponseEntity<AddressBook> createContact(@RequestBody AddressBookDTO dto) {
        AddressBook contact = addressBookService.createContact(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(contact);
    }

    // PUT - Update contact by id
    @PutMapping("/update/{id}")
    public ResponseEntity<AddressBook> updateContact(@PathVariable long id,
                                                      @RequestBody AddressBookDTO dto) {
        AddressBook contact = addressBookService.updateContact(id, dto);
        return ResponseEntity.ok(contact);
    }

    // DELETE - Delete contact by id
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteContact(@PathVariable long id) {
        addressBookService.deleteContact(id);
        return ResponseEntity.ok("Contact with id " + id + " deleted successfully!");
    }
}
