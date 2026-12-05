-- Home-to-Home On-Demand Delivery System (PostgreSQL / Standard SQL)
CREATE TABLE users (
    user_id SERIAL PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    phone VARCHAR(15) UNIQUE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE riders (
    rider_id SERIAL PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    phone VARCHAR(15) UNIQUE NOT NULL,
    kyc_verified BOOLEAN DEFAULT FALSE,
    is_available BOOLEAN DEFAULT TRUE,
    current_lat DECIMAL(9,6),
    current_lng DECIMAL(9,6)
);

CREATE TABLE orders (
    order_id VARCHAR(36) PRIMARY KEY,
    customer_id INT NOT NULL REFERENCES users(user_id),
    rider_id INT REFERENCES riders(rider_id),
    home_contact_phone VARCHAR(15) NOT NULL,
    pickup_address TEXT NOT NULL,
    drop_address TEXT NOT NULL,
    item_category VARCHAR(50) NOT NULL,
    weight_kg DECIMAL(5,2) NOT NULL,
    distance_km DECIMAL(6,2) NOT NULL,
    total_fare DECIMAL(8,2) NOT NULL,
    pickup_otp VARCHAR(6) NOT NULL,
    drop_otp VARCHAR(6) NOT NULL,
    pickup_photo_url TEXT,
    status VARCHAR(30) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Seed Sample Data
INSERT INTO users (full_name, phone) VALUES ('Aarav Sharma', '9876543210');
INSERT INTO riders (full_name, phone, kyc_verified, is_available, current_lat, current_lng)
VALUES ('Rohan Verma', '9123456780', TRUE, TRUE, 23.838800, 80.394200);
