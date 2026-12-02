import java.util.Locale;

public class Customer {

    private String name;
    private final String email;

    public Customer(String name, String email) {
        this.name = name;
        this.email = email.trim().toLowerCase(Locale.ROOT);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Customer)) {
            return false;
        }
// instanceof checks whether an object belongs to a particular type.
        Customer other = (Customer) obj;
        return this.email.equals(other.email);
    }

    @Override
    public int hashCode() {
        return email.hashCode();
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Email: " + email;
    }
}