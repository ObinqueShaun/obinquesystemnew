package EmployeesOnly;

import java.util.Scanner;
import config.config;

public class EmployeesTab {

    public static void view_user() {
        String votersQuery = "SELECT * FROM tbl_users";
        String[] votersHeaders = {"ID", "Name", "User Type", "Phone Number", "Email", "Address", "Date Added"};
        String[] votersColumns = {"u_id", "u_name", "u_type", "u_phone", "email", "address", "u_date"};
        config conf = new config();
        conf.view_user(votersQuery, votersHeaders, votersColumns);
    }

    public static void view_services() {
        String servicesQuery = "SELECT * FROM tbl_services";
        String[] servicesHeaders = {"ID", "Appliance", "Description", "Fee"};
        String[] servicesColumns = {"s_id", "appliance", "s_desc", "fee"};
        config conf = new config();
        conf.view_user(servicesQuery, servicesHeaders, servicesColumns);
    }

    public void EmployeesTab() {
        config conf = new config();
        Scanner input = new Scanner(System.in);
        int e_opt;
        double s_fee;
        String u_name, u_type, u_phone, email, address, u_date, appliance, s_desc;

        do {
            System.out.println("\nHome Appliance Repair Request Record");
            System.out.println("1. Users");
            System.out.println("2. Repair Type");
            System.out.println("3. Request Report");
            System.out.println("4. Exit");
            System.out.print("Enter Option: ");
            e_opt = input.nextInt();

            switch (e_opt) {

                case 1: // Users Menu
                    int userOpt;
                    do {
                        System.out.println("\n-----Users-----");
                        System.out.println("1. Add User");
                        System.out.println("2. View Users");
                        System.out.println("0. Back");
                        System.out.print("Enter Option: ");
                        userOpt = input.nextInt();

                        switch (userOpt) {
                            case 1:
                                System.out.println("-----Add User-----");
                                input.nextLine(); // clear newline
                                System.out.print("Enter Full Name (Last, First, Middle): ");
                                u_name = input.nextLine();
                                System.out.print("Enter User Type (C = Client / E = Employee): ");
                                u_type = input.next();
                                System.out.print("Enter Phone Number: ");
                                u_phone = input.next();
                                System.out.print("Enter E-Mail: ");
                                email = input.next();
                                System.out.print("Enter Address: ");
                                input.nextLine(); // clear newline
                                address = input.nextLine();
                                System.out.print("Enter Date (MM/DD/YY): ");
                                u_date = input.next();
                                String sql = "INSERT INTO tbl_users (u_name, u_type, u_phone, email, address, u_date) VALUES (?, ?, ?, ?, ?, ?)";
                                conf.addRecord(sql, u_name, u_type, u_phone, email, address, u_date);
                                System.out.println("User added successfully!");
                                break;

                            case 2:
                                System.out.println("-----View Users-----");
                                view_user();
                                break;

                            case 0:
                                System.out.println("Returning to Main Menu...");
                                break;

                            default:
                                System.out.println("Invalid Selection! Try Again.");
                        }
                    } while (userOpt != 0);
                    break;

                case 2: // Services Menu
                    int servOpt;
                    do {
                        System.out.println("\n-----Services-----");
                        System.out.println("1. Add Service");
                        System.out.println("2. View Services");
                        System.out.println("0. Back");
                        System.out.print("Enter Option: ");
                        servOpt = input.nextInt();

                        switch (servOpt) {
                            case 1:
                                input.nextLine(); // clear leftover newline
                                System.out.print("Enter Appliance: ");
                                appliance = input.nextLine();
                                System.out.print("Enter Repair Details: ");
                                s_desc = input.nextLine();
                                System.out.print("Enter Service Fee: ");
                                s_fee = input.nextDouble();
                                String addServiceSql = "INSERT INTO tbl_services (appliance, s_desc, fee) VALUES (?, ?, ?)";
                                conf.addRecord(addServiceSql, appliance, s_desc, s_fee);
                                System.out.println("Service added successfully!");
                                break;

                            case 2:
                                System.out.println("-----View Services-----");
                                view_services();
                                break;

                            case 0:
                                System.out.println("Returning to Main Menu...");
                                break;

                            default:
                                System.out.println("Invalid Selection! Try Again.");
                        }
                    } while (servOpt != 0);
                    break;

                case 3:
                    System.out.println("-----Request Report-----");
                    System.out.println("Placeholder");
                    break;

                case 4:
                    System.out.println("Closing Program...");
                    System.out.println("Thank You and Good Work Today!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Selection! Try Again.");
            }
            System.out.println("--------------------");
        } while (e_opt != 4);
    }
}
