package com.mybank;

public class Account {
    private int id;
    private int customerId;
    private double balance;

    public Account(int id, int customerId, double balance) {
        this.id = id;
        this.customerId = customerId;
        this.balance = balance;
    }

    public Account(int customerId, double balance) {
        this.customerId = customerId;
        this.balance = balance;
    }

    public int getId() { return id; }
    public int getCustomerId() { return customerId; }
    public double getBalance() { return balance; }

    public void setId(int id) { this.id = id; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }
    public void setBalance(double balance) { this.balance = balance; }
}
