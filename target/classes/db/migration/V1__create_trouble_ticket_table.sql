CREATE TABLE trouble_ticket (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(255) NOT NULL,
    service_id BIGINT NOT NULL,
    description TEXT NOT NULL,
    status VARCHAR(50) NOT NULL
);