/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/


CREATE SEQUENCE s_lsy_system_shared_lock
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


CREATE TABLE lsy_system_shared_lock(
 system_shared_lock_id Integer NOT NULL,
 system_shared_lock_code Character varying(30) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

ALTER TABLE lsy_system_shared_lock ADD CONSTRAINT pk_lsy_system_shared_lock PRIMARY KEY (system_shared_lock_id)
;

ALTER TABLE lsy_system_shared_lock ADD CONSTRAINT ak_lsy_system_shared_lock_1 UNIQUE (system_shared_lock_code)
;

CREATE TRIGGER ti_lsy_system_shared_lock
  BEFORE INSERT
  ON lsy_system_shared_lock
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_system_shared_lock
  BEFORE UPDATE
  ON lsy_system_shared_lock
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


ALTER TABLE dpr_scoring_group_protocol_type
  ALTER COLUMN points_from TYPE Numeric(6,2)
;


ALTER TABLE dpr_scoring_group_protocol_type
  ALTER COLUMN points_to TYPE Numeric(6,2)
;


ALTER TABLE dpr_scoring_kpi_point
  ALTER COLUMN points TYPE Numeric(6,2)
;
