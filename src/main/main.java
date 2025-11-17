package main;

import java.util.Scanner;
import config.config;
import EmployeesOnly.EmployeesTab;
import ManagersOnly.ManagersTab;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class main {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        config conf = new config();

        while (true) {
            System.out.println("======================================");
            System.out.println(" Home Appliance Repair Request Records");
            System.out.println("======================================");
            System.out.println("1. Log In");
            System.out.println("2. Exit");
            System.out.print("Enter Option Number: ");
            int opt = input.nextInt();
            input.nextLine(); // consume newline

            switch (opt) {
                case 1:
                    loginMenu(input);
                    break;

                case 2:
                    System.out.println("Closing Program...");
                    System.out.println("Thank You and Good Work Today!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Selection! Try Again.\n");
            }
        }
    }

    // Single login method
    private static void loginMenu(Scanner input) {
        System.out.println("\n--- Log In ---");
        System.out.print("Enter Email: ");
        String email = input.next();
        System.out.print("Enter Password: ");
        String password = input.next();

        String role = getUserRole(email, password);

        if (role == null) {
            System.out.println("Invalid email or password.\n");
            return;
        }

        switch (role.toLowerCase()) {
            case "employee":
                System.out.println("Login successful. Welcome Employee!");
                EmployeesTab e = new EmployeesTab();
                e.EmployeesTab();
                break;

            case "manager":
            case "admin": // both share the same tab
                System.out.println("Login successful. Welcome Manager/Admin!");
                ManagersTab m = new ManagersTab();
                m.ManagersTab();
                break;

            default:
                System.out.println("Unknown role: " + role);
        }
    }

    // Get the user's role from the database
    private static String getUserRole(String email, String password) {
        String query = "SELECT u_type FROM tbl_users WHERE email = ? AND password = ?";

        try (Connection conn = DriverManager.getConnection("jdbc:sqlite:harrrsDB.db");
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, email);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getString("u_type"); // returns manager/employee/admin
            } else {
                return null;
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
            return null;
        }
    }
}

