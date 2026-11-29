public class PrimitiveCastingDemo {

    public static void main(String[] args) {

        // 1. Integer Division
        System.out.println("----- Integer Division -----");

        int a = 5;
        int b = 2;

        double wrongDivision = a / b;
        double correctDivision = (double) a / b;

        System.out.println("Incorrect: " + wrongDivision);
        System.out.println("Correct: " + correctDivision);


        // 2. Integer Overflow
        System.out.println("\n----- Integer Overflow -----");

        int maxValue = Integer.MAX_VALUE;

        int wrongOverflow = maxValue + 1;
        long correctOverflow = (long) maxValue + 1;

        System.out.println("Maximum int: " + maxValue);
        System.out.println("Incorrect: " + wrongOverflow);
        System.out.println("Correct: " + correctOverflow);


        // 3. Double to Int Casting
        System.out.println("\n----- Double to Int Casting -----");

        double bill = 950.75;

        int truncatedBill = (int) bill;
        int roundedBill = (int) Math.round(bill);

        System.out.println("Original Bill: " + bill);
        System.out.println("Truncated Bill: " + truncatedBill);
        System.out.println("Rounded Bill: " + roundedBill);
    }
}
