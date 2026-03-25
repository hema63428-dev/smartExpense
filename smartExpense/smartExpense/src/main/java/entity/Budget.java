package entity;

public class Budget {

    private int id;
    private double amount;

    public Budget() {}

    public Budget(double amount) {
        this.amount = amount;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
}