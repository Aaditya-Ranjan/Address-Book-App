package com.bridgelabz.addressbookapp.controller;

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
 * Section 1 - UC2
 * REST Controller to demonstrate the various HTTP Methods
 * Uses ResponseEntity to return JSON Response
 * Test via CURL Commands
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

    // GET by ID - Fetch contact by id
    @GetMapping("/get/{id}")
    public ResponseEntity<String> getContactById(@PathVariable long id) {
        return ResponseEntity
                .ok("GET by ID: Contact with id " + id + " fetched successfully!");
    }

    // POST - Create a new contact
    @PostMapping("/create")
    public ResponseEntity<String> createContact(@RequestBody String contactData) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("POST: Contact created successfully! Data received: " + contactData);
    }

    // PUT - Update contact by id
    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateContact(@PathVariable long id,
                                                 @RequestBody String contactData) {
        return ResponseEntity
                .ok("PUT: Contact with id " + id + " updated successfully! Data: " + contactData);
    }

    // DELETE - Delete contact by id
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteContact(@PathVariable long id) {
        return ResponseEntity
                .ok("DELETE: Contact with id " + id + " deleted successfully!");
    }
}
