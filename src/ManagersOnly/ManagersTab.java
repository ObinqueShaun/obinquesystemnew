package ManagersOnly;

import config.config;
import java.util.Scanner;

public class ManagersTab {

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

    public void ManagersTab() {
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

                case 1: // Users menu
                    int userOpt;
                    do {
                        System.out.println("\n-----Users-----");
                        System.out.println("1. Add User");
                        System.out.println("2. View Users");
                        System.out.println("3. Update User");
                        System.out.println("4. Remove User");
                        System.out.println("0. Back");
                        System.out.print("Enter Option: ");
                        userOpt = input.nextInt();

                        switch (userOpt) {
                            case 1:
                                System.out.println("-----Add User-----");
                                input.nextLine(); // clear newline
                                System.out.print("Enter Full Name (Last, First, Middle): ");
                                u_name = input.nextLine();
                                System.out.print("Enter User Type (Client / Employee): ");
                                u_type = input.next();
                                System.out.print("Enter Phone Number: ");
                                u_phone = input.next();
                                System.out.print("Enter E-Mail: ");
                                email = input.next();
                                System.out.print("Enter Address: ");
                                input.nextLine();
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

                            case 3: // Update User
                                boolean updating = true;
                                while (updating) {
                                    System.out.println("-----Update Users-----");
                                    view_user();

                                    int id;
                                    while (true) {
                                        System.out.print("Enter ID to Update: ");
                                        try {
                                            id = input.nextInt();
                                            String checkQuery = "SELECT COUNT(*) FROM tbl_users WHERE u_id = ?";
                                            int count = conf.getRecordCount(checkQuery, id);
                                            if (count == 0) {
                                                System.out.println("User ID not found. Please try again.");
                                                continue;
                                            }
                                            break;
                                        } catch (Exception e) {
                                            System.out.println("Invalid input! Please enter a valid numeric ID.");
                                            input.nextLine();
                                        }
                                    }

                                    System.out.println("1. Update Name");
                                    System.out.println("2. Update Role");
                                    System.out.println("3. Update Contacts");
                                    System.out.println("4. Update Email");
                                    System.out.println("5. Update Address");
                                    System.out.println("6. Update Date (MM/DD/YY)");
                                    System.out.println("0. Back to Users Menu");
                                    System.out.print("Enter Option: ");

                                    int option3;
                                    try {
                                        option3 = input.nextInt();
                                    } catch (Exception e) {
                                        System.out.println("Invalid input! Please enter a number.");
                                        input.nextLine();
                                        continue;
                                    }

                                    switch (option3) {
                                        case 1:
                                            System.out.print("Enter New Name: ");
                                            String name = input.next();
                                            sql = "UPDATE tbl_users SET u_name = ? WHERE u_id = ?";
                                            conf.updateRecord(sql, name, id);
                                            System.out.println("User name updated successfully!");
                                            updating = false;
                                            break;

                                        case 2:
                                            System.out.print("Enter New Role: ");
                                            String type = input.next();
                                            sql = "UPDATE tbl_users SET u_type = ? WHERE u_id = ?";
                                            conf.updateRecord(sql, type, id);
                                            System.out.println("User role updated successfully!");
                                            updating = false;
                                            break;

                                        case 3:
                                            System.out.print("Enter New Contacts: ");
                                            String contact = input.next();
                                            sql = "UPDATE tbl_users SET u_phone = ? WHERE u_id = ?";
                                            conf.updateRecord(sql, contact, id);
                                            System.out.println("User contact updated successfully!");
                                            updating = false;
                                            break;

                                        case 4:
                                            System.out.print("Enter New Email: ");
                                            String e_mail = input.next();
                                            sql = "UPDATE tbl_users SET email = ? WHERE u_id = ?";
                                            conf.updateRecord(sql, e_mail, id);
                                            System.out.println("User email updated successfully!");
                                            updating = false;
                                            break;

                                        case 5:
                                            System.out.print("Enter New Address: ");
                                            String addr = input.next();
                                            sql = "UPDATE tbl_users SET address = ? WHERE u_id = ?";
                                            conf.updateRecord(sql, addr, id);
                                            System.out.println("User address updated successfully!");
                                            updating = false;
                                            break;

                                        case 6:
                                            System.out.print("Enter Updated Date (MM/DD/YY): ");
                                            String up_date = input.next();
                                            sql = "UPDATE tbl_users SET u_date = ? WHERE u_id = ?";
                                            conf.updateRecord(sql, up_date, id);
                                            System.out.println("User date updated successfully!");
                                            updating = false;
                                            break;

                                        case 0:
                                            System.out.println("Returning to Users Menu...");
                                            updating = false;
                                            break;

                                        default:
                                            System.out.println("Invalid Selection! Try Again.");
                                            break;
                                    }
                                }
                                break;

                            case 4: // Remove User
                                System.out.println("-----Remove Users-----");
                                view_user();
                                config dbConfig = new config();
                                System.out.print("Enter ID to Delete: ");
                                int del_id = input.nextInt();
                                String sqlDelete = "DELETE FROM tbl_users WHERE u_id = ?";
                                dbConfig.deleteRecord(sqlDelete, del_id);
                                System.out.println("User removed successfully!");
                                break;

                            case 0:
                                System.out.println("Returning to Main Menu...");
                                break;

                            default:
                                System.out.println("Invalid Selection! Try Again.");
                        }
                    } while (userOpt != 0);
                    break;

                case 2: // Services menu
                    int servOpt;
                    do {
                        System.out.println("\n-----Services-----");
                        System.out.println("1. Add Service");
                        System.out.println("2. View Services");
                        System.out.println("3. Update Service");
                        System.out.println("4. Remove Service");
                        System.out.println("0. Back");
                        System.out.print("Enter Option: ");
                        servOpt = input.nextInt();

                        switch (servOpt) {
                            case 1:
                                System.out.println("-----Add Service-----");
                                input.nextLine();
                                System.out.print("Enter Appliance: ");
                                appliance = input.nextLine();
                                System.out.print("Enter Repair Details: ");
                                s_desc = input.nextLine();
                                System.out.print("Enter Service Fee: ");
                                s_fee = input.nextDouble();
                                String addSql = "INSERT INTO tbl_services (appliance, s_desc, fee) VALUES (?, ?, ?)";
                                conf.addRecord(addSql, appliance, s_desc, s_fee);
                                System.out.println("Service added successfully!");
                                break;

                            case 2:
                                System.out.println("-----View Services-----");
                                view_services();
                                break;

                            case 3:
                                boolean updatingService = true;
                                while (updatingService) {
                                    System.out.println("-----Update Service-----");
                                    view_services();

                                    int sid;
                                    while (true) {
                                        System.out.print("Enter Service ID to Update: ");
                                        try {
                                            sid = input.nextInt();
                                            int count = conf.getRecordCount("SELECT COUNT(*) FROM tbl_services WHERE s_id = ?", sid);
                                            if (count == 0) {
                                                System.out.println("Service ID not found. Try again.");
                                                continue;
                                            }
                                            break;
                                        } catch (Exception e) {
                                            System.out.println("Invalid input! Please enter a valid numeric ID.");
                                            input.nextLine();
                                        }
                                    }

                                    System.out.println("1. Update Appliance");
                                    System.out.println("2. Update Description");
                                    System.out.println("3. Update Fee");
                                    System.out.println("0. Back to Services Menu");
                                    System.out.print("Enter Option: ");
                                    int svcOpt = input.nextInt();
                                    input.nextLine(); // clear newline

                                    switch (svcOpt) {
                                        case 1:
                                            System.out.print("Enter New Appliance: ");
                                            String newApp = input.nextLine();
                                            conf.updateRecord("UPDATE tbl_services SET appliance = ? WHERE s_id = ?", newApp, sid);
                                            System.out.println("Service appliance updated successfully!");
                                            updatingService = false;
                                            break;

                                        case 2:
                                            System.out.print("Enter New Description: ");
                                            String newDesc = input.nextLine();
                                            conf.updateRecord("UPDATE tbl_services SET s_desc = ? WHERE s_id = ?", newDesc, sid);
                                            System.out.println("Service description updated successfully!");
                                            updatingService = false;
                                            break;

                                        case 3:
                                            System.out.print("Enter New Fee: ");
                                            double newFee = input.nextDouble();
                                            conf.updateRecord("UPDATE tbl_services SET fee = ? WHERE s_id = ?", newFee, sid);
                                            System.out.println("Service fee updated successfully!");
                                            updatingService = false;
                                            break;

                                        case 0:
                                            System.out.println("Returning to Services Menu...");
                                            updatingService = false;
                                            break;

                                        default:
                                            System.out.println("Invalid Selection! Try Again.");
                                            break;
                                    }
                                }
                                break;

                            case 4:
                                System.out.println("-----Remove Service-----");
                                view_services();
                                System.out.print("Enter Service ID to Delete: ");
                                int del_sid = input.nextInt();
                                String delSql = "DELETE FROM tbl_services WHERE s_id = ?";
                                conf.deleteRecord(delSql, del_sid);
                                System.out.println("Service removed successfully!");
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
