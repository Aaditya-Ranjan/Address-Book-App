package com.bridgelabz.addressbookapp.service;

import com.bridgelabz.addressbookapp.dto.AddressBookDTO;
import com.bridgelabz.addressbookapp.model.AddressBook;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Section 2 - UC3
 * Service Implementation now stores AddressBook data in a
 * local in-memory List (ArrayList).
 * Data will be persisted to DB in future use cases.
 * All CURL calls - GET, GET by ID, POST, PUT, DELETE are supported.
 */
@Service
public class AddressBookServiceImpl implements IAddressBookService {

    // In-memory list to store address book data
    private final List<AddressBook> addressBookList = new ArrayList<>();

    // Auto-incrementing ID counter
    private final AtomicLong idCounter = new AtomicLong(1);

    /**
     * GET - Returns all contacts from the in-memory list
     */
    @Override
    public List<AddressBook> getAllContacts() {
        return addressBookList;
    }

    /**
     * GET by ID - Searches in-memory list by id
     */
    @Override
    public AddressBook getContactById(long id) {
        return addressBookList.stream()
                .filter(contact -> contact.getId() == id)
                .findFirst()
                .orElse(null);
    }

    /**
     * POST - Creates a new AddressBook entry from DTO
     * Assigns auto-incremented ID and adds to list
     */
    @Override
    public AddressBook createContact(AddressBookDTO dto) {
        AddressBook contact = new AddressBook(
                idCounter.getAndIncrement(),
                dto.getName(),
                dto.getPhoneNumber(),
                dto.getAddress()
        );
        addressBookList.add(contact);
        return contact;
    }

    /**
     * PUT - Finds contact by ID and updates name, phone and address
     */
    @Override
    public AddressBook updateContact(long id, AddressBookDTO dto) {
        for (AddressBook contact : addressBookList) {
            if (contact.getId() == id) {
                contact.setName(dto.getName());
                contact.setPhoneNumber(dto.getPhoneNumber());
                contact.setAddress(dto.getAddress());
                return contact;
            }
        }
        return null;
    }

    /**
     * DELETE - Removes contact with matching ID from list
     */
    @Override
    public void deleteContact(long id) {
        addressBookList.removeIf(contact -> contact.getId() == id);
    }
}
