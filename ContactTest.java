
package contactservice;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ContactTest {

    @Test
    void testValidContactCreation() {
        Contact contact = new Contact(
            "123456", "Ethan", "Motquin",
            "1234567890", "123 Main Street"
        );

        assertEquals("123456", contact.getContactId());
        assertEquals("Ethan", contact.getFirstName());
        assertEquals("Motquin", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    @Test
    void testContactIdValidation() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact(null, "John", "Smith", "1234567890", "123 Main St"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345678901", "John", "Smith", "1234567890", "123 Main St"));
    }

    @Test
    void testFirstNameValidation() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("123", null, "Smith", "1234567890", "123 Main St"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("123", "Christopher", "Smith", "1234567890", "123 Main St"));
    }

    @Test
    void testLastNameValidation() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("123", "John", null, "1234567890", "123 Main St"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("123", "John", "Longlastname", "1234567890", "123 Main St"));
    }

    @Test
    void testPhoneValidation() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("123", "John", "Smith", null, "123 Main St"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("123", "John", "Smith", "123456789", "123 Main St"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("123", "John", "Smith", "12345678901", "123 Main St"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("123", "John", "Smith", "12345abc90", "123 Main St"));
    }

    @Test
    void testAddressValidation() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("123", "John", "Smith", "1234567890", null));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("123", "John", "Smith", "1234567890",
                "1234567890123456789012345678901"));
    }

    @Test
    void testContactIdCannotBeChanged() {
        Contact contact = new Contact(
            "123456", "John", "Smith", "1234567890", "123 Main St"
        );

        assertEquals("123456", contact.getContactId());
    }

    @Test
    void testUpdateContactFields() {
        Contact contact = new Contact(
            "123456", "John", "Smith", "1234567890", "123 Main St"
        );

        contact.setFirstName("Ethan");
        contact.setLastName("Jones");
        contact.setPhone("9876543210");
        contact.setAddress("456 Oak Street");

        assertEquals("Ethan", contact.getFirstName());
        assertEquals("Jones", contact.getLastName());
        assertEquals("9876543210", contact.getPhone());
        assertEquals("456 Oak Street", contact.getAddress());
    }

    @Test
    void testInvalidFirstNameUpdates() {
        Contact contact = createContact();

        assertThrows(IllegalArgumentException.class,
            () -> contact.setFirstName(null));

        assertThrows(IllegalArgumentException.class,
            () -> contact.setFirstName("Christopher"));
    }

    @Test
    void testInvalidLastNameUpdates() {
        Contact contact = createContact();

        assertThrows(IllegalArgumentException.class,
            () -> contact.setLastName(null));

        assertThrows(IllegalArgumentException.class,
            () -> contact.setLastName("Longlastname"));
    }

    @Test
    void testInvalidPhoneUpdates() {
        Contact contact = createContact();

        assertThrows(IllegalArgumentException.class,
            () -> contact.setPhone(null));

        assertThrows(IllegalArgumentException.class,
            () -> contact.setPhone("123456789"));

        assertThrows(IllegalArgumentException.class,
            () -> contact.setPhone("12345678901"));

        assertThrows(IllegalArgumentException.class,
            () -> contact.setPhone("12345abc90"));
    }

    @Test
    void testInvalidAddressUpdates() {
        Contact contact = createContact();

        assertThrows(IllegalArgumentException.class,
            () -> contact.setAddress(null));

        assertThrows(IllegalArgumentException.class,
            () -> contact.setAddress(
                "1234567890123456789012345678901"));
    }

    private Contact createContact() {
        return new Contact(
            "123456", "John", "Smith",
            "1234567890", "123 Main St"
        );
    }
}
