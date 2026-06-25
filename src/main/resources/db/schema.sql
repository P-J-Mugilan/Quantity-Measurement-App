CREATE TABLE IF NOT EXISTS quantity_measurement_entity (
    id INT AUTO_INCREMENT PRIMARY KEY,
    operation_type VARCHAR(50) NOT NULL,
    first_value DOUBLE NOT NULL,
    first_unit VARCHAR(50) NOT NULL,
    second_value DOUBLE,
    second_unit VARCHAR(50),
    target_unit VARCHAR(50),
    result DOUBLE,
    result_unit VARCHAR(50),
    has_error BOOLEAN NOT NULL,
    error_message VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS quantity_measurement_history (
    id INT AUTO_INCREMENT PRIMARY KEY,
    measurement_id INT,
    action_type VARCHAR(50) NOT NULL,
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (measurement_id) REFERENCES quantity_measurement_entity(id) ON DELETE CASCADE
);
