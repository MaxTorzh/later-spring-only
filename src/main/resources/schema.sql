CREATE TABLE users (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    first_name VARCHAR(70) NOT NULL,
    last_name VARCHAR(70),
    email VARCHAR(70) UNIQUE,
    registration_date TIMESTAMP,
    state VARCHAR(20)
);