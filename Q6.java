package AdvanceJava;

import java.sql.*;

public class Q6 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/your_database";
        String user = "root";
        String password = "password";

        try {
            // Load MySQL JDBC Driver (only needed if driver is not auto-loaded)
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to DB successfully!");

            // Example Insert
            String insertQuery = "INSERT INTO students (id, name, marks) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(insertQuery);
            ps.setInt(1, 101);
            ps.setString(2, "Rahul");
            ps.setInt(3, 85);
            ps.executeUpdate();

            // Example Update
            String updateQuery = "UPDATE students SET name = ? WHERE id = ?";
            PreparedStatement ps2 = con.prepareStatement(updateQuery);
            ps2.setString(1, "Rahul Sharma");
            ps2.setInt(2, 101);
            ps2.executeUpdate();

            System.out.println("Insert & Update done!");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
