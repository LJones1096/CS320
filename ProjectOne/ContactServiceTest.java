// Name: Liam Jones
// CS320 Project One
// ContactServiceTest.java - Unit tests for ContactService

package yourpackage;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContactServiceTest {

    // Test adding a contact successfully
    @Test
    void testAddContactSuccess() {
        ContactService service = new ContactService();
        Contact contact = new Contact("001", "John", "Doe", "1234567890", "123 Elm St");
        service.addContact(contact);
        assertDoesNotThrow(() -> service.updateFirstName("001", "Jane"));
    }

    // Test adding duplicate contact ID
    @Test
    void testAddDuplicateContactFails() {
        ContactService service = new ContactService();
        Contact contact1 = new Contact("001", "John", "Doe", "1234567890", "123 Elm St");
        Contact contact2 = new Contact("001", "Jane", "Smith", "9876543210", "456 Oak St");
        service.addContact(contact1);
        assertThrows(IllegalArgumentException.class, () -> service.addContact(contact2));
    }

    // Test deleting a contact
    @Test
    void testDeleteContactSuccess() {
        ContactService service = new ContactService();
        Contact contact = new Contact("002", "Alice", "Brown", "1112223333", "789 Pine St");
        service.addContact(contact);
        service.deleteContact("002");
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("002", "0000000000"));
    }

    // Test deleting non-existent contact
    @Test
    void testDeleteNonexistentContactFails() {
        ContactService service = new ContactService();
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("999"));
    }

    // Test updating phone number
    @Test
    void testUpdatePhoneSuccess() {
        ContactService service = new ContactService();
        Contact contact = new Contact("003", "Bob", "Taylor", "2223334444", "123 Apple Rd");
        service.addContact(contact);
        service.updatePhone("003", "5556667777");
        assertEquals("5556667777", contact.getPhone());
    }
}
