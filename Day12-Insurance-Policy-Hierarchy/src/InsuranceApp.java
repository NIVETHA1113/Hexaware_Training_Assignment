public class InsuranceApp {
    public static void main(String[] args) {
// Hold eight policies in an array of Policy and print each premium in a single loop (runtime polymorphism).
        Policy[] policies = {
            new MotorPolicy("M101", PolicyStatus.ACTIVE, 500000),
            new MotorPolicy("M102", PolicyStatus.DRAFT, 400000),
            new MotorPolicy("M103", PolicyStatus.ACTIVE, 600000),

            new HealthPolicy("H101", PolicyStatus.ACTIVE, 300000),
            new HealthPolicy("H102", PolicyStatus.LAPSED, 500000),
            new HealthPolicy("H103", PolicyStatus.ACTIVE, 200000),

            new TravelPolicy("T101", PolicyStatus.DRAFT, 10),
            new TravelPolicy("T102", PolicyStatus.CANCELLED, 15),
            new HomePolicy("HP101", PolicyStatus.ACTIVE, 2000000)
        };

        System.out.println("----- Insurance Policy Details -----");

        for (Policy p : policies) {
            System.out.println("Policy Number: " + p.getPolicyNumber());
            System.out.println("Status: " + p.getStatus());
            System.out.println("Premium: Rs. " + p.calculatePremium());
            System.out.println("--------------------------------");
        }
        System.out.println();

PremiumCollection.displayMonthlyCollection();

System.out.println();

PremiumCollection.displayBranchCollection();
    }
}