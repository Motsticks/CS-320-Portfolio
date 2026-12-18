
package contactservice;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ContactServiceTest {

    private ContactService service;
    private Contact contact;

    @BeforeEach
    void setUp() {
        service = new ContactService();
        contact = new Contact(
            "123456",
            "John",
            "Smith",
            "1234567890",
            "123 Main Street"
        );
    }

    @Test
    void testAddContact() {
        service.addContact(contact);

        assertEquals(1, service.getContactCount());
        assertEquals(contact, service.getContact("123456"));
    }

    @Test
    void testAddDuplicateContactId() {
        service.addContact(contact);

        Contact duplicate = new Contact(
            "123456",
            "Ethan",
            "Jones",
            "9876543210",
            "456 Oak Street"
        );

        assertThrows(IllegalArgumentException.class, () ->
            service.addContact(duplicate)
        );

        assertEquals(1, service.getContactCount());
    }

    @Test
    void testAddNullContact() {
        assertThrows(IllegalArgumentException.class, () ->
            service.addContact(null)
        );
    }

    @Test
    void testDeleteContact() {
        service.addContact(contact);
        service.deleteContact("123456");

        assertEquals(0, service.getContactCount());
    }

    @Test
    void testDeleteNonexistentContact() {
        assertThrows(IllegalArgumentException.class, () ->
            service.deleteContact("999999")
        );
    }

    @Test
    void testUpdateFirstName() {
        service.addContact(contact);
        service.updateFirstName("123456", "Ethan");

        assertEquals("Ethan",
            service.getContact("123456").getFirstName());
    }

    @Test
    void testUpdateLastName() {
        service.addContact(contact);
        service.updateLastName("123456", "Jones");

        assertEquals("Jones",
            service.getContact("123456").getLastName());
    }

    @Test
    void testUpdatePhone() {
        service.addContact(contact);
        service.updatePhone("123456", "9876543210");

        assertEquals("9876543210",
            service.getContact("123456").getPhone());
    }

    @Test
    void testUpdateAddress() {
        service.addContact(contact);
        service.updateAddress("123456", "456 Oak Street");

        assertEquals("456 Oak Street",
            service.getContact("123456").getAddress());
    }

    @Test
    void testUpdateNonexistentContact() {
        assertThrows(IllegalArgumentException.class, () ->
            service.updateFirstName("999999", "Ethan")
        );
    }
}
