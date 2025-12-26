package model;

public class Customer {

    private final int customerId;
    private final String name;
    private double balance;

    public Customer(int customerId, String name, double balance) {
        this.customerId = customerId;
        this.name = name;
        this.balance = balance;
    }

    public int getCustomerId() {
        return customerId;
    }

    public synchronized void credit(double amount) {
        balance += amount;
    }

    public synchronized void debit(double amount) {
        if (amount <= balance) {
            balance -= amount;
        }
    }

    public double getBalance() {
        return balance;
    }

    public String getName() {
        return name;
    }
}
