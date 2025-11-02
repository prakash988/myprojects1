/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_dbo_bonus_car_model
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_ebo_external_bonus
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_ebo_external_bonus_log
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dbo_bonus_exclusion
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dbo_bonus_excluded_customer
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dbo_bonus_excluded_car_model
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;



ALTER TABLE dbo_bonus ALTER COLUMN bonus_calculation_type DROP NOT NULL;
ALTER TABLE dbo_bonus ADD total_target_volume Integer;
ALTER TABLE dbo_bonus ADD price_per_car Numeric(10,2);
ALTER TABLE dbo_bonus ADD bonus_payment_schedule_type Character(1)
        CONSTRAINT bonus_payment_schedule_type_check CHECK (bonus_payment_schedule_type in ('W', 'M', 'Y'));
ALTER TABLE dbo_bonus ADD bonus_payment_recipient_type Character(1)
        CONSTRAINT bonus_payment_recipient_type_check CHECK (bonus_payment_recipient_type in ('C', 'R'));


begin transaction;

update dbo_bonus
set total_target_volume = 100, bonus_payment_schedule_type = 'M', bonus_payment_recipient_type = 'C',
    price_per_car = case when bonus_calculation_type in ('C', 'G') then 100 else null end;

commit;

ALTER TABLE dbo_bonus ADD CONSTRAINT check_dbo_bonus_2 CHECK (bonus_state in ('P', 'C') or 
(bonus_calculation_type is not null and total_target_volume is not null and 
 bonus_payment_schedule_type is not null and bonus_payment_recipient_type is not null and
 (price_per_car is not null or bonus_calculation_type in ('C', 'G'))));

