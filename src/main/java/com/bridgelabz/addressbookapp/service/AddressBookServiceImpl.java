package com.bridgelabz.addressbookapp.service;

import com.bridgelabz.addressbookapp.dto.AddressBookDTO;
import com.bridgelabz.addressbookapp.model.AddressBook;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Section 2 - UC2
 * Service Implementation for Address Book
 * Controller delegates model management to this layer
 * Note: Not storing data yet - that comes in UC3 (UC5 overall)
 */
@Service
public class AddressBookServiceImpl implements IAddressBookService {

    @Override
    public List<AddressBook> getAllContacts() {
        return List.of(new AddressBook(1, "Sample Name", "9999999999", "Sample Address"));
    }

    @Override
    public AddressBook getContactById(long id) {
        return new AddressBook(id, "Sample Name", "9999999999", "Sample Address");
    }

    @Override
    public AddressBook createContact(AddressBookDTO dto) {
        return new AddressBook(1, dto.getName(), dto.getPhoneNumber(), dto.getAddress());
    }

    @Override
    public AddressBook updateContact(long id, AddressBookDTO dto) {
        return new AddressBook(id, dto.getName(), dto.getPhoneNumber(), dto.getAddress());
    }

    @Override
    public void deleteContact(long id) {
        // Storage not implemented yet - comes in UC5 (S2-UC3)
    }
}
