class PersonalLoan extends LoanManager {
    private String purpose;

    public PersonalLoan(String id, double amount, double rate, int duration,
                        String officer, String branch, String purpose) {
        super(id, "Personal", amount, rate, duration, "Pending", officer, branch);
        this.purpose = purpose;
    }

    @Override
    double calculateInterest() {
        return getLoanAmount() * 0.12;
    }

    @Override
    boolean checkEligibility() {
        return getLoanAmount() <= 5000000;
    }

    @Override
    void generateLoanReport() {
        System.out.println("Personal Loan\n" + this);
    }

    @Override
    public String toString() {
        return super.toString() + "\nPurpose: " + purpose;
    }
}