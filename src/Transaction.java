public class Transaction {
    private int id;
    private String description;
    private double amount;
    private String category;

    // Constructor: This is how you create a new transaction object in Java
    public Transaction(String description, double amount, String category) {
        this.description = description;
        this.amount = amount;
        this.category = category;
    }

    // Getters: These allow other classes (like your DAO) to read the data
    public String getDescription() { return description; }
    public double getAmount() { return amount; }
    public String getCategory() { return category; }
}