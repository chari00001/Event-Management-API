-- Create events table
CREATE TABLE events (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    event_type VARCHAR(50) NOT NULL,
    name VARCHAR(255) NOT NULL,
    summary TEXT NOT NULL,
    description TEXT NOT NULL,
    start_date_time DATETIME NOT NULL,
    end_date_time DATETIME NOT NULL,
    created_by_user INT NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_by_user INT,
    updated_at TIMESTAMP NULL,
    INDEX idx_event_type (event_type),
    INDEX idx_start_date_time (start_date_time)
);

-- Create performers table
CREATE TABLE performers (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    role VARCHAR(255) NOT NULL,
    biography TEXT NOT NULL,
    INDEX idx_name (name)
);

-- Create event_performers join table
CREATE TABLE event_performers (
    event_id BIGINT NOT NULL,
    performer_id BIGINT NOT NULL,
    PRIMARY KEY (event_id, performer_id),
    FOREIGN KEY (event_id) REFERENCES events(id) ON DELETE CASCADE,
    FOREIGN KEY (performer_id) REFERENCES performers(id) ON DELETE CASCADE,
    INDEX idx_performer_id (performer_id)
);

