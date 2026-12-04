import java.time.LocalDateTime;
import java.util.*;

public class SupportTicketDemo {
    public static void main(String[] args) {

        LocalDateTime time = LocalDateTime.of(2026, 12, 4, 9, 0);

        List<Ticket> tickets = new ArrayList<>(Arrays.asList(
            new Ticket(101, "Arun", "Login issue", 3, time.plusMinutes(1), "Software", false),
            new Ticket(102, "Priya", "Network down", 5, time.plusMinutes(2), "Network", false),
            new Ticket(103, "Rahul", "Printer issue", 2, time.plusMinutes(3), "Hardware", true),
            new Ticket(104, "Arun", "Login issue", 3, time.plusMinutes(4), "Software", false),
            new Ticket(105, "Divya", "Password reset", 2, time.plusMinutes(5), "Software", true),
            new Ticket(106, "Kumar", "System crash", 5, time.plusMinutes(6), "Hardware", false),
            new Ticket(107, "Meena", "Slow internet", 3, time.plusMinutes(7), "Network", false),
            new Ticket(108, "Priya", "Network down", 5, time.plusMinutes(8), "Network", false),
            new Ticket(109, "Vijay", "Email issue", 4, time.plusMinutes(9), "Software", false),
            new Ticket(110, "Sneha", "Mouse issue", 1, time.plusMinutes(10), "Hardware", true),
            new Ticket(111, "Arun", "Email issue", 3, time.plusMinutes(11), "Software", false),
            new Ticket(112, "Rahul", "Monitor issue", 2, time.plusMinutes(12), "Hardware", false),
            new Ticket(113, "Divya", "VPN issue", 4, time.plusMinutes(13), "Network", false),
            new Ticket(114, "Kumar", "System crash", 5, time.plusMinutes(14), "Hardware", false),
            new Ticket(115, "Meena", "Software update", 2, time.plusMinutes(15), "Software", true),
            new Ticket(116, "Vijay", "WiFi issue", 4, time.plusMinutes(16), "Network", false),
            new Ticket(117, "Sneha", "Keyboard issue", 1, time.plusMinutes(17), "Hardware", true),
            new Ticket(118, "Priya", "Email issue", 3, time.plusMinutes(18), "Software", false),
            new Ticket(119, "Rahul", "Printer issue", 2, time.plusMinutes(19), "Hardware", true),
            new Ticket(120, "Arun", "VPN issue", 4, time.plusMinutes(20), "Network", false),
            new Ticket(121, "Divya", "Application error", 5, time.plusMinutes(21), "Software", false),
            new Ticket(122, "Kumar", "Battery issue", 2, time.plusMinutes(22), "Hardware", true),
            new Ticket(123, "Meena", "Slow internet", 3, time.plusMinutes(23), "Network", false),
            new Ticket(124, "Vijay", "Password reset", 1, time.plusMinutes(24), "Software", true),
            new Ticket(125, "Sneha", "Display issue", 3, time.plusMinutes(25), "Hardware", false),
            new Ticket(126, "Priya", "Server down", 5, time.plusMinutes(26), "Network", false),
            new Ticket(127, "Rahul", "Software update", 2, time.plusMinutes(27), "Software", true),
            new Ticket(128, "Divya", "VPN issue", 4, time.plusMinutes(28), "Network", false),
            new Ticket(129, "Kumar", "Disk failure", 5, time.plusMinutes(29), "Hardware", false),
            new Ticket(130, "Meena", "Login issue", 3, time.plusMinutes(30), "Software", false)
        ));

        // Task 1: Remove duplicate tickets

        System.out.println("Original ticket count: " + tickets.size());
    tickets.sort(Comparator.comparing(t -> t.getCreationTime()));
Set<Ticket> uniqueTickets = new LinkedHashSet<>(tickets);
System.out.println("Unique ticket count: " + uniqueTickets.size());
System.out.println("Duplicates removed: "
        + (tickets.size() - uniqueTickets.size()));
System.out.println("\nTickets after removing duplicates:");
uniqueTickets.forEach(t -> System.out.println(t));


// Task 2: Sort tickets

List<Ticket> sortedTickets = new ArrayList<>(uniqueTickets);

Comparator<Ticket> ticketComparator = Comparator
        .comparing((Ticket t) -> t.getPriority()).reversed()
        .thenComparing(t -> t.getCreationTime())
        .thenComparing(t -> t.getTicketNumber());

sortedTickets.sort(ticketComparator);

System.out.println("\nSorted Tickets:");

sortedTickets.forEach(t -> System.out.println(t));
// Task 3: Implement work queue using PriorityQueue

PriorityQueue<Ticket> workQueue = new PriorityQueue<>(ticketComparator);

workQueue.addAll(uniqueTickets);

System.out.println("\nProcessing Tickets based on Priority:");

while (!workQueue.isEmpty()) {
    Ticket t = workQueue.poll(); // removing the highest priority queue from the poll

    System.out.println("Processing Ticket: " + t.getTicketNumber()
            + " | Priority: " + t.getPriority()
            + " | Summary: " + t.getSummary());
}

// Task 4: Count tickets per category and user

Map<String, Integer> categoryCount = new HashMap<>();

for (Ticket t : uniqueTickets) {
    String category = t.getCategory();

    categoryCount.put(category,
            categoryCount.getOrDefault(category, 0) + 1);
}

System.out.println("\nTickets per Category:");

categoryCount.forEach((category, count) ->
        System.out.println(category + ": " + count));

        // counting using tree map
        Map<String, Integer> userCount = new TreeMap<>();

for (Ticket t : uniqueTickets) {
    String user = t.getUser();

    userCount.put(user,
            userCount.getOrDefault(user, 0) + 1);
}

System.out.println("\nTickets per User:");

userCount.forEach((user, count) ->
        System.out.println(user + ": " + count));

        // Task 5: Remove resolved tickets using Iterator

System.out.println("\nBefore removing resolved tickets: "
        + uniqueTickets.size());

Iterator<Ticket> iterator = uniqueTickets.iterator();

while (iterator.hasNext()) {
    Ticket t = iterator.next();

    if (t.isResolved()) {
        System.out.println("Removing Ticket: " + t.getTicketNumber());
        iterator.remove();
    }
}

System.out.println("\nRemaining ticket count: " + uniqueTickets.size());

System.out.println("\nUnresolved Tickets:");

uniqueTickets.forEach(t -> System.out.println(t));

    }
}