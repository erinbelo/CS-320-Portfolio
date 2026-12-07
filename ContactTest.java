import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactTest {

    private ContactService service;

    @BeforeEach
    public void setUp() {
        service = new ContactService();
    }

    @Test
    public void testAddContact() {
        Contact contact = new Contact(
            "12345", "Erin", "Smith", "1234567890", "123 Main Street"
        );

        service.addContact(contact);

        assertEquals(contact, service.getContact("12345"));
    }

    @Test
    public void testAddDuplicateContact() {
        Contact contact1 = new Contact(
            "12345", "Erin", "Smith", "1234567890", "123 Main Street"
        );

        Contact contact2 = new Contact(
            "12345", "Jane", "Jones", "9876543210", "456 Oak Street"
        );

        service.addContact(contact1);

        assertThrows(IllegalArgumentException.class, () ->
            service.addContact(contact2));
    }

    @Test
    public void testAddNullContact() {
        assertThrows(IllegalArgumentException.class, () ->
            service.addContact(null));
    }

    @Test
    public void testDeleteContact() {
        Contact contact = new Contact(
            "12345", "Erin", "Smith", "1234567890", "123 Main Street"
        );

        service.addContact(contact);
        service.deleteContact("12345");

        assertThrows(IllegalArgumentException.class, () ->
            service.getContact("12345"));
    }

    @Test
    public void testDeleteInvalidContact() {
        assertThrows(IllegalArgumentException.class, () ->
            service.deleteContact("99999"));
    }

    @Test
    public void testUpdateFirstName() {
        service.addContact(new Contact(
            "12345", "Erin", "Smith", "1234567890", "123 Main Street"
        ));

        service.updateFirstName("12345", "Jane");

        assertEquals("Jane", service.getContact("12345").getFirstName());
    }

    @Test
    public void testUpdateLastName() {
        service.addContact(new Contact(
            "12345", "Erin", "Smith", "1234567890", "123 Main Street"
        ));

        service.updateLastName("12345", "Jones");

        assertEquals("Jones", service.getContact("12345").getLastName());
    }

    @Test
    public void testUpdatePhone() {
        service.addContact(new Contact(
            "12345", "Erin", "Smith", "1234567890", "123 Main Street"
        ));

        service.updatePhone("12345", "9876543210");

        assertEquals("9876543210", service.getContact("12345").getPhone());
    }

    @Test
    public void testUpdateAddress() {
        service.addContact(new Contact(
            "12345", "Erin", "Smith", "1234567890", "123 Main Street"
        ));

        service.updateAddress("12345", "456 Oak Street");

        assertEquals("456 Oak Street", service.getContact("12345").getAddress());
    }

    @Test
    public void testUpdateInvalidContact() {
        assertThrows(IllegalArgumentException.class, () ->
            service.updateFirstName("99999", "Jane"));
    }

    @Test
    public void testInvalidSetterValues() {
        Contact contact = new Contact(
            "12345", "Erin", "Smith",
            "1234567890", "123 Main Street"
        );

        assertThrows(IllegalArgumentException.class,
            () -> contact.setFirstName(null));
        assertThrows(IllegalArgumentException.class,
            () -> contact.setFirstName("Christopher"));

        assertThrows(IllegalArgumentException.class,
            () -> contact.setLastName(null));
        assertThrows(IllegalArgumentException.class,
            () -> contact.setLastName("JohnsonSmith"));

        assertThrows(IllegalArgumentException.class,
            () -> contact.setPhone(null));
        assertThrows(IllegalArgumentException.class,
            () -> contact.setPhone("12345"));
        assertThrows(IllegalArgumentException.class,
            () -> contact.setPhone("123456789A"));

        assertThrows(IllegalArgumentException.class,
            () -> contact.setAddress(null));
        assertThrows(IllegalArgumentException.class,
            () -> contact.setAddress(
                "1234567890123456789012345678901"));
    }
}
