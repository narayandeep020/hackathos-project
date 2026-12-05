package com.homedelivery;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class OrderRepository {

    public void saveOrder(DeliveryOrder order) throws SQLException {
        String sql = "INSERT INTO orders (order_id, customer_id, home_contact_phone, pickup_address, " +
                     "drop_address, item_category, weight_kg, distance_km, total_fare, pickup_otp, drop_otp, status) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, order.getOrderId());
            ps.setInt(2, order.getCustomerId());
            ps.setString(3, order.getHomeContactPhone());
            ps.setString(4, order.getPickupAddress());
            ps.setString(5, order.getDropAddress());
            ps.setString(6, order.getCategory().name());
            ps.setDouble(7, order.getWeightKg());
            ps.setDouble(8, order.getDistanceKm());
            ps.setBigDecimal(9, order.getTotalFare());
            ps.setString(10, order.getPickupOtp());
            ps.setString(11, order.getDropOtp());
            ps.setString(12, order.getStatus());
            ps.executeUpdate();
        }
    }

    public Optional<Integer> findVerifiedAvailableRider() throws SQLException {
        String sql = "SELECT rider_id FROM riders WHERE kyc_verified = TRUE AND is_available = TRUE LIMIT 1";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return Optional.of(rs.getInt("rider_id"));
            }
            return Optional.empty();
        }
    }

    public void assignRider(String orderId, int riderId) throws SQLException {
        String updateOrder = "UPDATE orders SET rider_id = ?, status = 'RIDER_ASSIGNED' WHERE order_id = ?";
        String updateRider = "UPDATE riders SET is_available = FALSE WHERE rider_id = ?";
        try (Connection conn = DatabaseConfig.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement psOrder = conn.prepareStatement(updateOrder);
                 PreparedStatement psRider = conn.prepareStatement(updateRider)) {
                psOrder.setInt(1, riderId);
                psOrder.setString(2, orderId);
                psOrder.executeUpdate();

                psRider.setInt(1, riderId);
                psRider.executeUpdate();
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    public void updatePickupProofAndStatus(String orderId, String photoUrl, String status) throws SQLException {
        String sql = "UPDATE orders SET pickup_photo_url = ?, status = ? WHERE order_id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, photoUrl);
            ps.setString(2, status);
            ps.setString(3, orderId);
            ps.executeUpdate();
        }
    }

    public void completeOrder(String orderId, int riderId) throws SQLException {
        String updateOrder = "UPDATE orders SET status = 'DELIVERED' WHERE order_id = ?";
        String freeRider = "UPDATE riders SET is_available = TRUE WHERE rider_id = ?";
        try (Connection conn = DatabaseConfig.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement psOrder = conn.prepareStatement(updateOrder);
                 PreparedStatement psRider = conn.prepareStatement(freeRider)) {
                psOrder.setString(1, orderId);
                psOrder.executeUpdate();

                psRider.setInt(1, riderId);
                psRider.executeUpdate();
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }
}
