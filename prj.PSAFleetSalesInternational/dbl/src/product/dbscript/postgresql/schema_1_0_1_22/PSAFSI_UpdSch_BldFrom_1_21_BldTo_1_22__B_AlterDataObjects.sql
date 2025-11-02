/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_eca_external_car_model
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_eca_external_car_model_log
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;



ALTER TABLE dcu_customer ADD customer_activity_code Character varying(30);

ALTER TABLE eca_external_car_model_version ADD last_external_system_log_id Integer;

CREATE INDEX idx_eca_external_car_model_version_2 ON eca_external_car_model_version (last_external_system_log_id);


CREATE TABLE eca_external_car_model(
 external_car_model_id Integer NOT NULL,
 external_system_id Integer NOT NULL,
 car_model_id Integer NOT NULL,
 external_car_model_type Character(1) NOT NULL
        CONSTRAINT external_car_model_type_check CHECK (external_car_model_type in ('C', 'V')),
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

CREATE UNIQUE INDEX uidx_eca_external_car_model_1 ON eca_external_car_model (external_system_id,external_data_ident,external_car_model_type)
WHERE external_data_ident is not null
;

CREATE INDEX idx_eca_external_car_model_1 ON eca_external_car_model (external_system_id)
;

CREATE INDEX idx_eca_external_car_model_2 ON eca_external_car_model (car_model_id)
;

CREATE INDEX idx_eca_external_car_model_3 ON eca_external_car_model (last_external_export_log_id)
;

ALTER TABLE eca_external_car_model ADD CONSTRAINT pk_eca_external_car_model PRIMARY KEY (external_car_model_id)
;

ALTER TABLE eca_external_car_model ADD CONSTRAINT ak_eca_external_car_model_1 UNIQUE (external_system_id,car_model_id,external_car_model_type)
;

CREATE TRIGGER ti_eca_external_car_model
  BEFORE INSERT
  ON eca_external_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_eca_external_car_model
  BEFORE UPDATE
  ON eca_external_car_model
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE eca_external_car_model_log(
 external_car_model_log_id Integer NOT NULL,
 external_system_log_id Integer NOT NULL,
 external_car_model_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_eca_external_car_model_log_1 ON eca_external_car_model_log (external_system_log_id)
;

CREATE INDEX idx_eca_external_car_model_log_2 ON eca_external_car_model_log (external_car_model_id)
;

ALTER TABLE eca_external_car_model_log ADD CONSTRAINT pk_eca_external_car_model_log PRIMARY KEY (external_car_model_log_id)
;

ALTER TABLE eca_external_car_model_log ADD CONSTRAINT ak_eca_external_car_model_log_1 UNIQUE (external_system_log_id,external_car_model_id)
;

CREATE TRIGGER ti_eca_external_car_model_log
  BEFORE INSERT
  ON eca_external_car_model_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_eca_external_car_model_log
  BEFORE UPDATE
  ON eca_external_car_model_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


ALTER TABLE eca_external_car_model_log ADD CONSTRAINT rel_eca_external_car_model_log_2 FOREIGN KEY (external_car_model_id) REFERENCES eca_external_car_model (external_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE eca_external_car_model ADD CONSTRAINT rel_eca_external_car_model_3 FOREIGN KEY (last_external_export_log_id) REFERENCES eca_external_car_model_log (external_car_model_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE eca_external_car_model_log ADD CONSTRAINT rel_eca_external_car_model_log_1 FOREIGN KEY (external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE eca_external_car_model ADD CONSTRAINT rel_eca_external_car_model_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE eca_external_car_model ADD CONSTRAINT rel_eca_external_car_model_2 FOREIGN KEY (car_model_id) REFERENCES lca_car_model (car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE eca_external_car_model_version ADD CONSTRAINT rel_eca_external_car_model_version_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

