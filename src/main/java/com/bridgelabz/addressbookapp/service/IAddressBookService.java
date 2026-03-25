package com.bridgelabz.addressbookapp.service;

import com.bridgelabz.addressbookapp.dto.AddressBookDTO;
import com.bridgelabz.addressbookapp.model.AddressBook;

import java.util.List;

/**
 * Section 2 - UC2
 * Service Interface for Address Book operations
 * Defines contract for the service layer
 */
public interface IAddressBookService {

    List<AddressBook> getAllContacts();

    AddressBook getContactById(long id);

    AddressBook createContact(AddressBookDTO dto);

    AddressBook updateContact(long id, AddressBookDTO dto);

    void deleteContact(long id);
}
