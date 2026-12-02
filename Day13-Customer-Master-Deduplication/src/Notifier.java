public interface Notifier {

    void sendNotification(String message);

    default void notificationStatus() {
        System.out.println("Notification sent successfully!");
    }

    static void notificationInfo() {
        System.out.println("Welcome to Customer Notification System");
    }
}