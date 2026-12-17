package ContactService;
import java.util.Objects;

public class Contact {

    private static final int MAX_ID_LENGTH = 10;
    private static final int MAX_NAME_LENGTH = 10;
    private static final int PHONE_LENGTH = 10;
    private static final int MAX_ADDRESS_LENGTH = 30;

    private final String contactId;
    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    public Contact(String contactId, String firstName,
                   String lastName, String phone, String address) {

        validateString(contactId, MAX_ID_LENGTH, "contact ID");

        this.contactId = contactId;
        setFirstName(firstName);
        setLastName(lastName);
        setPhone(phone);
        setAddress(address);
    }

    public String getContactId() {
        return contactId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public void setFirstName(String firstName) {
        validateString(firstName, MAX_NAME_LENGTH, "first name");
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        validateString(lastName, MAX_NAME_LENGTH, "last name");
        this.lastName = lastName;
    }

    public void setPhone(String phone) {
        if (phone == null || !phone.matches("[0-9]{" + PHONE_LENGTH + "}")) {
            throw new IllegalArgumentException("Invalid phone number");
        }
        this.phone = phone;
    }

    public void setAddress(String address) {
        validateString(address, MAX_ADDRESS_LENGTH, "address");
        this.address = address;
    }

    // Share the same length validation between construction and updates.
    private static void validateString(String value, int maxLen, String fieldName) {
        if (value == null || value.length() > maxLen) {
            throw new IllegalArgumentException("Invalid " + fieldName);
        }
    }

    // Contacts are identified by their immutable ID, not their editable fields.
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Contact contact = (Contact) other;
        return contactId.equals(contact.contactId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(contactId);
    }
}