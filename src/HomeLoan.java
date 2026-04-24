class HomeLoan extends LoanManager {
    private double propertyValue;

    public HomeLoan(String id, double amount, double rate, int duration,
                    String officer, String branch, double propertyValue) {
        super(id, "Home", amount, rate, duration, "Pending", officer, branch);
        this.propertyValue = propertyValue;
    }

    @Override
    double calculateInterest() {
        return getLoanAmount() * 0.08;
    }

    @Override
    boolean checkEligibility() {
        return propertyValue > getLoanAmount();
    }

    @Override
    void generateLoanReport() {
        System.out.println("Home Loan\n" + this);
    }

    @Override
    public String toString() {
        return super.toString() + "\nProperty Value: " + propertyValue;
    }
}