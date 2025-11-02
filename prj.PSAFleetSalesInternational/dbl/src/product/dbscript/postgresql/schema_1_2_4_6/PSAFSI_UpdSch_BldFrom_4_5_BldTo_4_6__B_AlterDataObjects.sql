/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_dpr_protocol_authorization
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_authorization_car_model
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_authorization_discount
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_authorization_discount_history
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


ALTER TABLE dsy_system_configuration ADD is_discount_amount_supported Boolean;

begin transaction;

update dsy_system_configuration 
set is_discount_amount_supported = false;

commit;

ALTER TABLE dsy_system_configuration ALTER COLUMN is_discount_amount_supported SET NOT NULL;

CREATE TABLE dpr_protocol_authorization(
 protocol_authorization_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 protocol_authorization_level Character(1) NOT NULL
        CONSTRAINT protocol_authorization_level_check CHECK (protocol_authorization_level in ('S', 'H', 'K', 'E', 'Z')),
 protocol_behavior Character(1) NOT NULL
        CONSTRAINT protocol_behavior_type_check CHECK (protocol_behavior in ('S', 'T')),
 created_by Integer NOT NULL,
 created_at Timestamp(3) NOT NULL,
 changed_by Integer NOT NULL,
 changed_at Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_authorization_1 ON dpr_protocol_authorization (market_mandant_id)
;

CREATE INDEX idx_dpr_protocol_authorization_2 ON dpr_protocol_authorization (created_by)
;

CREATE INDEX idx_dpr_protocol_authorization_3 ON dpr_protocol_authorization (changed_by)
;

ALTER TABLE dpr_protocol_authorization ADD CONSTRAINT pk_dpr_protocol_authorization PRIMARY KEY (protocol_authorization_id)
;

ALTER TABLE dpr_protocol_authorization ADD CONSTRAINT ak_dpr_protocol_authorization_1 UNIQUE (market_mandant_id,protocol_authorization_level,protocol_behavior)
;

CREATE TRIGGER ti_dpr_protocol_authorization
  BEFORE INSERT
  ON dpr_protocol_authorization
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_authorization
  BEFORE UPDATE
  ON dpr_protocol_authorization
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_authorization_car_model(
 protocol_authorization_car_model_id Integer NOT NULL,
 protocol_authorization_id Integer NOT NULL,
 car_model_id Integer,
 external_car_line_id Integer,
 external_car_utilization_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dpr_protocol_authorization_car_model_1 CHECK ((car_model_id is not null and external_car_line_id is null and external_car_utilization_id is null) or
(car_model_id is null and external_car_line_id is not null and external_car_utilization_id is not null))
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_authorization_car_model_1 ON dpr_protocol_authorization_car_model (protocol_authorization_id)
;

CREATE INDEX idx_dpr_protocol_authorization_car_model_2 ON dpr_protocol_authorization_car_model (car_model_id)
;

CREATE INDEX idx_dpr_protocol_authorization_car_model_3 ON dpr_protocol_authorization_car_model (external_car_line_id)
;

CREATE INDEX idx_dpr_protocol_authorization_car_model_4 ON dpr_protocol_authorization_car_model (external_car_utilization_id)
;

CREATE UNIQUE INDEX uidx_dpr_protocol_authorization_car_model_1 ON dpr_protocol_authorization_car_model (protocol_authorization_id,car_model_id,external_car_line_id,external_car_utilization_id)
;

ALTER TABLE dpr_protocol_authorization_car_model ADD CONSTRAINT pk_dpr_protocol_authorization_car_model PRIMARY KEY (protocol_authorization_car_model_id)
;

CREATE TRIGGER ti_dpr_protocol_authorization_car_model
  BEFORE INSERT
  ON dpr_protocol_authorization_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_authorization_car_model
  BEFORE UPDATE
  ON dpr_protocol_authorization_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_authorization_discount(
 protocol_authorization_discount_id Integer NOT NULL,
 protocol_authorization_car_model_id Integer NOT NULL,
 promo_code_id Integer NOT NULL,
 discount_value_type Character(1) NOT NULL
        CONSTRAINT discount_value_type_check CHECK (discount_value_type in ('P', 'A')),
 discount Numeric(10,2),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_authorization_discount_1 ON dpr_protocol_authorization_discount (protocol_authorization_car_model_id)
;

CREATE INDEX idx_dpr_protocol_authorization_discount_2 ON dpr_protocol_authorization_discount (promo_code_id)
;

ALTER TABLE dpr_protocol_authorization_discount ADD CONSTRAINT pk_dpr_protocol_authorization_discount PRIMARY KEY (protocol_authorization_discount_id)
;

CREATE TRIGGER ti_dpr_protocol_authorization_discount
  BEFORE INSERT
  ON dpr_protocol_authorization_discount
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_authorization_discount
  BEFORE UPDATE
  ON dpr_protocol_authorization_discount
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_authorization_discount_history(
 protocol_authorization_discount_history_id Integer NOT NULL,
 protocol_authorization_discount_id Integer NOT NULL,
 discount Numeric(10,2),
 changed_by Integer NOT NULL,
 changed_at Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_authorization_discount_history_1 ON dpr_protocol_authorization_discount_history (protocol_authorization_discount_id)
;

CREATE INDEX idx_dpr_protocol_authorization_discount_history_2 ON dpr_protocol_authorization_discount_history (changed_by)
;

ALTER TABLE dpr_protocol_authorization_discount_history ADD CONSTRAINT pk_dpr_protocol_authorization_discount_history PRIMARY KEY (protocol_authorization_discount_history_id)
;

CREATE TRIGGER ti_dpr_protocol_authorization_discount_history
  BEFORE INSERT
  ON dpr_protocol_authorization_discount_history
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_authorization_discount_history
  BEFORE UPDATE
  ON dpr_protocol_authorization_discount_history
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


ALTER TABLE dpr_protocol_authorization ADD CONSTRAINT rel_dpr_protocol_authorization_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_authorization ADD CONSTRAINT rel_dpr_protocol_authorization_2 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_authorization ADD CONSTRAINT rel_dpr_protocol_authorization_3 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_authorization_car_model ADD CONSTRAINT rel_dpr_protocol_authorization_car_model_1 FOREIGN KEY (protocol_authorization_id) REFERENCES dpr_protocol_authorization (protocol_authorization_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_authorization_discount ADD CONSTRAINT rel_dpr_protocol_authorization_discount_1 FOREIGN KEY (protocol_authorization_car_model_id) REFERENCES dpr_protocol_authorization_car_model (protocol_authorization_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_authorization_car_model ADD CONSTRAINT rel_dpr_protocol_authorization_car_model_2 FOREIGN KEY (car_model_id) REFERENCES lca_car_model (car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_authorization_car_model ADD CONSTRAINT rel_dpr_protocol_authorization_car_model_3 FOREIGN KEY (external_car_line_id) REFERENCES eca_external_car_line (external_car_line_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_authorization_car_model ADD CONSTRAINT rel_dpr_protocol_authorization_car_model_4 FOREIGN KEY (external_car_utilization_id) REFERENCES eca_external_car_utilization (external_car_utilization_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_authorization_discount ADD CONSTRAINT rel_dpr_protocol_authorization_discount_2 FOREIGN KEY (promo_code_id) REFERENCES dpr_promo_code (promo_code_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_authorization_discount_history ADD CONSTRAINT rel_dpr_protocol_authorization_discount_history_1 FOREIGN KEY (protocol_authorization_discount_id) REFERENCES dpr_protocol_authorization_discount (protocol_authorization_discount_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_authorization_discount_history ADD CONSTRAINT rel_dpr_protocol_authorization_discount_history_2 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;


