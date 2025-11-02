/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/



CREATE SEQUENCE s_esy_cronos_lo1x
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


CREATE TABLE esy_cronos_lo1x(
 cronos_lo1x_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 top_appli Character varying(50),
 date_extraction Timestamp(3),
 num_aff Character varying(10) NOT NULL,
 num_lot_aff Character varying(5) NOT NULL,
 date_liv_lot Timestamp(3),
 modif_tva Character varying(1),
 adliv_psv Character varying(7),
 adliv_occu Character varying(2),
 adliv_type Character varying(1),
 lot_bloque Character varying(1),
 date_prev_deblc Timestamp(3),
 ad_pays Character varying(2),
 ad_rue Character varying(128),
 ad_lieu Character varying(128),
 ad_cp Character varying(32),
 ad_ville Character varying(128),
 user_creation Character varying(8),
 date_creation Timestamp(3),
 date_modif Timestamp(3),
 user_modif Character varying(8),
 ad Character varying(9),
 ad_libelle Character varying(128),
 quantite Character varying(5),
 is_deleted Boolean NOT NULL,
 last_external_system_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_cronos_lo1x_1 ON esy_cronos_lo1x (market_mandant_id)
;

CREATE INDEX idx_esy_cronos_lo1x_2 ON esy_cronos_lo1x (last_external_system_log_id)
;

ALTER TABLE esy_cronos_lo1x ADD CONSTRAINT pk_esy_cronos_lo1x PRIMARY KEY (cronos_lo1x_id)
;

ALTER TABLE esy_cronos_lo1x ADD CONSTRAINT ak_esy_cronos_lo1x_1 UNIQUE (market_mandant_id,num_aff,num_lot_aff)
;

CREATE TRIGGER ti_esy_cronos_lo1x
  BEFORE INSERT
  ON esy_cronos_lo1x
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_cronos_lo1x
  BEFORE UPDATE
  ON esy_cronos_lo1x
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

ALTER TABLE esy_cronos_lo1x ADD CONSTRAINT rel_esy_cronos_lo1x_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_cronos_lo1x ADD CONSTRAINT rel_esy_cronos_lo1x_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
