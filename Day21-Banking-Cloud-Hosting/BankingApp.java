public class BankingApp {

    public static void main(String[] args) {

        String customerName = "Nivetha";
        String accountNumber = "XXXX1234";

        double openingBalance = 25000;
        double deposit = 10000;
        double withdrawal = 5000;

        double closingBalance =
            openingBalance + deposit - withdrawal;

        System.out.println("===== BANK STATEMENT =====");
        System.out.println("Customer: " + customerName);
        System.out.println("Account: " + accountNumber);
        System.out.println("Opening Balance: " + openingBalance);
        System.out.println("Deposit: " + deposit);
        System.out.println("Withdrawal: " + withdrawal);
        System.out.println("Closing Balance: " + closingBalance);
        System.out.println("==========================");
    }
}