class LoanManager extends Loan implements Payable {

    private String officerName;
    private String branchLocation;
    private double balance;

    public LoanManager() {}

    public LoanManager(String loanID, String loanType, double loanAmount,
                       double interestRate, int duration, String status,
                       String officerName, String branchLocation) {

        super(loanID, loanType, loanAmount, interestRate, duration, status);
        this.officerName = officerName;
        this.branchLocation = branchLocation;
        this.balance = loanAmount;
    }

    @Override
    double calculateInterest() {
        return getLoanAmount() * getInterestRate() / 100;
    }

    @Override
    double calculateMonthlyInstallment() {
        return calculateTotalRepayment() / getDuration();
    }

    @Override
    boolean checkEligibility() {
        return getLoanAmount() > 0;
    }

    @Override
    void approveLoan() {
        setStatus("Approved");
    }

    @Override
    void rejectLoan() {
        setStatus("Rejected");
    }

    @Override
    double calculateTotalRepayment() {
        return getLoanAmount() + calculateInterest();
    }

    @Override
    void generateLoanReport() {
        System.out.println(this);
    }

    @Override
    boolean validateLoanDetails() {
        return getLoanAmount() > 0 && getInterestRate() > 0;
    }

    @Override
    public void processPayment(double amount) {
        balance -= amount;
    }

    @Override
    public double calculateRemainingBalance() {
        return balance;
    }

    @Override
    public void generatePaymentReceipt() {
        System.out.println("Remaining Balance: " + balance);
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nOfficer: " + officerName +
                "\nBranch: " + branchLocation;
    }
}