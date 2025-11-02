/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/


CREATE SEQUENCE s_ebo_external_bonus_protocol
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_ebo_external_bonus_protocol_log
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_ebo_external_bonus_car_model_log
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_ebo_external_bonus_car_model
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_ebo_external_bonus_excluded_customer_log
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_ebo_external_bonus_excluded_customer
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;



ALTER TABLE dbo_bonus_car_model ADD is_deleted Boolean;

begin transaction;

update dbo_bonus_car_model
set is_deleted = false;

commit;


ALTER TABLE dbo_bonus_car_model ALTER COLUMN is_deleted SET NOT NULL;


ALTER TABLE dbo_bonus_excluded_customer ADD is_deleted Boolean;

begin transaction;

update dbo_bonus_excluded_customer
set is_deleted = false;

commit;

ALTER TABLE dbo_bonus_excluded_customer ALTER COLUMN is_deleted SET NOT NULL;


ALTER TABLE dbo_bonus_excluded_car_model ADD is_deleted Boolean;

begin transaction;

update dbo_bonus_excluded_car_model
set is_deleted = false;

commit;

ALTER TABLE dbo_bonus_excluded_car_model ALTER COLUMN is_deleted SET NOT NULL;



CREATE TABLE ebo_external_bonus_protocol(
 external_bonus_protocol_id Integer NOT NULL,
 external_system_id Integer NOT NULL,
 bonus_protocol_id Integer NOT NULL,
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

CREATE UNIQUE INDEX uidx_ebo_external_bonus_protocol_1 ON ebo_external_bonus_protocol (external_system_id,market_mandant_id,external_data_ident)
WHERE external_data_ident is not null
;

CREATE INDEX idx_ebo_external_bonus_protocol_1 ON ebo_external_bonus_protocol (external_system_id)
;

CREATE INDEX idx_ebo_external_bonus_protocol_2 ON ebo_external_bonus_protocol (bonus_protocol_id)
;

CREATE INDEX idx_ebo_external_bonus_protocol_3 ON ebo_external_bonus_protocol (market_mandant_id)
;

CREATE INDEX idx_ebo_external_bonus_protocol_4 ON ebo_external_bonus_protocol (last_external_export_log_id)
;

ALTER TABLE ebo_external_bonus_protocol ADD CONSTRAINT pk_ebo_external_bonus_protocol PRIMARY KEY (external_bonus_protocol_id)
;

ALTER TABLE ebo_external_bonus_protocol ADD CONSTRAINT ak_ebo_external_bonus_protocol_1 UNIQUE (external_system_id,bonus_protocol_id)
;

CREATE TRIGGER ti_ebo_external_bonus_protocol
  BEFORE INSERT
  ON ebo_external_bonus_protocol
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_ebo_external_bonus_protocol
  BEFORE UPDATE
  ON ebo_external_bonus_protocol
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE ebo_external_bonus_protocol_log(
 external_bonus_protocol_log_id Integer NOT NULL,
 external_system_log_id Integer NOT NULL,
 external_bonus_protocol_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_ebo_external_bonus_protocol_log_1 ON ebo_external_bonus_protocol_log (external_system_log_id)
;

CREATE INDEX idx_ebo_external_bonus_protocol_log_2 ON ebo_external_bonus_protocol_log (external_bonus_protocol_id)
;

ALTER TABLE ebo_external_bonus_protocol_log ADD CONSTRAINT pk_ebo_external_bonus_protocol_log PRIMARY KEY (external_bonus_protocol_log_id)
;

ALTER TABLE ebo_external_bonus_protocol_log ADD CONSTRAINT ak_ebo_external_bonus_protocol_log_1 UNIQUE (external_system_log_id,external_bonus_protocol_id)
;

CREATE TRIGGER ti_ebo_external_bonus_log
  BEFORE INSERT
  ON ebo_external_bonus_protocol_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_ebo_external_bonus_log
  BEFORE UPDATE
  ON ebo_external_bonus_protocol_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

CREATE TRIGGER ti_ebo_external_bonus_protocol_log
  BEFORE INSERT
  ON ebo_external_bonus_protocol_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_ebo_external_bonus_protocol_log
  BEFORE UPDATE
  ON ebo_external_bonus_protocol_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE ebo_external_bonus_car_model_log(
 external_bonus_car_model_log_id Integer NOT NULL,
 external_system_log_id Integer NOT NULL,
 external_bonus_car_model_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_ebo_external_bonus_car_model_log_1 ON ebo_external_bonus_car_model_log (external_system_log_id)
;

CREATE INDEX idx_ebo_external_bonus_car_model_log_2 ON ebo_external_bonus_car_model_log (external_bonus_car_model_id)
;

ALTER TABLE ebo_external_bonus_car_model_log ADD CONSTRAINT pk_ebo_external_bonus_car_model_log PRIMARY KEY (external_bonus_car_model_log_id)
;

ALTER TABLE ebo_external_bonus_car_model_log ADD CONSTRAINT ak_ebo_external_bonus_car_model_log_1 UNIQUE (external_system_log_id,external_bonus_car_model_id)
;

CREATE TRIGGER ti_ebo_external_bonus_log
  BEFORE INSERT
  ON ebo_external_bonus_car_model_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_ebo_external_bonus_log
  BEFORE UPDATE
  ON ebo_external_bonus_car_model_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

CREATE TRIGGER ti_ebo_external_bonus_car_model_log
  BEFORE INSERT
  ON ebo_external_bonus_car_model_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_ebo_external_bonus_car_model_log
  BEFORE UPDATE
  ON ebo_external_bonus_car_model_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE ebo_external_bonus_car_model(
 external_bonus_car_model_id Integer NOT NULL,
 external_system_id Integer NOT NULL,
 bonus_car_model_id Integer,
 bonus_excluded_car_model_id Integer,
 market_mandant_id Integer,
 external_data_ident Character varying(30),
 external_data_changed_at Timestamp(3),
 is_export_required Boolean NOT NULL,
 last_external_export_log_id Integer,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_ebo_external_bonus_car_model_1 CHECK ((bonus_car_model_id is not null and bonus_excluded_car_model_id is null) or
(bonus_car_model_id is null and bonus_excluded_car_model_id is not null))
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_ebo_external_bonus_car_model_1 ON ebo_external_bonus_car_model (external_system_id,market_mandant_id,external_data_ident)
WHERE external_data_ident is not null
;

CREATE INDEX idx_ebo_external_bonus_car_model_1 ON ebo_external_bonus_car_model (external_system_id)
;

CREATE INDEX idx_ebo_external_bonus_car_model_2 ON ebo_external_bonus_car_model (bonus_car_model_id)
;

CREATE INDEX idx_ebo_external_bonus_car_model_4 ON ebo_external_bonus_car_model (market_mandant_id)
;

CREATE INDEX idx_ebo_external_bonus_car_model_5 ON ebo_external_bonus_car_model (last_external_export_log_id)
;

CREATE INDEX idx_ebo_external_bonus_car_model_3 ON ebo_external_bonus_car_model (bonus_excluded_car_model_id)
;

CREATE INDEX uidx_ebo_external_bonus_car_model_2 ON ebo_external_bonus_car_model (external_system_id,bonus_car_model_id,bonus_excluded_car_model_id)
;

ALTER TABLE ebo_external_bonus_car_model ADD CONSTRAINT pk_ebo_external_bonus_car_model PRIMARY KEY (external_bonus_car_model_id)
;

CREATE TRIGGER ti_ebo_external_bonus_car_model
  BEFORE INSERT
  ON ebo_external_bonus_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_ebo_external_bonus_car_model
  BEFORE UPDATE
  ON ebo_external_bonus_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE ebo_external_bonus_excluded_customer_log(
 external_bonus_excluded_customer_log_id Integer NOT NULL,
 external_system_log_id Integer NOT NULL,
 external_bonus_excluded_customer_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_ebo_external_bonus_excluded_customer_log_1 ON ebo_external_bonus_excluded_customer_log (external_system_log_id)
;

CREATE INDEX idx_ebo_external_bonus_excluded_customer_log_2 ON ebo_external_bonus_excluded_customer_log (external_bonus_excluded_customer_id)
;

ALTER TABLE ebo_external_bonus_excluded_customer_log ADD CONSTRAINT pk_ebo_external_bonus_excluded_customer_log PRIMARY KEY (external_bonus_excluded_customer_log_id)
;

ALTER TABLE ebo_external_bonus_excluded_customer_log ADD CONSTRAINT ak_ebo_external_bonus_excluded_customer_log_1 UNIQUE (external_system_log_id,external_bonus_excluded_customer_id)
;

CREATE TRIGGER ti_ebo_external_bonus_log
  BEFORE INSERT
  ON ebo_external_bonus_excluded_customer_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_ebo_external_bonus_log
  BEFORE UPDATE
  ON ebo_external_bonus_excluded_customer_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

CREATE TRIGGER ti_ebo_external_bonus_excluded_customer_log
  BEFORE INSERT
  ON ebo_external_bonus_excluded_customer_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_ebo_external_bonus_excluded_customer_log
  BEFORE UPDATE
  ON ebo_external_bonus_excluded_customer_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE ebo_external_bonus_excluded_customer(
 external_bonus_excluded_customer_id Integer NOT NULL,
 external_system_id Integer NOT NULL,
 bonus_excluded_customer_id Integer NOT NULL,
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

CREATE UNIQUE INDEX uidx_ebo_external_bonus_excluded_customer_1 ON ebo_external_bonus_excluded_customer (external_system_id,market_mandant_id,external_data_ident)
WHERE external_data_ident is not null
;

CREATE INDEX idx_ebo_external_bonus_excluded_customer_1 ON ebo_external_bonus_excluded_customer (external_system_id)
;

CREATE INDEX idx_ebo_external_bonus_excluded_customer_2 ON ebo_external_bonus_excluded_customer (bonus_excluded_customer_id)
;

CREATE INDEX idx_ebo_external_bonus_excluded_customer_3 ON ebo_external_bonus_excluded_customer (market_mandant_id)
;

CREATE INDEX idx_ebo_external_bonus_excluded_customer_4 ON ebo_external_bonus_excluded_customer (last_external_export_log_id)
;

ALTER TABLE ebo_external_bonus_excluded_customer ADD CONSTRAINT pk_ebo_external_bonus_excluded_customer PRIMARY KEY (external_bonus_excluded_customer_id)
;

ALTER TABLE ebo_external_bonus_excluded_customer ADD CONSTRAINT ak_ebo_external_bonus_excluded_customer_1 UNIQUE (external_system_id,bonus_excluded_customer_id)
;

CREATE TRIGGER ti_ebo_external_bonus_excluded_customer
  BEFORE INSERT
  ON ebo_external_bonus_excluded_customer
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_ebo_external_bonus_excluded_customer
  BEFORE UPDATE
  ON ebo_external_bonus_excluded_customer
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



ALTER TABLE ebo_external_bonus_protocol ADD CONSTRAINT rel_ebo_external_bonus_protocol_4 FOREIGN KEY (last_external_export_log_id) REFERENCES ebo_external_bonus_protocol_log (external_bonus_protocol_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ebo_external_bonus_protocol_log ADD CONSTRAINT rel_ebo_external_bonus_protocol_log_2 FOREIGN KEY (external_bonus_protocol_id) REFERENCES ebo_external_bonus_protocol (external_bonus_protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ebo_external_bonus_protocol ADD CONSTRAINT rel_ebo_external_bonus_protocol_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ebo_external_bonus_protocol ADD CONSTRAINT rel_ebo_external_bonus_protocol_2 FOREIGN KEY (bonus_protocol_id) REFERENCES dbo_bonus_protocol (bonus_protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ebo_external_bonus_protocol ADD CONSTRAINT rel_ebo_external_bonus_protocol_3 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ebo_external_bonus_car_model_log ADD CONSTRAINT rel_ebo_external_bonus_car_model_log_2 FOREIGN KEY (external_bonus_car_model_id) REFERENCES ebo_external_bonus_car_model (external_bonus_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ebo_external_bonus_car_model ADD CONSTRAINT rel_ebo_external_bonus_car_model_5 FOREIGN KEY (last_external_export_log_id) REFERENCES ebo_external_bonus_car_model_log (external_bonus_car_model_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ebo_external_bonus_car_model ADD CONSTRAINT rel_ebo_external_bonus_car_model_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ebo_external_bonus_car_model ADD CONSTRAINT rel_ebo_external_bonus_car_model_2 FOREIGN KEY (bonus_car_model_id) REFERENCES dbo_bonus_car_model (bonus_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ebo_external_bonus_car_model ADD CONSTRAINT rel_ebo_external_bonus_car_model_3 FOREIGN KEY (bonus_excluded_car_model_id) REFERENCES dbo_bonus_excluded_car_model (bonus_excluded_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ebo_external_bonus_car_model ADD CONSTRAINT rel_ebo_external_bonus_car_model_4 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ebo_external_bonus_protocol_log ADD CONSTRAINT rel_ebo_external_bonus_protocol_log_1 FOREIGN KEY (external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ebo_external_bonus_car_model_log ADD CONSTRAINT rel_ebo_external_bonus_car_model_log_1 FOREIGN KEY (external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ebo_external_bonus_excluded_customer_log ADD CONSTRAINT rel_ebo_external_bonus_excluded_customer_log_2 FOREIGN KEY (external_bonus_excluded_customer_id) REFERENCES ebo_external_bonus_excluded_customer (external_bonus_excluded_customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ebo_external_bonus_excluded_customer ADD CONSTRAINT rel_ebo_external_bonus_excluded_customer_4 FOREIGN KEY (last_external_export_log_id) REFERENCES ebo_external_bonus_excluded_customer_log (external_bonus_excluded_customer_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ebo_external_bonus_excluded_customer ADD CONSTRAINT rel_ebo_external_bonus_excluded_customer_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ebo_external_bonus_excluded_customer ADD CONSTRAINT rel_ebo_external_bonus_excluded_customer_2 FOREIGN KEY (bonus_excluded_customer_id) REFERENCES dbo_bonus_excluded_customer (bonus_excluded_customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ebo_external_bonus_excluded_customer ADD CONSTRAINT rel_ebo_external_bonus_excluded_customer_3 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ebo_external_bonus_excluded_customer_log ADD CONSTRAINT rel_ebo_external_bonus_excluded_customer_log_1 FOREIGN KEY (external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
