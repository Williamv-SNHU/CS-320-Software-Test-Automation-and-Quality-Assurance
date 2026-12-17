package ContactService;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    private ContactService service;
    private Contact contact;

    @BeforeEach
    public void setUp() {
        service = new ContactService();

        contact = new Contact(
            "12345", "John", "Smith",
            "5551234567", "123 Main Street"
        );
    }

    @Test
    public void testAddContact() {
        service.addContact(contact);

        assertEquals("John",
            service.getContact("12345").getFirstName());
    }

    @Test
    public void testAddMultipleContacts() {
        service.addContact(contact);

        Contact second = new Contact(
            "67890", "Jane", "Doe",
            "5559876543", "456 Oak Street"
        );

        service.addContact(second);

        assertEquals("John",
            service.getContact("12345").getFirstName());

        assertEquals("Jane",
            service.getContact("67890").getFirstName());
    }

    @Test
    public void testDuplicateContactId() {
        service.addContact(contact);

        Contact duplicate = new Contact(
            "12345", "Jane", "Doe",
            "5559876543", "456 Oak Street"
        );

        assertThrows(IllegalArgumentException.class,
            () -> service.addContact(duplicate));
        assertEquals("John", service.getContact("12345").getFirstName());
        assertEquals("Smith", service.getContact("12345").getLastName());
        assertEquals("5551234567", service.getContact("12345").getPhone());
        assertEquals("123 Main Street", service.getContact("12345").getAddress());
    }

    @Test
    public void testAddNullContact() {
        assertThrows(IllegalArgumentException.class,
            () -> service.addContact(null));
    }

    @Test
    public void testDeleteContact() {
        service.addContact(contact);
        service.deleteContact("12345");

        assertThrows(IllegalArgumentException.class,
            () -> service.getContact("12345"));
    }

    @Test
    public void testDeleteNonexistentContact() {
        assertThrows(IllegalArgumentException.class,
            () -> service.deleteContact("99999"));
    }

    @Test
    public void testUpdateFirstName() {
        service.addContact(contact);
        service.updateFirstName("12345", "Jane");

        assertEquals("Jane",
            service.getContact("12345").getFirstName());
    }

    @Test
    public void testUpdateLastName() {
        service.addContact(contact);
        service.updateLastName("12345", "Johnson");

        assertEquals("Johnson",
            service.getContact("12345").getLastName());
    }

    @Test
    public void testUpdatePhone() {
        service.addContact(contact);
        service.updatePhone("12345", "5559876543");

        assertEquals("5559876543",
            service.getContact("12345").getPhone());
    }

    @Test
    public void testUpdateAddress() {
        service.addContact(contact);
        service.updateAddress("12345", "456 Oak Street");

        assertEquals("456 Oak Street",
            service.getContact("12345").getAddress());
    }

    @Test
    public void testUpdateFirstNameForNonexistentContact() {
        assertThrows(IllegalArgumentException.class,
            () -> service.updateFirstName("99999", "Jane"));
    }

    @Test
    public void testContactIdRemainsUnchanged() {
        service.addContact(contact);
        service.updateFirstName("12345", "Jane");
        service.updatePhone("12345", "5559876543");

        assertEquals("12345",
            service.getContact("12345").getContactId());
    }

    @Test
    public void testUpdateFirstNameAtMaximum() {
        service.addContact(contact);
        service.updateFirstName("12345", "A".repeat(10));
        assertEquals("A".repeat(10), service.getContact("12345").getFirstName());
    }

    @Test
    public void testRejectFirstNameNull() {
        service.addContact(contact);
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("12345", null));
        assertEquals("John", service.getContact("12345").getFirstName());
    }

    @Test
    public void testRejectFirstNameTooLong() {
        service.addContact(contact);
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("12345", "A".repeat(11)));
        assertEquals("John", service.getContact("12345").getFirstName());
    }

    @Test
    public void testUpdateLastNameForNonexistentContact() {
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("99999", "B".repeat(10)));
    }

    @Test
    public void testUpdateLastNameAtMaximum() {
        service.addContact(contact);
        service.updateLastName("12345", "B".repeat(10));
        assertEquals("B".repeat(10), service.getContact("12345").getLastName());
    }

    @Test
    public void testRejectLastNameNull() {
        service.addContact(contact);
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("12345", null));
        assertEquals("Smith", service.getContact("12345").getLastName());
    }

    @Test
    public void testRejectLastNameTooLong() {
        service.addContact(contact);
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("12345", "B".repeat(11)));
        assertEquals("Smith", service.getContact("12345").getLastName());
    }

    @Test
    public void testUpdatePhoneForNonexistentContact() {
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("99999", "0123456789"));
    }

    @Test
    public void testUpdatePhoneAtMaximum() {
        service.addContact(contact);
        service.updatePhone("12345", "0123456789");
        assertEquals("0123456789", service.getContact("12345").getPhone());
    }

    @Test
    public void testRejectPhoneNull() {
        service.addContact(contact);
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("12345", null));
        assertEquals("5551234567", service.getContact("12345").getPhone());
    }

    @Test
    public void testRejectPhoneTooShort() {
        service.addContact(contact);
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("12345", "123456789"));
        assertEquals("5551234567", service.getContact("12345").getPhone());
    }

    @Test
    public void testRejectPhoneTooLong() {
        service.addContact(contact);
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("12345", "12345678901"));
        assertEquals("5551234567", service.getContact("12345").getPhone());
    }

    @Test
    public void testRejectPhoneNonDigit() {
        service.addContact(contact);
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("12345", "12345abcde"));
        assertEquals("5551234567", service.getContact("12345").getPhone());
    }

    @Test
    public void testUpdateAddressForNonexistentContact() {
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("99999", "A".repeat(30)));
    }

    @Test
    public void testUpdateAddressAtMaximum() {
        service.addContact(contact);
        service.updateAddress("12345", "A".repeat(30));
        assertEquals("A".repeat(30), service.getContact("12345").getAddress());
    }

    @Test
    public void testRejectAddressNull() {
        service.addContact(contact);
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("12345", null));
        assertEquals("123 Main Street", service.getContact("12345").getAddress());
    }

    @Test
    public void testRejectAddressTooLong() {
        service.addContact(contact);
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("12345", "A".repeat(31)));
        assertEquals("123 Main Street", service.getContact("12345").getAddress());
    }

    @Test
    public void testDeletingOneContactPreservesOthers() {
        service.addContact(contact);
        service.addContact(new Contact("67890", "Jane", "Doe", "5559876543", "Oak Street"));
        service.deleteContact("12345");
        assertThrows(IllegalArgumentException.class, () -> service.getContact("12345"));
        assertEquals("Jane", service.getContact("67890").getFirstName());
    }

    @Test
    public void testAddStoresDefensiveCopy() {
        service.addContact(contact);
        contact.setFirstName("Jane");
        assertEquals("John", service.getContact("12345").getFirstName());
    }

    @Test
    public void testGetReturnsDefensiveCopy() {
        service.addContact(contact);
        Contact snapshot = service.getContact("12345");
        snapshot.setFirstName("Jane");
        assertEquals("John", service.getContact("12345").getFirstName());
    }

    @Test
    public void testGetNonexistentContact() {
        assertThrows(IllegalArgumentException.class,
            () -> service.getContact("99999"));
    }
}