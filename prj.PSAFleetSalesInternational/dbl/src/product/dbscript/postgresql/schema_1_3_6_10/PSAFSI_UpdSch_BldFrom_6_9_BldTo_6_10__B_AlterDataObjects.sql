/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

DROP TRIGGER IF EXISTS tu_ebo_external_bonus_log ON ebo_external_bonus_excluded_customer_log;
DROP TRIGGER IF EXISTS ti_ebo_external_bonus_log ON ebo_external_bonus_excluded_customer_log;

DROP TRIGGER IF EXISTS tu_ebo_external_bonus_log ON ebo_external_bonus_car_model_log;
DROP TRIGGER IF EXISTS ti_ebo_external_bonus_log ON ebo_external_bonus_car_model_log;

DROP TRIGGER IF EXISTS tu_ebo_external_bonus_log ON ebo_external_bonus_protocol_log;
DROP TRIGGER IF EXISTS ti_ebo_external_bonus_log ON ebo_external_bonus_protocol_log;

CREATE SEQUENCE s_ebo_external_bonus_payment
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_ebo_external_bonus_payment_log
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dbo_bonus_payment_trn
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


CREATE TABLE ebo_external_bonus_payment(
 external_bonus_payment_id Integer NOT NULL,
 external_system_id Integer NOT NULL,
 bonus_payment_id Integer NOT NULL,
 market_mandant_id Integer,
 external_data_ident Character varying(30),
 external_data_changed_at Timestamp(3),
 is_export_required Boolean NOT NULL,
 last_external_export_log_id Integer,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_ebo_external_bonus_payment_1 ON ebo_external_bonus_payment (external_system_id,market_mandant_id,external_data_ident)
WHERE external_data_ident is not null
;

CREATE INDEX idx_ebo_external_bonus_payment_1 ON ebo_external_bonus_payment (external_system_id)
;

CREATE INDEX idx_ebo_external_bonus_payment_2 ON ebo_external_bonus_payment (bonus_payment_id)
;

CREATE INDEX idx_ebo_external_bonus_payment_3 ON ebo_external_bonus_payment (market_mandant_id)
;

CREATE INDEX idx_ebo_external_bonus_payment_4 ON ebo_external_bonus_payment (last_external_export_log_id)
;

ALTER TABLE ebo_external_bonus_payment ADD CONSTRAINT pk_ebo_external_bonus_payment PRIMARY KEY (external_bonus_payment_id)
;

ALTER TABLE ebo_external_bonus_payment ADD CONSTRAINT ak_ebo_external_bonus_payment_1 UNIQUE (external_system_id,bonus_payment_id)
;

CREATE TRIGGER ti_ebo_external_bonus_payment
  BEFORE INSERT
  ON ebo_external_bonus_payment
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_ebo_external_bonus_payment
  BEFORE UPDATE
  ON ebo_external_bonus_payment
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE ebo_external_bonus_payment_log(
 external_bonus_payment_log_id Integer NOT NULL,
 external_system_log_id Integer NOT NULL,
 external_bonus_payment_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_ebo_external_bonus_payment_log_1 ON ebo_external_bonus_payment_log (external_system_log_id)
;

CREATE INDEX idx_ebo_external_bonus_payment_log_2 ON ebo_external_bonus_payment_log (external_bonus_payment_id)
;

ALTER TABLE ebo_external_bonus_payment_log ADD CONSTRAINT pk_ebo_external_bonus_payment_log PRIMARY KEY (external_bonus_payment_log_id)
;

ALTER TABLE ebo_external_bonus_payment_log ADD CONSTRAINT ak_ebo_external_bonus_payment_log_1 UNIQUE (external_system_log_id,external_bonus_payment_id)
;

CREATE TRIGGER ti_ebo_external_bonus_payment_log
  BEFORE INSERT
  ON ebo_external_bonus_payment_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_ebo_external_bonus_payment_log
  BEFORE UPDATE
  ON ebo_external_bonus_payment_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dbo_bonus_payment_trn(
 bonus_payment_trn_id Integer NOT NULL,
 bonus_payment_id Integer NOT NULL,
 transaction_id Integer NOT NULL,
 is_selected Boolean,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dbo_bonus_payment_trn_1 ON dbo_bonus_payment_trn (bonus_payment_id)
;

CREATE INDEX idx_dbo_bonus_payment_trn_2 ON dbo_bonus_payment_trn (transaction_id)
;

ALTER TABLE dbo_bonus_payment_trn ADD CONSTRAINT pk_dbo_bonus_payment_trn PRIMARY KEY (bonus_payment_trn_id)
;

ALTER TABLE dbo_bonus_payment_trn ADD CONSTRAINT ak_dbo_bonus_payment_trn_1 UNIQUE (bonus_payment_id,transaction_id)
;

CREATE TRIGGER ti_dbo_bonus_payment_trn
  BEFORE INSERT
  ON dbo_bonus_payment_trn
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dbo_bonus_payment_trn
  BEFORE UPDATE
  ON dbo_bonus_payment_trn
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

ALTER TABLE ebo_external_bonus_payment ADD CONSTRAINT rel_ebo_external_bonus_payment_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ebo_external_bonus_payment ADD CONSTRAINT rel_ebo_external_bonus_payment_2 FOREIGN KEY (bonus_payment_id) REFERENCES dbo_bonus_payment (bonus_payment_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ebo_external_bonus_payment ADD CONSTRAINT rel_ebo_external_bonus_payment_3 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ebo_external_bonus_payment_log ADD CONSTRAINT rel_ebo_external_bonus_payment_log_1 FOREIGN KEY (external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ebo_external_bonus_payment_log ADD CONSTRAINT rel_ebo_external_bonus_payment_log_2 FOREIGN KEY (external_bonus_payment_id) REFERENCES ebo_external_bonus_payment (external_bonus_payment_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ebo_external_bonus_payment ADD CONSTRAINT rel_ebo_external_bonus_payment_4 FOREIGN KEY (last_external_export_log_id) REFERENCES ebo_external_bonus_payment_log (external_bonus_payment_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dbo_bonus_payment_trn ADD CONSTRAINT rel_dbo_bonus_payment_trn_1 FOREIGN KEY (bonus_payment_id) REFERENCES dbo_bonus_payment (bonus_payment_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dbo_bonus_payment_trn ADD CONSTRAINT rel_dbo_bonus_payment_trn_2 FOREIGN KEY (transaction_id) REFERENCES dsy_transaction (transaction_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
