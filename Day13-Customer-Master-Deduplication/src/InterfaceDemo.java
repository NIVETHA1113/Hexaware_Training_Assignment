public class InterfaceDemo {

    public static void main(String[] args) {
        CustomerValidator validator = (email) -> email.contains("@");

        System.out.println("Valid Email: " +
                validator.validate("asha@gmail.com"));

        System.out.println("Valid Email: " +
                validator.validate("ashagmail.com"));
    }
}