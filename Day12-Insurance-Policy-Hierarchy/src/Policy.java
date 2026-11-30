public abstract class Policy {
    private String policyNumber;
    private PolicyStatus status;

    public Policy(String policyNumber, PolicyStatus status) {
        setPolicyNumber(policyNumber);
        this.status = status;
    }

    public String getPolicyNumber() {
        return policyNumber;
    }

    public void setPolicyNumber(String policyNumber) {
        if (policyNumber == null || policyNumber.isBlank()) 
 // null checks for absence of an object; isBlank() checks for empty or whitespace-only strings.
            {
            throw new IllegalArgumentException("Invalid policy number");
        }
        this.policyNumber = policyNumber;
    }

    public PolicyStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyStatus status) {
        this.status = status;
    }

    public abstract double calculatePremium();
}