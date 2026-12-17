package ContactService;
import static org.junit.jupiter.api.Assertions.*;

import java.lang.reflect.Modifier;
import org.junit.jupiter.api.Test;

public class ContactTest {

    @Test
    public void testValidContact() {
        Contact contact = new Contact(
            "12345", "John", "Smith",
            "5551234567", "123 Main Street"
        );

        assertEquals("12345", contact.getContactId());
        assertEquals("John", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("5551234567", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    @Test
    public void testNullContactId() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(null, "John", "Smith",
                        "5551234567", "123 Main Street");
        });
    }

    @Test
    public void testLongContactId() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345678901", "John", "Smith",
                        "5551234567", "123 Main Street");
        });
    }

    @Test
    public void testNullFirstName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", null, "Smith",
                        "5551234567", "123 Main Street");
        });
    }

    @Test
    public void testLongFirstName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Christopher", "Smith",
                        "5551234567", "123 Main Street");
        });
    }

    @Test
    public void testNullLastName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", null,
                        "5551234567", "123 Main Street");
        });
    }

    @Test
    public void testLongLastName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "WilliamsonX",
                        "5551234567", "123 Main Street");
        });
    }

    @Test
    public void testNullPhone() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "Smith",
                        null, "123 Main Street");
        });
    }

    @Test
    public void testShortPhone() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "Smith",
                        "123456789", "123 Main Street");
        });
    }

    @Test
    public void testLongPhone() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "Smith",
                        "12345678901", "123 Main Street");
        });
    }

    @Test
    public void testPhoneWithLetters() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "Smith",
                        "12345abcde", "123 Main Street");
        });
    }

    @Test
    public void testNullAddress() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "Smith",
                        "5551234567", null);
        });
    }

    @Test
    public void testLongAddress() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "John", "Smith",
                        "5551234567", "A".repeat(31));
        });
    }

    @Test
    public void testMaximumFieldLengths() {
        Contact contact = new Contact(
            "1234567890", "ABCDEFGHIJ", "ABCDEFGHIJ",
            "0123456789", "A".repeat(30)
        );

        assertEquals("1234567890", contact.getContactId());
        assertEquals("ABCDEFGHIJ", contact.getFirstName());
        assertEquals("ABCDEFGHIJ", contact.getLastName());
        assertEquals("A".repeat(30), contact.getAddress());
        assertEquals("0123456789", contact.getPhone());
    }

    @Test
    public void testUpdateFirstName() {
        Contact contact = createContact();
        contact.setFirstName("Jane");

        assertEquals("Jane", contact.getFirstName());
    }

    @Test
    public void testUpdateLastName() {
        Contact contact = createContact();
        contact.setLastName("Johnson");

        assertEquals("Johnson", contact.getLastName());
    }

    @Test
    public void testUpdatePhone() {
        Contact contact = createContact();
        contact.setPhone("5559876543");

        assertEquals("5559876543", contact.getPhone());
    }

    @Test
    public void testUpdateAddress() {
        Contact contact = createContact();
        contact.setAddress("456 Oak Street");

        assertEquals("456 Oak Street", contact.getAddress());
    }

    @Test
    public void testContactIdDoesNotChange() {
        Contact contact = createContact();
        contact.setFirstName("Jane");

        assertEquals("12345", contact.getContactId());
    }

    private Contact createContact() {
        return new Contact("12345", "John", "Smith",
                           "5551234567", "123 Main Street");
    }

    @Test
    public void testSetFirstNameAtMaximum() {
        Contact contact = createContact();
        contact.setFirstName("A".repeat(10));
        assertEquals("A".repeat(10), contact.getFirstName());
    }

    @Test
    public void testRejectFirstNameNull() {
        Contact contact = createContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
        assertEquals("John", contact.getFirstName());
    }

    @Test
    public void testRejectFirstNameTooLong() {
        Contact contact = createContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName("A".repeat(11)));
        assertEquals("John", contact.getFirstName());
    }

    @Test
    public void testSetLastNameAtMaximum() {
        Contact contact = createContact();
        contact.setLastName("B".repeat(10));
        assertEquals("B".repeat(10), contact.getLastName());
    }

    @Test
    public void testRejectLastNameNull() {
        Contact contact = createContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName(null));
        assertEquals("Smith", contact.getLastName());
    }

    @Test
    public void testRejectLastNameTooLong() {
        Contact contact = createContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName("B".repeat(11)));
        assertEquals("Smith", contact.getLastName());
    }

    @Test
    public void testSetPhoneAtMaximum() {
        Contact contact = createContact();
        contact.setPhone("0123456789");
        assertEquals("0123456789", contact.getPhone());
    }

    @Test
    public void testRejectPhoneNull() {
        Contact contact = createContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone(null));
        assertEquals("5551234567", contact.getPhone());
    }

    @Test
    public void testRejectPhoneTooShort() {
        Contact contact = createContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("123456789"));
        assertEquals("5551234567", contact.getPhone());
    }

    @Test
    public void testRejectPhoneTooLong() {
        Contact contact = createContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("12345678901"));
        assertEquals("5551234567", contact.getPhone());
    }

    @Test
    public void testRejectPhoneNonDigit() {
        Contact contact = createContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("12345abcde"));
        assertEquals("5551234567", contact.getPhone());
    }

    @Test
    public void testSetAddressAtMaximum() {
        Contact contact = createContact();
        contact.setAddress("A".repeat(30));
        assertEquals("A".repeat(30), contact.getAddress());
    }

    @Test
    public void testRejectAddressNull() {
        Contact contact = createContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
        assertEquals("123 Main Street", contact.getAddress());
    }

    @Test
    public void testRejectAddressTooLong() {
        Contact contact = createContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress("A".repeat(31)));
        assertEquals("123 Main Street", contact.getAddress());
    }

    @Test
    public void testContactIdIsPrivateFinalAndHasNoSetter() throws Exception {
        int modifiers = Contact.class.getDeclaredField("contactId").getModifiers();
        assertTrue(Modifier.isPrivate(modifiers));
        assertTrue(Modifier.isFinal(modifiers));
        assertThrows(NoSuchMethodException.class,
                () -> Contact.class.getMethod("setContactId", String.class));
    }

    @Test
    public void testContactsWithSameIdAreEqual() {
        Contact first = createContact();
        Contact second = new Contact("12345", "Jane", "Doe", "0123456789", "Oak Street");
        assertEquals(first, second);
        assertEquals(second, first);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    public void testContactEqualsItself() {
        Contact contact = createContact();
        assertEquals(contact, contact);
        assertTrue(contact.equals(contact));
    }

    @Test
    public void testContactDoesNotEqualNull() {
        assertFalse(createContact().equals(null));
    }

    @Test
    public void testContactDoesNotEqualDifferentType() {
        assertFalse(createContact().equals("12345"));
    }

    @Test
    public void testContactsWithDifferentIdsAreNotEqual() {
        Contact other = new Contact("67890", "John", "Smith", "5551234567", "123 Main Street");
        assertNotEquals(createContact(), other);
    }

    @Test
    public void testHashCodeRemainsStableAfterUpdate() {
        Contact contact = createContact();
        int originalHash = contact.hashCode();
        contact.setFirstName("Jane");
        assertEquals(originalHash, contact.hashCode());
    }
}