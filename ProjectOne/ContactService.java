// Name: Liam Jones
// CS320 Project One
// ContactService.java - Manages Contact objects

package yourpackage;

import java.util.HashMap;
import java.util.Map;

// Service class for storing and updating contacts
public class ContactService {
    private final Map<String, Contact> contacts = new HashMap<>();

    // Add a contact if the ID is unique
    public void addContact(Contact contact) {
        if (contacts.containsKey(contact.getContactID())) {
            throw new IllegalArgumentException("Contact ID already exists.");
        }
        contacts.put(contact.getContactID(), contact);
    }

    // Delete contact by ID
    public void deleteContact(String contactID) {
        if (!contacts.containsKey(contactID)) {
            throw new IllegalArgumentException("Contact not found.");
        }
        contacts.remove(contactID);
    }

    // Update first name
    public void updateFirstName(String contactID, String firstName) {
        Contact contact = contacts.get(contactID);
        if (contact == null) {
            throw new IllegalArgumentException("Contact not found.");
        }
        contact.setFirstName(firstName);
    }

    // Update last name
    public void updateLastName(String contactID, String lastName) {
        Contact contact = contacts.get(contactID);
        if (contact == null) {
            throw new IllegalArgumentException("Contact not found.");
        }
        contact.setLastName(lastName);
    }

    // Update phone number
    public void updatePhone(String contactID, String phone) {
        Contact contact = contacts.get(contactID);
        if (contact == null) {
            throw new IllegalArgumentException("Contact not found.");
        }
        contact.setPhone(phone);
    }

    // Update address
    public void updateAddress(String contactID, String address) {
        Contact contact = contacts.get(contactID);
        if (contact == null) {
            throw new IllegalArgumentException("Contact not found.");
        }
        contact.setAddress(address);
    }
}
