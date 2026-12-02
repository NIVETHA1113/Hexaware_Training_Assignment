
public class NotifierDemo {
    public static void main(String[] args) {

        Notifier.notificationInfo();

        Notifier email = new EmailNotifier();
        email.sendNotification("Welcome to our CRM system!");
        email.notificationStatus();

        System.out.println();

        Notifier sms = new SmsNotifier();
        sms.sendNotification("Your customer profile is updated.");
        sms.notificationStatus();
    }
}
