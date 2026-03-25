package com.bridgelabz.addressbookapp.controller;

import com.bridgelabz.addressbookapp.dto.AddressBookDTO;
import com.bridgelabz.addressbookapp.model.AddressBook;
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

/**
 * Section 2 - UC1 (updated)
 * Controller now uses AddressBookDTO and AddressBook Model
 * Controller creates model directly (will be moved to Service layer in UC2)
 */
@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    // GET - Fetch all contacts
    @GetMapping("/")
    public ResponseEntity<String> getAllContacts() {
        return ResponseEntity
                .ok("GET: All Address Book contacts fetched successfully!");
    }

    // GET by ID - Returns AddressBook model
    @GetMapping("/get/{id}")
    public ResponseEntity<AddressBook> getContactById(@PathVariable long id) {
        AddressBook contact = new AddressBook(id, "Sample Name", "9999999999", "Sample Address");
        return ResponseEntity.ok(contact);
    }

    // POST - Accepts AddressBookDTO, returns AddressBook model
    @PostMapping("/create")
    public ResponseEntity<AddressBook> createContact(@RequestBody AddressBookDTO dto) {
        AddressBook contact = new AddressBook(1, dto.getName(), dto.getPhoneNumber(), dto.getAddress());
        return ResponseEntity.status(HttpStatus.CREATED).body(contact);
    }

    // PUT - Update contact by ID using DTO
    @PutMapping("/update/{id}")
    public ResponseEntity<AddressBook> updateContact(@PathVariable long id,
                                                      @RequestBody AddressBookDTO dto) {
        AddressBook contact = new AddressBook(id, dto.getName(), dto.getPhoneNumber(), dto.getAddress());
        return ResponseEntity.ok(contact);
    }

    // DELETE - Delete by ID
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteContact(@PathVariable long id) {
        return ResponseEntity
                .ok("DELETE: Contact with id " + id + " deleted successfully!");
    }
}
