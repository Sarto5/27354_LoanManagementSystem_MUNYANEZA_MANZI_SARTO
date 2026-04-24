class LoanFactory {

    public static LoanManager createLoan(String type, String id,
                                         double amount, double rate,
                                         int duration, String officer,
                                         String branch) {

        switch (type.toLowerCase()) {
            case "personal":
                return new PersonalLoan(id, amount, rate, duration, officer, branch, "General");
            case "home":
                return new HomeLoan(id, amount, rate, duration, officer, branch, 10000000);
            case "car":
                return new CarLoan(id, amount, rate, duration, officer, branch, "Toyota");
            case "business":
                return new BusinessLoan(id, amount, rate, duration, officer, branch, "Shop");
            case "student":
                return new StudentLoan(id, amount, rate, duration, officer, branch, "AUCA");
            case "agricultural":
                return new AgriculturalLoan(id, amount, rate, duration, officer, branch, 2);
            default:
                return null;
        }
    }
}