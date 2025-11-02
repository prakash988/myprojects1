/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_esy_external_market
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


CREATE TABLE esy_external_market(
 external_market_id Integer NOT NULL,
 external_system_id Integer NOT NULL,
 market_id Integer NOT NULL,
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

CREATE INDEX idx_esy_external_market_1 ON esy_external_market (external_system_id)
;

CREATE INDEX idx_esy_external_market_2 ON esy_external_market (market_id)
;

CREATE UNIQUE INDEX uidx_esy_external_market_1 ON esy_external_market (external_system_id,external_data_ident)
WHERE external_data_ident is not null
;

ALTER TABLE esy_external_market ADD CONSTRAINT pk_esy_external_market PRIMARY KEY (external_market_id)
;

ALTER TABLE esy_external_market ADD CONSTRAINT ak_esy_external_market_1 UNIQUE (external_system_id,market_id)
;

CREATE TRIGGER ti_esy_external_market
  BEFORE INSERT
  ON esy_external_market
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_external_market
  BEFORE UPDATE
  ON esy_external_market
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


ALTER TABLE esy_external_market ADD CONSTRAINT rel_esy_external_market_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_external_market ADD CONSTRAINT rel_esy_external_market_2 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
