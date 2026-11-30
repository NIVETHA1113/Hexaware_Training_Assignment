public class PremiumCollection {

    public static void displayMonthlyCollection() {

        String[] regions = {"Chennai", "Bangalore", "Hyderabad"};

        int[][] premiums = {
            {10000, 15000, 20000},
            {12000, 18000, 22000},
            {8000, 14000, 16000}
        };

        int grandTotal = 0;

        System.out.println("----- Monthly Premium Collection -----");

        for (int i = 0; i < premiums.length; i++) {
            int total = 0;

            for (int j = 0; j < premiums[i].length; j++) {
                total += premiums[i][j];
            }

            System.out.println(regions[i] + ": Rs. " + total);
            grandTotal += total;
        }

        System.out.println("Grand Total: Rs. " + grandTotal);
    }

    public static void displayBranchCollection() {

    String[] regions = {"Chennai", "Bangalore", "Hyderabad"};

    int[][] branches = {
        {5000, 7000, 8000},
        {6000, 9000},
        {4000, 5000, 6000, 7000}
    };

    int grandTotal = 0;

    System.out.println("----- Branch Premium Collection -----");

    for (int i = 0; i < branches.length; i++) {
        int total = 0;

        for (int j = 0; j < branches[i].length; j++) {
            total += branches[i][j];
        }
// Jagged array: Each row can have a different number of elements.
// Use array[i].length to access the length of the current row.
        System.out.println(regions[i] + ": Rs. " + total);
        grandTotal += total;
    }

    System.out.println("Grand Total: Rs. " + grandTotal);
}
}