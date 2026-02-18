CREATE TABLE clients_address (

    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    client_id BIGINT NOT NULL,
    city_id BIGINT NOT NULL,
    street VARCHAR(255) NOT NULL,
    number VARCHAR(255),
    neighborhood VARCHAR(255),
    zip_code VARCHAR(8) NOT NULL,

    created_at TIMESTAMP NOT NULL DEFAULT now(),
    updated_at TIMESTAMP NOT NULL DEFAULT now(),
    deleted_at TIMESTAMP

);

CREATE TABLE clients_contacts(

    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,

    client_id BIGINT NOT NULL,

    ddd VARCHAR(15) NOT NULL,
    contact VARCHAR(255) NOT NULL,

    created_at  TIMESTAMP NOT NULL DEFAULT now(),
    updated_at  TIMESTAMP NOT NULL DEFAULT now(),
    deleted_at  TIMESTAMP

);

CREATE TABLE clients_partners (

    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,

    client_id BIGINT NOT NULL,

    partner_document VARCHAR(255),      
    partner_name     VARCHAR(255) NOT NULL,
    partner_type     VARCHAR(50) NOT NULL,
    entry_date DATE,
    legal_representative_document VARCHAR(14),
    legal_representative_name VARCHAR(255),
    age_range VARCHAR(30),

    created_at  TIMESTAMP NOT NULL DEFAULT now(),
    updated_at  TIMESTAMP NOT NULL DEFAULT now(),
    deleted_at  TIMESTAMP

);