class StudentLoan extends LoanManager {
    private String universityName;

    public StudentLoan(String id, double amount, double rate, int duration,
                       String officer, String branch, String universityName) {
        super(id, "Student", amount, rate, duration, "Pending", officer, branch);
        this.universityName = universityName;
    }

    @Override
    double calculateInterest() {
        return getLoanAmount() * 0.05;
    }

    @Override
    boolean checkEligibility() {
        return true;
    }

    @Override
    void generateLoanReport() {
        System.out.println("Student Loan\n" + this);
    }

    @Override
    public String toString() {
        return super.toString() + "\nUniversity: " + universityName;
    }
}