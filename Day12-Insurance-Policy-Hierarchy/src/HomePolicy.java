public class HomePolicy extends Policy {
    private double propertyValue;

    public HomePolicy(String policyNumber, PolicyStatus status,
                      double propertyValue) {
        super(policyNumber, status);
        this.propertyValue = propertyValue;
    }

    @Override
    public double calculatePremium() {
        return propertyValue * 0.01;
    }
}