class InputValidator {

    public static boolean isValidAmount(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return false;
        }
        return true;
    }

    public static boolean isValidInterest(double rate) {
        if (rate <= 0 || rate > 100) {
            System.out.println("Invalid interest rate!");
            return false;
        }
        return true;
    }
}