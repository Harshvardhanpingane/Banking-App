package com.mybank;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BankService {

    private Connection conn;

    public BankService() throws SQLException {
        conn = DatabaseConnection.getConnection();
    }

    public void registerCustomer(String name, String email) throws SQLException {
        String sql = "INSERT INTO customers(name,email) VALUES (?,?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.executeUpdate();
        }
    }

    public void openAccount(int customerId, double initialBalance) throws SQLException {
        String sql = "INSERT INTO accounts(customer_id,balance) VALUES (?,?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, customerId);
            stmt.setDouble(2, initialBalance);
            stmt.executeUpdate();
        }
    }

    public void performTransaction(int accountId, double amount, String type) throws SQLException {
        String updateBalance = type.equalsIgnoreCase("DEPOSIT")
                ? "UPDATE accounts SET balance = balance + ? WHERE id = ?"
                : "UPDATE accounts SET balance = balance - ? WHERE id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(updateBalance)) {
            stmt.setDouble(1, amount);
            stmt.setInt(2, accountId);
            stmt.executeUpdate();
        }

        String insertTx = "INSERT INTO transactions(account_id,amount,type) VALUES (?,?,?)";
        try (PreparedStatement txStmt = conn.prepareStatement(insertTx)) {
            txStmt.setInt(1, accountId);
            txStmt.setDouble(2, amount);
            txStmt.setString(3, type);
            txStmt.executeUpdate();
        }
    }
}
