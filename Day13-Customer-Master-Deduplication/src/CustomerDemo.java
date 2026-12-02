import java.util.HashSet;

public class CustomerDemo {
    public static void main(String[] args) {

        HashSet<Customer> customers = new HashSet<>();

        Customer c1 = new Customer("Asha", "asha@gmail.com");
        Customer c2 = new Customer("Asha", " ASHA@gmail.com ");
        Customer c3 = new Customer("Rahul", "rahul@gmail.com");
        Customer c4 = new Customer("Priya", "priya@gmail.com");
        Customer c5 = new Customer("Rahul", "RAHUL@gmail.com");

        customers.add(c1);
        customers.add(c2);
        customers.add(c3);
        customers.add(c4);
        customers.add(c5);

        System.out.println("Total customer records: 5");
        System.out.println("Unique customers: " + customers.size());
        System.out.println("Duplicates removed: " + (5 - customers.size()));

        System.out.println("\nUnique Customer Details:");

        for (Customer c : customers) {
            System.out.println(c);
        }
    }
} 