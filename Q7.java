package AdvanceJava;

import java.sql.*;
import java.util.Scanner;

public class Q7{
    // Database credentials (change as per your setup)
    static final String URL = "jdbc:mysql://localhost:3306/your_database";
    static final String USER = "root";
    static final String PASSWORD = "password";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            Class.forName("com.mysql.cj.jdbc.Driver");

            while (true) {
                System.out.println("\n===== Student CRUD Menu =====");
                System.out.println("1. Insert Student");
                System.out.println("2. View Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student by Roll No");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        insertStudent(con, sc);
                        break;
                    case 2:
                        viewStudents(con);
                        break;
                    case 3:
                        updateStudent(con, sc);
                        break;
                    case 4:
                        deleteStudent(con, sc);
                        break;
                    case 5:
                        System.out.println("Exiting...");
                        con.close();
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid choice, try again.");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Create
    private static void insertStudent(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        System.out.print("Enter Name: ");
        String name = sc.next();
        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        String query = "INSERT INTO students (roll, name, marks) VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, roll);
        ps.setString(2, name);
        ps.setInt(3, marks);
        int rows = ps.executeUpdate();
        System.out.println(rows + " student inserted.");
    }

    // Read
    private static void viewStudents(Connection con) throws SQLException {
        String query = "SELECT * FROM students";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        System.out.println("\nRoll\tName\tMarks");
        while (rs.next()) {
            System.out.println(rs.getInt("roll") + "\t" + rs.getString("name") + "\t" + rs.getInt("marks"));
        }
    }

    // Update
    private static void updateStudent(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Roll No of student to update: ");
        int roll = sc.nextInt();
        System.out.print("Enter New Name: ");
        String name = sc.next();
        System.out.print("Enter New Marks: ");
        int marks = sc.nextInt();

        String query = "UPDATE students SET name = ?, marks = ? WHERE roll = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, name);
        ps.setInt(2, marks);
        ps.setInt(3, roll);
        int rows = ps.executeUpdate();
        System.out.println(rows + " student updated.");
    }

    // Delete
    private static void deleteStudent(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Roll No of student to delete: ");
        int roll = sc.nextInt();

        String query = "DELETE FROM students WHERE roll = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, roll);
        int rows = ps.executeUpdate();
        System.out.println(rows + " student deleted.");
    }
}

