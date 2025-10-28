package main;

import config.config;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Agent {

    public static void agentMenu(config db, String agentFullName) {
        Scanner sc = new Scanner(System.in);
        char cont;

        do {
            System.out.println("\n=== AGENT MENU ===");
            System.out.println("1. Add Tenant");
            System.out.println("2. View Tenants");
            System.out.println("3. Update Tenant");
            System.out.println("4. Delete Tenant");
            System.out.println("5. Manage Rooms");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // flush newline

            switch (choice) {
                case 1:
                    Main.addTenant(db, sc, agentFullName); // add tenant
                    break;
                case 2:
                    Main.viewTenants(db);
                    break;
                case 3:
                    Main.updateTenant(db);
                    break;
                case 4:
                    Main.deleteTenant(db);
                    break;
                case 5:
                    if (hasApprovedTenants(db)) {
                        roomMenu(db, sc, agentFullName);
                    } else {
                        System.out.println("⚠️ You cannot manage rooms until at least one tenant is approved by the landlord.");
                    }
                    break;
                case 6:
                    System.out.println("Exiting Agent Menu...");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }

            if (choice != 6) {
                System.out.print("Return to Agent Menu? (Y/N): ");
                cont = sc.nextLine().charAt(0);
            } else {
                cont = 'N';
            }

        } while (cont == 'Y' || cont == 'y');
    }

    // ===========================
    // ROOM MENU (AGENT)
    // ===========================
    private static void roomMenu(config db, Scanner sc, String agentFullName) {
        char contRoom;
        do {
            System.out.println("\n=== ROOM MENU ===");
            System.out.println("1. Add Room");
            System.out.println("2. View Rooms");
            System.out.println("3. Update Room");
            System.out.println("4. Delete Room");
            System.out.println("5. Back to Agent Menu");
            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    Room.addRoom(db, sc, agentFullName);
                    break;
                case 2:
                    Room.viewRooms(db);
                    break;
                case 3:
                    Room.updateRoom(db, sc);
                    break;
                case 4:
                    Room.deleteRoom(db, sc);
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }

            if (choice != 5) {
                System.out.print("Return to Room Menu? (Y/N): ");
                contRoom = sc.nextLine().charAt(0);
            } else {
                contRoom = 'N';
            }

        } while (contRoom == 'Y' || contRoom == 'y');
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
