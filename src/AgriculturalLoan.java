class AgriculturalLoan extends LoanManager {
    private double farmSize;

    public AgriculturalLoan(String id, double amount, double rate, int duration,
                            String officer, String branch, double farmSize) {
        super(id, "Agricultural", amount, rate, duration, "Pending", officer, branch);
        this.farmSize = farmSize;
    }

    @Override
    double calculateInterest() {
        return getLoanAmount() * 0.07;
    }

    @Override
    boolean checkEligibility() {
        return farmSize > 1;
    }

    @Override
    void generateLoanReport() {
        System.out.println("Agricultural Loan\n" + this);
    }

    @Override
    public String toString() {
        return super.toString() + "\nFarm Size: " + farmSize;
    }
}