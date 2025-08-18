// Name: Liam Jones
// CS320 Project One
// ContactTest.java - Unit tests for Contact object

package yourpackage;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContactTest {

    // Success test case for creating a valid contact
    @Test
    void testCreateContactSuccess() {
        Contact contact = new Contact("12345", "Omar", "Toledo", "4802929112", "123 Main Street");
        assertNotNull(contact);
        assertEquals("12345", contact.getContactID());
        assertEquals("Omar", contact.getFirstName());
        assertEquals("Toledo", contact.getLastName());
        assertEquals("4802929112", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    // Failure: contact ID too long
    @Test
    void testCreateContactIdTooLongFails() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345678901", "Omar", "Toledo", "4802929112", "123 Main Street");
        });
    }

    // Failure: first name too long
    @Test
    void testCreateContactFirstNameTooLongFails() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "OmarTooLong", "Toledo", "4802929112", "123 Main Street");
        });
    }

    // Failure: last name is null
    @Test
    void testCreateContactLastNameNullFails() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Omar", null, "4802929112", "123 Main Street");
        });
    }

    // Failure: phone too short
    @Test
    void testCreateContactPhoneTooShortFails() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Omar", "Toledo", "48029", "123 Main Street");
        });
    }

    // Failure: address too long
    @Test
    void testCreateContactAddressTooLongFails() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Omar", "Toledo", "4802929112", "This address is way too long for the requirements");
        });
    }
}
