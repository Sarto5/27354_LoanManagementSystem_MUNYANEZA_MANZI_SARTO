class Customer {
    private String id, name, nationalID, phone;

    public Customer(String id, String name, String nationalID, String phone) {
        this.id = id;
        this.name = name;
        this.nationalID = nationalID;
        this.phone = phone;
    }

    @Override
    public String toString() {
        return "Customer ID: " + id +
                "\nName: " + name +
                "\nNational ID: " + nationalID +
                "\nPhone: " + phone;
    }
}