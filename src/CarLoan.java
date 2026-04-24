class CarLoan extends LoanManager {
    private String carModel;

    public CarLoan(String id, double amount, double rate, int duration,
                   String officer, String branch, String carModel) {
        super(id, "Car", amount, rate, duration, "Pending", officer, branch);
        this.carModel = carModel;
    }

    @Override
    double calculateInterest() {
        return getLoanAmount() * 0.10;
    }

    @Override
    boolean checkEligibility() {
        return getLoanAmount() < 30000000;
    }

    @Override
    void generateLoanReport() {
        System.out.println("Car Loan\n" + this);
    }

    @Override
    public String toString() {
        return super.toString() + "\nCar Model: " + carModel;
    }
}