import java.util.Locale;

public record CustomerRecord(String name, String email) {

    public CustomerRecord {
        email = email.trim().toLowerCase(Locale.ROOT);
    }
}