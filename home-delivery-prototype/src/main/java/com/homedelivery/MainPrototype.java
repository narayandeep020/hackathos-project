package com.homedelivery;

import java.sql.SQLException;

public class MainPrototype {
    public static void main(String[] args) {
        OrderRepository repository = new OrderRepository();
        DeliveryWorkflowService service = new DeliveryWorkflowService(repository);

        try {
            // 1. Customer books forgotten keys/files (6 km, 2 kg -> Rs 68.00)
            DeliveryOrder order = service.createBooking(
                    1,
                    "9876500001",
                    "Flat 204, Green Park Colony (Home)",
                    "Tech Tower, Floor 4 (Office)",
                    ItemCategory.KEYS_DOCUMENTS,
                    6.0,
                    2.0
            );
            System.out.println("Order Created: " + order.getOrderId() + " | Fare: Rs " + order.getTotalFare());

            // 2. Assign nearest verified rider
            service.matchRider(order);
            System.out.println("Rider Assigned: ID " + order.getRiderId() + " | Status: " + order.getStatus());

            // 3. Family verifies handoff with Pickup OTP + Mandatory Photo
            service.verifyPickup(order, order.getPickupOtp(), "https://cdn.example.com/proofs/parcel_101.jpg");
            System.out.println("Pickup Verified! Status: " + order.getStatus());

            // 4. Customer confirms delivery with Drop OTP
            service.verifyDrop(order, order.getDropOtp());
            System.out.println("Delivery Completed! Final Status: " + order.getStatus());

        } catch (SQLException e) {
            System.err.println("Database Error (Ensure PostgreSQL is running & schema.sql is loaded): " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Workflow Error: " + e.getMessage());
        }
    }
}
