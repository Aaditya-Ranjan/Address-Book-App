package com.bridgelabz.addressbookapp.dto;

/**
 * Section 2 - UC1
 * AddressBook Data Transfer Object
 * Carries data between client and server for REST calls
 * Note: Kept simplistic as per assignment - full-fledged fields once layers are set
 */
public class AddressBookDTO {

    public String name;
    public String phoneNumber;
    public String address;

    // Default constructor
    public AddressBookDTO() {
    }

    // Parameterized constructor
    public AddressBookDTO(String name, String phoneNumber, String address) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "AddressBookDTO{"
                + "name='" + name + '\''
                + ", phoneNumber='" + phoneNumber + '\''
                + ", address='" + address + '\''
                + '}';
    }
}
