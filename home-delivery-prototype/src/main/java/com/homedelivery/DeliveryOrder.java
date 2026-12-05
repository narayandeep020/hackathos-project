package com.homedelivery;

import java.math.BigDecimal;

public class DeliveryOrder {
    private final String orderId;
    private final int customerId;
    private Integer riderId;
    private final String homeContactPhone;
    private final String pickupAddress;
    private final String dropAddress;
    private final ItemCategory category;
    private final double weightKg;
    private final double distanceKm;
    private final BigDecimal totalFare;
    private final String pickupOtp;
    private final String dropOtp;
    private String pickupPhotoUrl;
    private String status;

    public DeliveryOrder(String orderId, int customerId, String homeContactPhone,
                         String pickupAddress, String dropAddress, ItemCategory category,
                         double weightKg, double distanceKm, BigDecimal totalFare,
                         String pickupOtp, String dropOtp, String status) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.homeContactPhone = homeContactPhone;
        this.pickupAddress = pickupAddress;
        this.dropAddress = dropAddress;
        this.category = category;
        this.weightKg = weightKg;
        this.distanceKm = distanceKm;
        this.totalFare = totalFare;
        this.pickupOtp = pickupOtp;
        this.dropOtp = dropOtp;
        this.status = status;
    }

    public String getOrderId() { return orderId; }
    public int getCustomerId() { return customerId; }
    public Integer getRiderId() { return riderId; }
    public void setRiderId(Integer riderId) { this.riderId = riderId; }
    public String getHomeContactPhone() { return homeContactPhone; }
    public String getPickupAddress() { return pickupAddress; }
    public String getDropAddress() { return dropAddress; }
    public ItemCategory getCategory() { return category; }
    public double getWeightKg() { return weightKg; }
    public double getDistanceKm() { return distanceKm; }
    public BigDecimal getTotalFare() { return totalFare; }
    public String getPickupOtp() { return pickupOtp; }
    public String getDropOtp() { return dropOtp; }
    public String getPickupPhotoUrl() { return pickupPhotoUrl; }
    public void setPickupPhotoUrl(String pickupPhotoUrl) { this.pickupPhotoUrl = pickupPhotoUrl; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
