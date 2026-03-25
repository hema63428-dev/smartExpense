package repository;

import util.DBConnection;
import entity.Expense;
import java.sql.*;

public class ExpenseRepository {

    public void addExpense(Expense e) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO expense(title, amount, category) VALUES(?,?,?)");

            ps.setString(1, e.getTitle());
            ps.setDouble(2, e.getAmount());
            ps.setString(3, e.getCategory());

            ps.executeUpdate();
            System.out.println("Expense Added");

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void viewExpenses() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM expense");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                        rs.getString("title") + " " +
                        rs.getDouble("amount") + " " +
                        rs.getString("category"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateExpense(Expense e) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "UPDATE expense SET title=?, amount=?, category=? WHERE id=?");

            ps.setString(1, e.getTitle());
            ps.setDouble(2, e.getAmount());
            ps.setString(3, e.getCategory());
            ps.setInt(4, e.getId());

            System.out.println(ps.executeUpdate() > 0 ? "Updated" : "Not Found");

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void deleteExpense(int id) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM expense WHERE id=?");

            ps.setInt(1, id);

            System.out.println(ps.executeUpdate() > 0 ? "Deleted" : "Not Found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔥 Feature 1: Total Expense
    public double getTotalExpense() {
        double total = 0;

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT SUM(amount) FROM expense");

            if (rs.next()) {
                total = rs.getDouble(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return total;
    }

    // 🔥 Feature 2: Category Wise Total
    public void categoryWiseTotal() {
        try {
            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                    "SELECT category, SUM(amount) as total FROM expense GROUP BY category");

            while (rs.next()) {
                System.out.println(rs.getString("category") + " : " + rs.getDouble("total"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}