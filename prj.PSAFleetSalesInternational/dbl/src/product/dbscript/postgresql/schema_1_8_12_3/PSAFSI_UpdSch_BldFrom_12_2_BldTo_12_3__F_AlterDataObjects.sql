/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_eca_external_car_brand
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


CREATE TABLE eca_external_car_brand(
 external_car_brand_id Integer NOT NULL,
 external_system_id Integer NOT NULL,
 car_brand_id Integer NOT NULL,
 market_id Integer,
 external_data_ident Character varying(30),
 external_data_changed_at Timestamp(3),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_eca_external_car_brand_1 ON eca_external_car_brand (external_system_id)
;

CREATE INDEX idx_eca_external_car_brand_2 ON eca_external_car_brand (car_brand_id)
;

CREATE INDEX idx_eca_external_car_brand_3 ON eca_external_car_brand (market_id)
;

CREATE UNIQUE INDEX uidx_eca_external_car_brand_1 ON eca_external_car_brand (external_system_id,car_brand_id,market_id)
;

CREATE UNIQUE INDEX uidx_eca_external_car_brand_2 ON eca_external_car_brand (external_system_id,market_id,external_data_ident)
WHERE external_data_ident is not null
;

ALTER TABLE eca_external_car_brand ADD CONSTRAINT pk_eca_external_car_brand PRIMARY KEY (external_car_brand_id)
;

CREATE TRIGGER ti_eca_external_car_brand
  BEFORE INSERT
  ON eca_external_car_brand
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_eca_external_car_brand
  BEFORE UPDATE
  ON eca_external_car_brand
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

ALTER TABLE eca_external_car_brand ADD CONSTRAINT rel_eca_external_car_brand_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE eca_external_car_brand ADD CONSTRAINT rel_eca_external_car_brand_2 FOREIGN KEY (car_brand_id) REFERENCES lca_car_brand (car_brand_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE eca_external_car_brand ADD CONSTRAINT rel_eca_external_car_brand_3 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
