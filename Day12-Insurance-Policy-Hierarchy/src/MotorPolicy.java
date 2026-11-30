public class MotorPolicy extends Policy {
    private double vehicleValue;

    public MotorPolicy(String policyNumber, PolicyStatus status,
                       double vehicleValue) {
        super(policyNumber, status);
        this.vehicleValue = vehicleValue;
    }

    @Override
    public double calculatePremium() {
        return vehicleValue * 0.05;
    }
}