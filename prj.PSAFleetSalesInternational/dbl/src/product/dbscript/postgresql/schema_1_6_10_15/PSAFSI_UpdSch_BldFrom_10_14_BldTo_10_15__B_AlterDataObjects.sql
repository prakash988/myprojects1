/*
  Alter database objects

  (c) 2023 Baader Computer, Simon Kohout

*/


CREATE SEQUENCE s_epr_external_protocol_request
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_epr_external_protocol_request_log
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE TABLE epr_external_protocol_request(
                                           external_protocol_request_id Integer NOT NULL,
                                           external_system_id           Integer NOT NULL,
                                           protocol_request_id          Integer NOT NULL,
                                           market_mandant_id            Integer,
                                           external_data_changed_at     Timestamp(3),
                                           external_data_ident          Character varying(30),
                                           is_export_required           Boolean NOT NULL,
                                           last_external_export_log_id  Integer,
                                           create_date                  Timestamp(3),
                                           create_user_id               Integer,
                                           change_date                  Timestamp(3),
                                           change_user_id               Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_epr_external_protocol_request_1 ON epr_external_protocol_request (external_system_id)
;

CREATE INDEX idx_epr_external_protocol_request_2 ON epr_external_protocol_request (protocol_request_id)
;

CREATE INDEX idx_epr_external_protocol_request_3 ON epr_external_protocol_request (market_mandant_id)
;

CREATE UNIQUE INDEX uidx_epr_external_protocol_request_1 ON epr_external_protocol_request (external_system_id,market_mandant_id,external_data_ident)
;

CREATE INDEX idx_epr_external_protocol_request_4 ON epr_external_protocol_request (last_external_export_log_id)
;

ALTER TABLE epr_external_protocol_request ADD CONSTRAINT pk_epr_external_protocol_request PRIMARY KEY (external_protocol_request_id)
;

ALTER TABLE epr_external_protocol_request ADD CONSTRAINT ak_epr_external_protocol_request_1 UNIQUE (protocol_request_id)
;

CREATE TRIGGER ti_epr_external_protocol_request
  BEFORE INSERT
  ON epr_external_protocol_request
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_epr_external_protocol_request
  BEFORE UPDATE
  ON epr_external_protocol_request
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE epr_external_protocol_request_log(
 external_protocol_request_log_id Integer NOT NULL,
 external_system_log_id Integer NOT NULL,
 external_protocol_request_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_epr_external_protocol_request_log_1 ON epr_external_protocol_request_log (external_protocol_request_id)
;

CREATE INDEX idx_epr_external_protocol_request_log_2 ON epr_external_protocol_request_log (external_system_log_id)
;

ALTER TABLE epr_external_protocol_request_log ADD CONSTRAINT pk_epr_external_protocol_request_log PRIMARY KEY (external_protocol_request_log_id)
;

ALTER TABLE epr_external_protocol_request_log ADD CONSTRAINT ak_epr_external_protocol_request_log_1 UNIQUE (external_system_log_id,external_protocol_request_id)
;

CREATE TRIGGER ti_epr_external_protocol_request_log
  BEFORE INSERT
  ON epr_external_protocol_request_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_epr_external_protocol_request_log
  BEFORE UPDATE
  ON epr_external_protocol_request_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


ALTER TABLE epr_external_protocol_request ADD CONSTRAINT rel_epr_external_protocol_request_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_request ADD CONSTRAINT rel_epr_external_protocol_request_2 FOREIGN KEY (protocol_request_id) REFERENCES dpr_protocol_request (protocol_request_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_request ADD CONSTRAINT rel_epr_external_protocol_request_3 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_request ADD CONSTRAINT rel_epr_external_protocol_request_4 FOREIGN KEY (last_external_export_log_id) REFERENCES epr_external_protocol_request_log (external_protocol_request_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_request_log ADD CONSTRAINT rel_epr_protocol_request_log_1 FOREIGN KEY (external_protocol_request_id) REFERENCES epr_external_protocol_request (external_protocol_request_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_request_log ADD CONSTRAINT rel_epr_protocol_request_log_2 FOREIGN KEY (external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;


ALTER TABLE esy_arcad_actor ADD COLUMN ind_vl Boolean;
ALTER TABLE esy_arcad_actor ADD COLUMN ind_apvl Boolean;
ALTER TABLE esy_arcad_actor ADD COLUMN date_deb_vl Timestamp(3);
ALTER TABLE esy_arcad_actor ADD COLUMN date_fin_vl Timestamp(3);
ALTER TABLE esy_arcad_actor ADD COLUMN date_deb_apvl Timestamp(3);
ALTER TABLE esy_arcad_actor ADD COLUMN date_fin_apvl Timestamp(3);
ALTER TABLE esy_arcad_actor ADD COLUMN date_perte_vl Timestamp(3);
ALTER TABLE esy_arcad_actor ADD COLUMN date_perte_apvl Timestamp(3);

update esy_arcad_actor set ind_vl=false,ind_apvl=false;

ALTER TABLE esy_arcad_actor ALTER COLUMN ind_vl SET NOT NULL;
ALTER TABLE esy_arcad_actor ALTER COLUMN ind_apvl SET NOT NULL;

ALTER TABLE dsy_dealer ADD COLUMN commercial_cars_activities Boolean;
ALTER TABLE dsy_dealer ADD COLUMN commercial_cars_activities_valid_since Timestamp(3);
ALTER TABLE dsy_dealer ADD COLUMN commercial_cars_activities_valid_until Timestamp(3);
ALTER TABLE dsy_dealer ADD COLUMN commercial_cars_activities_terminated_at Timestamp(3);

update dsy_dealer set commercial_cars_activities=false;

ALTER TABLE dsy_dealer ALTER COLUMN commercial_cars_activities SET NOT NULL;
