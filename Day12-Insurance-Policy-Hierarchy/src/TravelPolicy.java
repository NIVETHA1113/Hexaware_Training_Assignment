public class TravelPolicy extends Policy {
    private int travelDays;

    public TravelPolicy(String policyNumber, PolicyStatus status,
                        int travelDays) {
        super(policyNumber, status);
        this.travelDays = travelDays;
    }

    @Override
    public double calculatePremium() {
        return travelDays * 200;
    }
}