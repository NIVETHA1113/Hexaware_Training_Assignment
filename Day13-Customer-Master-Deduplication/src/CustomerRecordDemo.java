import java.util.HashSet;

public class CustomerRecordDemo {
    public static void main(String[] args) {

        CustomerRecord c1 = new CustomerRecord("Asha", "asha@gmail.com");
        CustomerRecord c2 = new CustomerRecord("Asha", " ASHA@gmail.com ");
        CustomerRecord c3 = new CustomerRecord("Rahul", "rahul@gmail.com");

        System.out.println("Customer 1: " + c1);
        System.out.println("Customer 2: " + c2);

        System.out.println("Are customers equal? " + c1.equals(c2));

        System.out.println("Customer 1 HashCode: " + c1.hashCode());
        System.out.println("Customer 2 HashCode: " + c2.hashCode());

        HashSet<CustomerRecord> customers = new HashSet<>();

        customers.add(c1);
        customers.add(c2);
        customers.add(c3);

        System.out.println("Total records: 3");
        System.out.println("Unique customers: " + customers.size());
        System.out.println("Duplicates removed: " + (3 - customers.size()));

        System.out.println("Customer Name: " + c1.name());
        System.out.println("Customer Email: " + c1.email());
    }
}