CREATE TABLE dbo_bonus_car_model(
 bonus_car_model_id Integer NOT NULL,
 bonus_id Integer NOT NULL,
 car_model_id Integer NOT NULL,
 target_volume Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dbo_bonus_car_model_1 ON dbo_bonus_car_model (bonus_id)
;

CREATE INDEX idx_dbo_bonus_car_model_2 ON dbo_bonus_car_model (car_model_id)
;

ALTER TABLE dbo_bonus_car_model ADD CONSTRAINT pk_dbo_bonus_car_model PRIMARY KEY (bonus_car_model_id)
;

ALTER TABLE dbo_bonus_car_model ADD CONSTRAINT ak_dbo_bonus_car_model_1 UNIQUE (bonus_id,car_model_id)
;

CREATE TRIGGER ti_dbo_bonus_car_model
  BEFORE INSERT
  ON dbo_bonus_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dbo_bonus_car_model
  BEFORE UPDATE
  ON dbo_bonus_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE ebo_external_bonus(
 external_bonus_id Integer NOT NULL,
 external_system_id Integer NOT NULL,
 bonus_id Integer NOT NULL,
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

CREATE UNIQUE INDEX uidx_ebo_external_bonus_1 ON ebo_external_bonus (external_system_id,market_mandant_id,external_data_ident)
WHERE external_data_ident is not null
;

CREATE INDEX idx_ebo_external_bonus_1 ON ebo_external_bonus (external_system_id)
;

CREATE INDEX idx_ebo_external_bonus_2 ON ebo_external_bonus (bonus_id)
;

CREATE INDEX idx_ebo_external_bonus_3 ON ebo_external_bonus (market_mandant_id)
;

CREATE INDEX idx_ebo_external_bonus_4 ON ebo_external_bonus (last_external_export_log_id)
;

ALTER TABLE ebo_external_bonus ADD CONSTRAINT pk_ebo_external_bonus PRIMARY KEY (external_bonus_id)
;

ALTER TABLE ebo_external_bonus ADD CONSTRAINT ak_ebo_external_bonus_1 UNIQUE (external_system_id,bonus_id)
;

CREATE TRIGGER ti_ebo_external_bonus
  BEFORE INSERT
  ON ebo_external_bonus
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_ebo_external_bonus
  BEFORE UPDATE
  ON ebo_external_bonus
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE ebo_external_bonus_log(
 external_bonus_log_id Integer NOT NULL,
 external_system_log_id Integer NOT NULL,
 external_bonus_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_ebo_external_bonus_log_1 ON ebo_external_bonus_log (external_system_log_id)
;

CREATE INDEX idx_ebo_external_bonus_log_2 ON ebo_external_bonus_log (external_bonus_id)
;

ALTER TABLE ebo_external_bonus_log ADD CONSTRAINT pk_ebo_external_bonus_log PRIMARY KEY (external_bonus_log_id)
;

ALTER TABLE ebo_external_bonus_log ADD CONSTRAINT ak_ebo_external_bonus_log_1 UNIQUE (external_system_log_id,external_bonus_id)
;

CREATE TRIGGER ti_ebo_external_bonus_log
  BEFORE INSERT
  ON ebo_external_bonus_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_ebo_external_bonus_log
  BEFORE UPDATE
  ON ebo_external_bonus_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dbo_bonus_exclusion(
 bonus_exclusion_id Integer NOT NULL,
 bonus_id Integer NOT NULL,
 bonus_exclusion_condition_type Character(1) NOT NULL
        CONSTRAINT bonus_exclusion_condition_type_check CHECK (bonus_exclusion_condition_type in ('S', 'L', 'C', 'U')),
 bonus_exclusion_type Character(1) NOT NULL
        CONSTRAINT bonus_exclusion_type_check CHECK (bonus_exclusion_type in ('C', 'P')),
 valid_since Timestamp(3) NOT NULL,
 valid_until Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dbo_bonus_exclusion_1 ON dbo_bonus_exclusion (bonus_id)
;

ALTER TABLE dbo_bonus_exclusion ADD CONSTRAINT pk_dbo_bonus_exclusion PRIMARY KEY (bonus_exclusion_id)
;

ALTER TABLE dbo_bonus_exclusion ADD CONSTRAINT ak_dbo_bonus_exclusion_1 UNIQUE (bonus_id,bonus_exclusion_condition_type)
;

CREATE TRIGGER ti_dbo_bonus_exclusion
  BEFORE INSERT
  ON dbo_bonus_exclusion
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dbo_bonus_exclusion
  BEFORE UPDATE
  ON dbo_bonus_exclusion
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dbo_bonus_excluded_customer(
 bonus_excluded_customer_id Integer NOT NULL,
 bonus_exclusion_id Integer NOT NULL,
 customer_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dbo_bonus_excluded_customer_1 ON dbo_bonus_excluded_customer (bonus_exclusion_id)
;

CREATE INDEX idx_dbo_bonus_excluded_customer_2 ON dbo_bonus_excluded_customer (customer_id)
;

ALTER TABLE dbo_bonus_excluded_customer ADD CONSTRAINT pk_dbo_bonus_excluded_customer PRIMARY KEY (bonus_excluded_customer_id)
;

ALTER TABLE dbo_bonus_excluded_customer ADD CONSTRAINT ak_dbo_bonus_excluded_customer_1 UNIQUE (bonus_exclusion_id,customer_id)
;

CREATE TRIGGER ti_dbo_bonus_excluded_customer
  BEFORE INSERT
  ON dbo_bonus_excluded_customer
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dbo_bonus_excluded_customer
  BEFORE UPDATE
  ON dbo_bonus_excluded_customer
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dbo_bonus_excluded_car_model(
 bonus_excluded_car_model_id Integer NOT NULL,
 bonus_exclusion_id Integer NOT NULL,
 car_model_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dbo_bonus_excluded_car_model_1 ON dbo_bonus_excluded_car_model (bonus_exclusion_id)
;

CREATE INDEX idx_dbo_bonus_excluded_car_model_2 ON dbo_bonus_excluded_car_model (car_model_id)
;

ALTER TABLE dbo_bonus_excluded_car_model ADD CONSTRAINT pk_dbo_bonus_excluded_car_model PRIMARY KEY (bonus_excluded_car_model_id)
;

ALTER TABLE dbo_bonus_excluded_car_model ADD CONSTRAINT ak_dbo_bonus_excluded_car_model_1 UNIQUE (bonus_exclusion_id,car_model_id)
;

CREATE TRIGGER ti_dbo_bonus_excluded_car_model
  BEFORE INSERT
  ON dbo_bonus_excluded_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dbo_bonus_excluded_car_model
  BEFORE UPDATE
  ON dbo_bonus_excluded_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dbo_bonus_car_utilization_exclusion(
 bonus_exclusion_id Integer NOT NULL,
 car_utilization_type Character(1) NOT NULL
        CONSTRAINT car_utilization_type_check CHECK (car_utilization_type in ('P', 'C')),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX uidx_dbo_bonus_car_utilization_exclusion_1 ON dbo_bonus_car_utilization_exclusion (bonus_exclusion_id)
;

ALTER TABLE dbo_bonus_car_utilization_exclusion ADD CONSTRAINT pk_dbo_bonus_car_utilization_exclusion PRIMARY KEY (bonus_exclusion_id)
;

CREATE TRIGGER ti_dbo_bonus_car_utilization_exclusion
  BEFORE INSERT
  ON dbo_bonus_car_utilization_exclusion
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dbo_bonus_car_utilization_exclusion
  BEFORE UPDATE
  ON dbo_bonus_car_utilization_exclusion
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


ALTER TABLE dbo_bonus_car_model ADD CONSTRAINT rel_dbo_bonus_car_model_1 FOREIGN KEY (bonus_id) REFERENCES dbo_bonus (bonus_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dbo_bonus_car_model ADD CONSTRAINT rel_dbo_bonus_car_model_2 FOREIGN KEY (car_model_id) REFERENCES lca_car_model (car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ebo_external_bonus_log ADD CONSTRAINT rel_ebo_external_bonus_log_2 FOREIGN KEY (external_bonus_id) REFERENCES ebo_external_bonus (external_bonus_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ebo_external_bonus ADD CONSTRAINT rel_ebo_external_bonus_4 FOREIGN KEY (last_external_export_log_id) REFERENCES ebo_external_bonus_log (external_bonus_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ebo_external_bonus ADD CONSTRAINT rel_ebo_external_bonus_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ebo_external_bonus ADD CONSTRAINT rel_ebo_external_bonus_2 FOREIGN KEY (bonus_id) REFERENCES dbo_bonus (bonus_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ebo_external_bonus ADD CONSTRAINT rel_ebo_external_bonus_3 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE ebo_external_bonus_log ADD CONSTRAINT rel_ebo_external_bonus_log_1 FOREIGN KEY (external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dbo_bonus_exclusion ADD CONSTRAINT rel_dbo_bonus_exclusion_1 FOREIGN KEY (bonus_id) REFERENCES dbo_bonus (bonus_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dbo_bonus_excluded_customer ADD CONSTRAINT rel_dbo_bonus_excluded_customer_1 FOREIGN KEY (bonus_exclusion_id) REFERENCES dbo_bonus_exclusion (bonus_exclusion_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dbo_bonus_excluded_customer ADD CONSTRAINT rel_dbo_bonus_excluded_customer_2 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dbo_bonus_excluded_car_model ADD CONSTRAINT rel_dbo_bonus_excluded_car_model_1 FOREIGN KEY (bonus_exclusion_id) REFERENCES dbo_bonus_exclusion (bonus_exclusion_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dbo_bonus_excluded_car_model ADD CONSTRAINT rel_dbo_bonus_excluded_car_model_2 FOREIGN KEY (car_model_id) REFERENCES lca_car_model (car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dbo_bonus_car_utilization_exclusion ADD CONSTRAINT rel_dbo_bonus_car_utilization_exclusion_1 FOREIGN KEY (bonus_exclusion_id) REFERENCES dbo_bonus_exclusion (bonus_exclusion_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
