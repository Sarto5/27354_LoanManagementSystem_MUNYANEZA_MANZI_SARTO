abstract class Loan {
    private String loanID;
    private String loanType;
    private double loanAmount;
    private double interestRate;
    private int duration;
    private String status;

    // Default constructor
    public Loan() {}

    // Parameterized constructor
    public Loan(String loanID, String loanType, double loanAmount,
                double interestRate, int duration, String status) {
        this.loanID = loanID;
        this.loanType = loanType;
        this.loanAmount = loanAmount;
        this.interestRate = interestRate;
        this.duration = duration;
        this.status = status;
    }

    // Getters and Setters
    public String getLoanID() { return loanID; }
    public void setLoanID(String loanID) { this.loanID = loanID; }

    public String getLoanType() { return loanType; }
    public void setLoanType(String loanType) { this.loanType = loanType; }

    public double getLoanAmount() { return loanAmount; }
    public void setLoanAmount(double loanAmount) { this.loanAmount = loanAmount; }

    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double interestRate) { this.interestRate = interestRate; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    // Abstract Methods
    abstract double calculateInterest();
    abstract double calculateMonthlyInstallment();
    abstract boolean checkEligibility();
    abstract void approveLoan();
    abstract void rejectLoan();
    abstract double calculateTotalRepayment();
    abstract void generateLoanReport();
    abstract boolean validateLoanDetails();

    @Override
    public String toString() {
        return "Loan ID: " + loanID +
                "\nType: " + loanType +
                "\nAmount: " + loanAmount +
                "\nInterest Rate: " + interestRate +
                "\nDuration: " + duration +
                "\nStatus: " + status;
    }
}