package main;

import config.config;
import java.util.*;

public class Room {

    // ============================
    // ADD ROOM (Agent)
    // ============================
    public static void addRoom(config db, Scanner sc, String agentFullName) {
        System.out.println("\n=== ADD NEW ROOM ===");
        System.out.print("Enter Room ID: ");
        String roomId = sc.nextLine();
        System.out.print("Enter Room Capacity: ");
        String capacity = sc.nextLine();
        System.out.print("Enter Room Description: ");
        String description = sc.nextLine();
        System.out.print("Enter Room Price: ");
        String price = sc.nextLine();

        // default status = Pending (Landlord approval needed)
        String sql = "INSERT INTO room (room_id, capacity, description, price, added_by_agent) VALUES (?, ?, ?, ?, 'Pending', ?)";
        db.addRecord(sql, roomId, capacity, description, price, agentFullName);

        System.out.println("Room added successfully! Pending approval from Landlord.");
    }

    // ============================
    // VIEW ROOMS (All)
    // ============================
    public static void viewRooms(config db) {
        String qry = "SELECT * FROM room";
        String[] headers = {"Room ID", "Capacity", "Description", "Price", "Status", "Added By Agent"};
        String[] columns = {"room_id", "capacity", "description", "price", "room_status", "added_by_agent"};
        db.viewRecords(qry, headers, columns);
    }

    // ============================
    // APPROVE ROOM (Landlord)
    // ============================
    public static void approveRoom(config db, Scanner sc) {
        System.out.println("\n=== APPROVE ROOM STATUS ===");
        viewRooms(db);
        System.out.print("Enter Room ID to Approve: ");
        String roomId = sc.nextLine();

        String sql = "UPDATE room SET room_status = 'Available' WHERE room_id = ?";
        db.updateRecord(sql, roomId);
        System.out.println("Room approved successfully! Status set to AVAILABLE.");
    }

    // ============================
    // UPDATE ROOM (Agent)
    // ============================
    public static void updateRoom(config db, Scanner sc) {
        System.out.println("\n=== UPDATE ROOM DETAILS ===");
        System.out.print("Enter Room ID to Update: ");
        String roomId = sc.nextLine();

        System.out.print("Enter New Capacity: ");
        String newCap = sc.nextLine();
        System.out.print("Enter New Description: ");
        String newDesc = sc.nextLine();
        System.out.print("Enter New Price: ");
        String newPrice = sc.nextLine();

        String sql = "UPDATE room SET capacity = ?, description = ?, price = ?, room_status = 'Pending' WHERE room_id = ?";
        db.updateRecord(sql, newCap, newDesc, newPrice, roomId);
        System.out.println("Room updated successfully. Waiting for landlord approval again.");
    }

    // ============================
    // DELETE ROOM (Agent)
    // ============================
    public static void deleteRoom(config db, Scanner sc) {
        System.out.println("\n=== DELETE ROOM ===");
        System.out.print("Enter Room ID to delete: ");
        String roomId = sc.nextLine();

        String sql = "DELETE FROM room WHERE room_id = ?";
        db.deleteRecord(sql, roomId);
        System.out.println("Room deleted successfully.");
    }
}

