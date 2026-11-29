import java.util.Scanner;

public class UtilityBillingCalculator {

    // Task 1: Calculate electricity bill using slabs
    public static double calculateBill(int units) {
        double bill = 0;

        if (units <= 100) {
            bill = units * 2.0;
        }
        else if (units <= 200) {
            bill = 100 * 2 + (units - 100) * 4.0;
        }
        else if (units <= 400) {
            bill = 100 * 2 + 100 * 4 
                   + (units - 200) * 6.0;
        }
        else {
            bill = 100 * 2 + 100 * 4 + 200 * 6
                   + (units - 400) * 8.0;
        }

        return bill;
    }
// Task 2: Determine fixed charge using switch expression
public static double getFixedCharge(String category) {

    double fixedCharge = switch (category.toLowerCase()) {
        case "domestic" -> 100;
        case "commercial" -> 250;
        case "industrial" -> 500;
        default -> -1;
    };

    return fixedCharge;
}
// Task 3: Apply late-payment surcharge and online-payment rebate
public static double calculateFinalBill(double totalBill,
                                        boolean latePayment,
                                        boolean onlinePayment) {
    double surcharge = 0;
    double rebate = 0;

    if (latePayment) {
        surcharge = totalBill * 0.05;
    }

    if (onlinePayment) {
        rebate = totalBill * 0.02;
    }

    // Multiplication has higher precedence than addition
    // and subtraction in surcharge and rebate calculations.
    // Addition and subtraction have equal precedence
    // and are evaluated from left to right.
    double finalBill = totalBill + surcharge - rebate;

    System.out.printf("Late Payment Surcharge: Rs. %.2f%n", surcharge);
    System.out.printf("Online Payment Rebate: Rs. %.2f%n", rebate);

    return finalBill;
}
// Task 4A: Generate a 12-month electricity statement
public static void generateMonthlyStatement(String category) {

    String[] months = {
        "Jan", "Feb", "Mar", "Apr",
        "May", "Jun", "Jul", "Aug",
        "Sep", "Oct", "Nov", "Dec"
    };

    int[] monthlyUnits = {
        120, 150, 180, 220, 350, 450,
        420, 380, 250, 200, 160, 140
    };

    double annualBill = 0;
    double fixedCharge = getFixedCharge(category);

    System.out.println("\n----- 12-Month Statement -----");

    System.out.println("Month\tUnits\tBill (Rs.)");

    for (int i = 0; i < 12; i++) {

        double bill = calculateBill(monthlyUnits[i])
                      + fixedCharge;

        annualBill += bill;

        System.out.println(months[i] + "\t" 
                         + monthlyUnits[i] + "\t" + bill);
    }

    System.out.println("Total Annual Bill: Rs. " + annualBill);
}
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter electricity units: ");
    int units = sc.nextInt();

    System.out.print("Enter consumer category: ");
    String category = sc.next();

    double fixedCharge = getFixedCharge(category);

    if (units < 0) {
        System.out.println("Invalid consumption units!");
    }
    else if (fixedCharge == -1) {
        System.out.println("Invalid consumer category!");
    }
    else {
        System.out.print("Is payment late? (true/false): ");
        boolean latePayment = sc.nextBoolean();

        System.out.print("Is payment online? (true/false): ");
        boolean onlinePayment = sc.nextBoolean();

        double bill = calculateBill(units);
        double totalBill = bill + fixedCharge;

        System.out.println("\n----- Electricity Bill -----");

        System.out.printf("Consumption Charge: Rs. %.2f%n", bill);
        System.out.printf("Fixed Charge: Rs. %.2f%n", fixedCharge);
        System.out.printf("Total Bill: Rs. %.2f%n", totalBill);

        double finalBill = calculateFinalBill(
            totalBill, latePayment, onlinePayment
        );

        System.out.printf("Final Bill: Rs. %.2f%n", finalBill);
    }

    sc.close();
}
}
