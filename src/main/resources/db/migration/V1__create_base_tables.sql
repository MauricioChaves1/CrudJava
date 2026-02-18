
CREATE TABLE users (

    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT now(),
    updated_at TIMESTAMP NOT NULL DEFAULT now(),
    deleted_at TIMESTAMP

);
CREATE UNIQUE INDEX ux_users_email ON users(email);

CREATE TABLE clients (

    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    trade_name VARCHAR(255),
    document VARCHAR(14) NOT NULL,
    email VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL,
    share_capital NUMERIC(18,2),
    business_unit_type VARCHAR(30) NOT NULL,
    update_in TIMESTAMPTZ,
    activity_start_date DATE,

    created_at TIMESTAMP NOT NULL DEFAULT now(),
    updated_at TIMESTAMP NOT NULL DEFAULT now(),
    deleted_at TIMESTAMP

);
CREATE UNIQUE INDEX ux_clients_document ON clients(document);

CREATE TABLE states (

    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,

    ibge_code INTEGER NOT NULL,       
    code VARCHAR(2) NOT NULL,         
    name VARCHAR(100) NOT NULL,
    region VARCHAR(30) NOT NULL,

    created_at TIMESTAMP NOT NULL DEFAULT now(),
    updated_at TIMESTAMP NOT NULL DEFAULT now(),
    deleted_at TIMESTAMP
);
CREATE UNIQUE INDEX ux_states_ibge_code ON states(ibge_code);
CREATE UNIQUE INDEX ux_states_code ON states(code);


CREATE TABLE cities (

    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,

    ibge_code INTEGER NOT NULL,       
    name VARCHAR(150) NOT NULL,

    state_code INTEGER NOT NULL,       
    siafi_id INTEGER,
    ddd VARCHAR(10),

    created_at TIMESTAMP NOT NULL DEFAULT now(),
    updated_at TIMESTAMP NOT NULL DEFAULT now(),
    deleted_at TIMESTAMP
);
CREATE UNIQUE INDEX ux_cities_ibge_code ON cities(ibge_code);
CREATE INDEX ix_cities_state_code ON cities(state_code);