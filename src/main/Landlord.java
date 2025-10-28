package main;

import config.config;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Landlord {

    public static void landlordMenu(config db) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== LANDLORD MENU ===");
            System.out.println("1. View All Tenants");
            System.out.println("2. Approve Pending Tenants");
            System.out.println("3. View All Rooms");
            System.out.println("4. Approve Pending Rooms");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // flush newline

            switch (choice) {
                case 1:
                    Main.viewTenants(db);
                    break;
                case 2:
                    approvePendingTenants(db, sc);
                    break;
                case 3:
                    viewAllRooms(db);
                    break;
                case 4:
                    if (hasApprovedTenants(db)) {
                        approvePendingRooms(db, sc);
                    } else {
                        System.out.println("⚠️ You cannot approve rooms until at least one tenant is approved.");
                    }
                    break;
                case 5:
                    System.out.println("Exiting Landlord Menu...");
                    running = false;
                    continue;
                default:
                    System.out.println("Invalid choice.");
            }

            if (running) {
                System.out.print("Return to Landlord Menu? (Y/N): ");
                char cont = sc.nextLine().charAt(0);
                if (cont != 'Y' && cont != 'y') {
                    running = false;
                    System.out.println("Exiting Landlord Menu...");
                }
            }
        }
    }

    // ===========================
    // VIEW ALL ROOMS
    // ===========================
    private static void viewAllRooms(config db) {
        System.out.println("\n=== ALL ROOMS ===");
        String qry = "SELECT * FROM rooms";
        String[] headers = {"Room ID", "Description", "Capacity", "Price", "Status", "Added By Agent"};
        String[] columns = {"r_id", "r_description", "r_capacity", "r_price", "r_status", "added_by_agent"};
        db.viewRecords(qry, headers, columns);
    }

    // ===========================
    // APPROVE PENDING TENANTS
    // ===========================
    private static void approvePendingTenants(config db, Scanner sc) {
        System.out.println("\n=== PENDING TENANTS ===");
        String qry = "SELECT * FROM roomrental WHERE t_status = 'Pending'";
        String[] headers = {"ID", "First Name", "Last Name", "Added By Agent"};
        String[] columns = {"s_id", "s_fname", "s_lname", "added_by_agent"};
        db.viewRecords(qry, headers, columns);

        System.out.print("Enter Tenant ID to approve: ");
        int id = sc.nextInt();
        sc.nextLine();

        String sql = "UPDATE roomrental SET t_status = 'Approved' WHERE s_id = ?";
        db.updateRecord(sql, id);
        System.out.println("✅ Tenant approved successfully!");
    }

    // ===========================
    // APPROVE PENDING ROOMS
    // ===========================
    private static void approvePendingRooms(config db, Scanner sc) {
        System.out.println("\n=== PENDING ROOMS ===");
        String qry = "SELECT * FROM rooms WHERE r_status = 'Pending'";
        String[] headers = {"Room ID", "Description", "Capacity", "Price", "Added By Agent", "Status"};
        String[] columns = {"r_id", "r_description", "r_capacity", "r_price", "added_by_agent", "r_status"};
        db.viewRecords(qry, headers, columns);

        System.out.print("Enter Room ID to approve: ");
        int roomId = sc.nextInt();
        sc.nextLine();

        String sql = "UPDATE rooms SET r_status = 'Available' WHERE r_id = ?";
        db.updateRecord(sql, roomId);
        System.out.println("🏠 Room approved successfully! It is now marked as Available.");
    }

    // ===========================
    // CHECK IF THERE ARE APPROVED TENANTS
    // ===========================
    private static boolean hasApprovedTenants(config db) {
        String qry = "SELECT COUNT(*) AS count FROM roomrental WHERE t_status = 'Approved'";
        List<Map<String, Object>> result = db.fetchRecords(qry);
        int count = Integer.parseInt(result.get(0).get("count").toString());
        return count > 0;
    }
}
