ALTER TABLE cities
ADD CONSTRAINT fk_cities_state_ibge_code
FOREIGN KEY (state_code) REFERENCES states(ibge_code);

ALTER TABLE clients_address 
ADD CONSTRAINT fk_clients_address_client
FOREIGN KEY (client_id) REFERENCES clients(id);

ALTER TABLE clients_address
ADD CONSTRAINT fk_clients_address_cities
FOREIGN KEY (city_id) REFERENCES cities(id);

ALTER TABLE clients_partners
ADD CONSTRAINT fk_clients_partners_clients
FOREIGN KEY (client_id) REFERENCES clients(id);

ALTER TABLE clients_contacts
ADD CONSTRAINT fk_clients_contact_clients
FOREIGN KEY (client_id) REFERENCES clients(id);