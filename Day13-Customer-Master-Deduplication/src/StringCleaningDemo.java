import java.util.Locale;

public class StringCleaningDemo {

    public static String trimName(String name) {
        return name.trim();
    }

    public static String normalizeEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }

    public static void splitName(String fullName) {
        String[] names = fullName.trim().split("\\s+", 2);

        System.out.println("First Name: " + names[0]);

        if (names.length > 1) {
            System.out.println("Last Name: " + names[1]);
        }
    }

    public static String maskPhone(String phone) {
        return "******" + phone.substring(6);
    }

    public static void main(String[] args) {

        System.out.println("--- String Cleaning ---");

        System.out.println("Trimmed Name: " + trimName("  Asha  "));
        System.out.println("Normalized Email: " +
                normalizeEmail(" ASHA@GMAIL.COM "));

        splitName("Asha Sharma");

        System.out.println("Masked Phone: " + maskPhone("9876543210"));

        System.out.println("\n--- String Immutability ---");

        String original = "hello";
        String modified = original.toUpperCase();

        System.out.println("Original String: " + original);
        System.out.println("Modified String: " + modified);

        System.out.println("\n--- String Constant Pool ---");

        String s1 = "Java";
        String s2 = "Java";
        String s3 = new String("Java");

        System.out.println("s1 == s2: " + (s1 == s2));
        System.out.println("s1 == s3: " + (s1 == s3));
        System.out.println("s1.equals(s3): " + s1.equals(s3));
    }
}