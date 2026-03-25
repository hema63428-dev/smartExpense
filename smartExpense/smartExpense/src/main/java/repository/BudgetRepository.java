package repository;

import util.DBConnection;
import java.sql.*;

public class BudgetRepository {

    public void setBudget(double amount) {
        try {
            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();
            st.executeUpdate("DELETE FROM budget"); // only one budget

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO budget(amount) VALUES(?)");

            ps.setDouble(1, amount);
            ps.executeUpdate();

            System.out.println("Budget Set");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public double getBudget() {
        double budget = 0;

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM budget");

            if (rs.next()) {
                budget = rs.getDouble("amount");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return budget;
    }
}