public class HealthPolicy extends Policy {
    private double coverageAmount;

    public HealthPolicy(String policyNumber, PolicyStatus status,
                        double coverageAmount) {
        super(policyNumber, status);
        this.coverageAmount = coverageAmount;
    }

    @Override
    public double calculatePremium() {
        return coverageAmount * 0.02;
    }
}
