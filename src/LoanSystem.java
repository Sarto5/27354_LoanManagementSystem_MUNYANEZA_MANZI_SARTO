import java.util.Scanner;

public class LoanSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ===== LOAN DETAILS =====
        System.out.println("=== ENTER LOAN DETAILS ===");

        System.out.print("Loan ID: ");
        String loanID = sc.nextLine();

        System.out.print("Loan Type (personal/home/car/business/student/agricultural): ");
        String type = sc.nextLine();

        double amount;
        while (true) {
            System.out.print("Loan Amount: ");
            if (sc.hasNextDouble()) {
                amount = sc.nextDouble();
                if (InputValidator.isValidAmount(amount)) break;
            } else {
                System.out.println("Invalid input! Enter a number.");
                sc.next(); // clear wrong input
            }
        }

        double rate;
        while (true) {
            System.out.print("Interest Rate: ");
            if (sc.hasNextDouble()) {
                rate = sc.nextDouble();
                if (InputValidator.isValidInterest(rate)) break;
            } else {
                System.out.println("Invalid input! Enter a number.");
                sc.next();
            }
        }

        int duration;
        while (true) {
            System.out.print("Duration (months): ");
            if (sc.hasNextInt()) {
                duration = sc.nextInt();
                if (duration > 0) break;
                else System.out.println("Duration must be positive!");
            } else {
                System.out.println("Invalid input! Enter an integer.");
                sc.next();
            }
        }

        sc.nextLine(); // clear buffer

        // ===== CUSTOMER DETAILS =====
        System.out.println("\n=== ENTER CUSTOMER DETAILS ===");

        System.out.print("Customer ID: ");
        String custID = sc.nextLine();

        System.out.print("Customer Name: ");
        String name = sc.nextLine();

        System.out.print("National ID: ");
        String nationalID = sc.nextLine();

        System.out.print("Phone Number: ");
        String phone = sc.nextLine();

        Customer customer = new Customer(custID, name, nationalID, phone);

        // ===== CREATE LOAN =====
        LoanManager loan = LoanFactory.createLoan(
                type, loanID, amount, rate, duration,
                "Officer A", "Kigali"
        );

        if (loan == null) {
            System.out.println("Invalid loan type!");
            return;
        }

        // Validate and approve
        if (loan.validateLoanDetails() && loan.checkEligibility()) {
            loan.approveLoan();
        } else {
            loan.rejectLoan();
        }

        // ===== PAYMENT =====
        System.out.println("\n=== PAYMENT ===");

        double payment;
        while (true) {
            System.out.print("Enter Payment Amount: ");
            if (sc.hasNextDouble()) {
                payment = sc.nextDouble();
                if (payment > 0) break;
                else System.out.println("Payment must be positive!");
            } else {
                System.out.println("Invalid input!");
                sc.next();
            }
        }

        loan.processPayment(payment);

        // ===== REPAYMENT =====
        Repayment repayment = new Repayment("P001", loan, payment);
        repayment.updateRemainingBalance(loan.calculateRemainingBalance());

        // ===== OUTPUT =====
        System.out.println("\n=== LOAN DETAILS ===");
        loan.generateLoanReport();

        System.out.println("\n=== CUSTOMER DETAILS ===");
        System.out.println(customer);

        System.out.println("\n=== REPAYMENT SUMMARY ===");
        System.out.println(repayment);

        sc.close();
    }
}