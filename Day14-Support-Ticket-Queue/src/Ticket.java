import java.time.LocalDateTime;
import java.util.Objects;

public class Ticket {
    private int ticketNumber;
    private String user;
    private String summary;
    private int priority;
    private LocalDateTime creationTime;
    private String category;
    private boolean resolved;

    public Ticket(int ticketNumber, String user, String summary,
                  int priority, LocalDateTime creationTime,
                  String category, boolean resolved) {
        this.ticketNumber = ticketNumber;
        this.user = user;
        this.summary = summary;
        this.priority = priority;
        this.creationTime = creationTime;
        this.category = category;
        this.resolved = resolved;
    }

    public int getTicketNumber() {
        return ticketNumber;
    }

    public String getUser() {
        return user;
    }

    public String getSummary() {
        return summary;
    }

    public int getPriority() {
        return priority;
    }

    public LocalDateTime getCreationTime() {
        return creationTime;
    }

    public String getCategory() {
        return category;
    }

    public boolean isResolved() {
        return resolved;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Ticket)) {
            return false;
        }

        Ticket other = (Ticket) obj;

        return this.user.equals(other.user)
                && this.summary.equals(other.summary);
    }

    @Override
    public int hashCode() {
        return Objects.hash(user, summary);
    }

    @Override
    public String toString() {
        return ticketNumber + " | " + user + " | " + summary
                + " | Priority: " + priority
                + " | " + creationTime
                + " | " + category
                + " | Resolved: " + resolved;
    }
}