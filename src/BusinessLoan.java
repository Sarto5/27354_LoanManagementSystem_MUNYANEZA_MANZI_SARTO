class BusinessLoan extends LoanManager {
    private String businessName;

    public BusinessLoan(String id, double amount, double rate, int duration,
                        String officer, String branch, String businessName) {
        super(id, "Business", amount, rate, duration, "Pending", officer, branch);
        this.businessName = businessName;
    }

    @Override
    double calculateInterest() {
        return getLoanAmount() * 0.15;
    }

    @Override
    boolean checkEligibility() {
        return getLoanAmount() > 1000000;
    }

    @Override
    void generateLoanReport() {
        System.out.println("Business Loan\n" + this);
    }

    @Override
    public String toString() {
        return super.toString() + "\nBusiness: " + businessName;
    }
}