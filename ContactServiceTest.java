
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    private ContactService service;

    @BeforeEach
    public void setUp() {
        service = new ContactService();
    }

    @Test
    public void testAddContact() {
        Contact contact = new Contact(
            "12345", "Erin", "Smith",
            "1234567890", "123 Main Street"
        );

        service.addContact(contact);

        assertNotNull(service.getContact("12345"));
        assertEquals("Erin",
            service.getContact("12345").getFirstName());
    }

    @Test
    public void testAddDuplicateContact() {
        Contact contact1 = new Contact(
            "12345", "Erin", "Smith",
            "1234567890", "123 Main Street"
        );

        Contact contact2 = new Contact(
            "12345", "Jane", "Jones",
            "9876543210", "456 Oak Street"
        );

        service.addContact(contact1);

        assertThrows(IllegalArgumentException.class,
            () -> service.addContact(contact2));
    }

    @Test
    public void testDeleteContact() {
        Contact contact = new Contact(
            "12345", "Erin", "Smith",
            "1234567890", "123 Main Street"
        );

        service.addContact(contact);
        service.deleteContact("12345");

        assertThrows(IllegalArgumentException.class,
            () -> service.getContact("12345"));
    }

    @Test
    public void testUpdateFirstName() {
        Contact contact = createContact();
        service.addContact(contact);

        service.updateFirstName("12345", "Jane");

        assertEquals("Jane",
            service.getContact("12345").getFirstName());
    }

    @Test
    public void testUpdateLastName() {
        Contact contact = createContact();
        service.addContact(contact);

        service.updateLastName("12345", "Jones");

        assertEquals("Jones",
            service.getContact("12345").getLastName());
    }

    @Test
    public void testUpdatePhone() {
        Contact contact = createContact();
        service.addContact(contact);

        service.updatePhone("12345", "9876543210");

        assertEquals("9876543210",
            service.getContact("12345").getPhone());
    }

    @Test
    public void testUpdateAddress() {
        Contact contact = createContact();
        service.addContact(contact);

        service.updateAddress("12345", "456 Oak Street");

        assertEquals("456 Oak Street",
            service.getContact("12345").getAddress());
    }

    private Contact createContact() {
        return new Contact(
            "12345", "Erin", "Smith",
            "1234567890", "123 Main Street"
        );
    }
}