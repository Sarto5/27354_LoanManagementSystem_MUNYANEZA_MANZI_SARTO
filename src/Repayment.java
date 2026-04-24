class Repayment {
    private String paymentID;
    private Loan loan;
    private double amountPaid;
    private double remainingBalance;

    public Repayment(String paymentID, Loan loan, double amountPaid) {
        this.paymentID = paymentID;
        this.loan = loan;
        this.amountPaid = amountPaid;
    }

    public void updateRemainingBalance(double balance) {
        this.remainingBalance = balance;
    }

    @Override
    public String toString() {
        return "Payment ID: " + paymentID +
                "\nPaid: " + amountPaid +
                "\nRemaining: " + remainingBalance;
    }
}