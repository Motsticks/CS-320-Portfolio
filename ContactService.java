
package contactservice;

import java.util.HashMap;
import java.util.Map;

public class ContactService {

    private final Map<String, Contact> contacts = new HashMap<>();

    // Add a new contact
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }

        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("Contact ID already exists");
        }

        contacts.put(contact.getContactId(), contact);
    }

    // Delete a contact by ID
    public void deleteContact(String contactId) {
        if (!contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact not found");
        }

        contacts.remove(contactId);
    }

    // Update first name
    public void updateFirstName(String contactId, String firstName) {
        findContact(contactId).setFirstName(firstName);
    }

    // Update last name
    public void updateLastName(String contactId, String lastName) {
        findContact(contactId).setLastName(lastName);
    }

    // Update phone number
    public void updatePhone(String contactId, String phone) {
        findContact(contactId).setPhone(phone);
    }

    // Update address
    public void updateAddress(String contactId, String address) {
        findContact(contactId).setAddress(address);
    }

    // Find contact by ID
    private Contact findContact(String contactId) {
        Contact contact = contacts.get(contactId);

        if (contact == null) {
            throw new IllegalArgumentException("Contact not found");
        }

        return contact;
    }

    // Get a contact by ID
    public Contact getContact(String contactId) {
        return findContact(contactId);
    }

    // Get total number of contacts
    public int getContactCount() {
        return contacts.size();
    }
}
