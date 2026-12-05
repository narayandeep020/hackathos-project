package com.homedelivery;

import java.math.BigDecimal;
import java.security.SecureRandom;
import java.sql.SQLException;
import java.util.UUID;

public class DeliveryWorkflowService {
    private final OrderRepository repository;
    private final SecureRandom random = new SecureRandom();

    public DeliveryWorkflowService(OrderRepository repository) {
        this.repository = repository;
    }

    private String generateOtp() {
        return String.format("%04d", random.nextInt(10000));
    }

    // Step 1 & 2: Set Locations, Validate Compliance, Compute Fare
    public DeliveryOrder createBooking(int customerId, String homeContactPhone,
                                       String pickupAddress, String dropAddress,
                                       ItemCategory category, double distanceKm, double weightKg) throws SQLException {
        if (!ItemCategory.IS_ALLOWED.test(category)) {
            throw new IllegalArgumentException("Compliance Violation: " + category + " is prohibited.");
        }

        BigDecimal fare = FareEngine.compute(distanceKm, weightKg);
        DeliveryOrder order = new DeliveryOrder(
                UUID.randomUUID().toString(),
                customerId,
                homeContactPhone,
                pickupAddress,
                dropAddress,
                category,
                weightKg,
                distanceKm,
                fare,
                generateOtp(),
                generateOtp(),
                "BOOKED"
        );

        repository.saveOrder(order);
        return order;
    }

    // Step 3: Rider Match (KYC verified & available)
    public void matchRider(DeliveryOrder order) throws SQLException {
        int riderId = repository.findVerifiedAvailableRider()
                .orElseThrow(() -> new IllegalStateException("No verified riders available nearby."));
        repository.assignRider(order.getOrderId(), riderId);
        order.setRiderId(riderId);
        order.setStatus("RIDER_ASSIGNED");
    }

    // Step 4: Pickup OTP + Mandatory Photo Proof
    public void verifyPickup(DeliveryOrder order, String enteredPickupOtp, String photoUrl) throws SQLException {
        if (photoUrl == null || photoUrl.trim().isEmpty()) {
            throw new IllegalArgumentException("Mandatory pickup photo proof is required before transit.");
        }
        if (!order.getPickupOtp().equals(enteredPickupOtp)) {
            throw new SecurityException("Invalid Pickup OTP.");
        }
        repository.updatePickupProofAndStatus(order.getOrderId(), photoUrl, "IN_TRANSIT");
        order.setPickupPhotoUrl(photoUrl);
        order.setStatus("IN_TRANSIT");
    }

    // Step 5: Drop OTP Verification
    public void verifyDrop(DeliveryOrder order, String enteredDropOtp) throws SQLException {
        if (!order.getDropOtp().equals(enteredDropOtp)) {
            throw new SecurityException("Invalid Drop OTP.");
        }
        repository.completeOrder(order.getOrderId(), order.getRiderId());
        order.setStatus("DELIVERED");
    }
}
