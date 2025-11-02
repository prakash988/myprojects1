/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_external_system_log_for_grid;
DROP VIEW v_protocol_type_for_grid;
DROP VIEW v_protocol_base_condition_for_grid;
DROP VIEW v_external_car_for_grid;


ALTER TABLE lsy_external_system DROP CONSTRAINT rel_lsy_external_system_1;
DROP INDEX idx_lsy_external_system_1;
ALTER TABLE lsy_external_system DROP CONSTRAINT ak_lsy_external_system_1;


CREATE FUNCTION resolveProtocolBaseConditionLifecycleState(aValidSince timestamp without time zone,
aValidUntil timestamp without time zone,
aDocumentId bigint)
RETURNS Character(1)
 LANGUAGE plpgsql
 VOLATILE
AS
$$
begin
  if (aDocumentId is null) then
    return 'C'; 
  end if;
 
  return resolveDataLifecycleState(aValidSince, aValidUntil);
end;
$$
;

CREATE SEQUENCE s_spr_spring_session
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_leaser
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


ALTER TABLE dsy_user ADD external_invalid_user_roles Text;
ALTER TABLE dsy_user ADD external_corrupted_user_roles Text;

ALTER TABLE dsy_user DROP COLUMN password;
ALTER TABLE dsy_user DROP COLUMN password_encryption_type;

ALTER TABLE dsy_user RENAME COLUMN login_name to username;


ALTER TABLE dpr_protocol_type ADD 
 protocol_buyback_type Character(1) 
        CONSTRAINT protocol_buyback_type_check CHECK (protocol_buyback_type in ('N', 'S', 'L'));

begin transaction;

update dpr_protocol_type
set protocol_buyback_type = 'N';

commit;

ALTER TABLE dpr_protocol_type ALTER COLUMN protocol_buyback_type SET NOT NULL;


ALTER TABLE dpr_protocol_base_condition DROP COLUMN is_buyback;

ALTER TABLE dpr_protocol_base_condition ADD protocol_base_condition_name Character varying(100);

begin transaction;

update dpr_protocol_base_condition
set protocol_base_condition_name = (select pt.protocol_type_name from dpr_protocol_type pt where pt.protocol_type_id = dpr_protocol_base_condition.protocol_type_id);

commit;

ALTER TABLE dpr_protocol_base_condition ALTER COLUMN protocol_base_condition_name SET NOT NULL;


ALTER TABLE dsy_external_system_log ADD market_id Integer;
ALTER TABLE dsy_external_system_log ADD mandant_id Integer;
 
ALTER TABLE dsy_external_system_log ADD CONSTRAINT check_dsy_external_system_log_1 CHECK ((market_id is null and mandant_id is null) or
(market_id is not null));

CREATE INDEX idx_dsy_external_system_log_4 ON dsy_external_system_log (market_id);
CREATE INDEX idx_dsy_external_system_log_5 ON dsy_external_system_log (mandant_id);

begin transaction;

update dsy_external_system_log
set market_id = 2, 
    mandant_id = (select es.mandant_id from lsy_external_system es where es.external_system_id = dsy_external_system_log.external_system_id), 
	external_system_id = mod(external_system_id, 100);

update ecu_external_customer_person
set external_system_id = mod(external_system_id, 100);

delete from ecu_external_customer
where external_system_id >= 100 and exists (select 1 from ecu_external_customer ec where ec.customer_id = ecu_external_customer.customer_id and ec.external_system_id = mod(ecu_external_customer.external_system_id, 100));

delete from ecu_external_customer
where external_system_id >= 100 and exists (select 1 from ecu_external_customer ec where ec.external_customer_ident = ecu_external_customer.external_customer_ident and ec.external_system_id = mod(ecu_external_customer.external_system_id, 100));

update ecu_external_customer
set external_system_id = mod(external_system_id, 100);

update esy_external_dealer_person
set external_system_id = mod(external_system_id, 100);

delete from lsy_external_system
where mandant_id <> 1;

update lsy_external_system
set external_system_code = 'BKO', external_system_name = 'BKO'
where external_system_id = 2;

update lsy_external_system
set external_system_code = 'OPV', external_system_name = 'OPV'
where external_system_id = 3;

update lsy_external_system
set external_system_code = 'ARCAD', external_system_name = 'ARCAD'
where external_system_id = 4;

update lsy_external_system
set external_system_code = 'SSO', external_system_name = 'PSAFS SSO'
where external_system_id = 5;

update lsy_external_system
set external_system_code = 'DIALOG', external_system_name = 'DIALOG'
where external_system_id = 6;

update lsy_external_system
set external_system_code = 'ESSOR', external_system_name = 'ESSOR'
where external_system_id = 7;

update lsy_external_system
set external_system_code = 'PF', external_system_name = 'PROFLEETS'
where external_system_id = 8;

update lsy_external_system
set external_system_code = 'GEOS', external_system_name = 'GEOS'
where external_system_id = 9;

update lsy_external_system
set external_system_code = 'PB', external_system_name = 'PSA Bank'
where external_system_id = 10;

commit;

ALTER TABLE lsy_external_system DROP COLUMN mandant_id;
ALTER TABLE lsy_external_system ADD CONSTRAINT ak_lsy_external_system_1 UNIQUE (external_system_code);

ALTER TABLE eca_external_car_line ADD incomplete Boolean;

begin transaction;

update eca_external_car_line 
set incomplete = false;

commit;

ALTER TABLE dcu_customer DROP CONSTRAINT customer_type_check;
ALTER TABLE dcu_customer ADD CONSTRAINT customer_type_check CHECK (customer_type in ('C', 'P', 'F', 'E', 'L'));


ALTER TABLE eca_external_car_line ALTER COLUMN incomplete SET NOT NULL;

ALTER TABLE eca_external_car_model_version
  ALTER COLUMN car_fuel_code TYPE Character varying(2)
;


ALTER TABLE eca_external_car_fuel
  ALTER COLUMN car_fuel_code TYPE Character varying(2)
;




CREATE TABLE qrz_locks(
 sched_name Character varying(120) NOT NULL,
 lock_name Character varying(200) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_qrz_locks_1 ON qrz_locks (sched_name,lock_name)
;

ALTER TABLE qrz_locks ADD CONSTRAINT PK_QRZ_LOCKS PRIMARY KEY (sched_name,lock_name)
;

CREATE TRIGGER ti_qrz_locks
  BEFORE INSERT
  ON qrz_locks
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_qrz_locks
  BEFORE UPDATE
  ON qrz_locks
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE qrz_paused_trigger_grps(
 sched_name Character varying(120) NOT NULL,
 trigger_group Character varying(200) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_qrz_paused_trigger_grps_1 ON qrz_paused_trigger_grps (sched_name,trigger_group)
;

ALTER TABLE qrz_paused_trigger_grps ADD CONSTRAINT PK_QRZ_PAUSED_TRIGGER_GRPS PRIMARY KEY (sched_name,trigger_group)
;

CREATE TRIGGER ti_qrz_paused_trigger_grps
  BEFORE INSERT
  ON qrz_paused_trigger_grps
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_qrz_paused_trigger_grps
  BEFORE UPDATE
  ON qrz_paused_trigger_grps
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE qrz_calendars(
 sched_name Character varying(120) NOT NULL,
 calendar_name Character varying(200) NOT NULL,
 calendar Bytea,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_qrz_calendars_1 ON qrz_calendars (sched_name,calendar_name)
;

ALTER TABLE qrz_calendars ADD CONSTRAINT PK_QRZ_CALENDARS PRIMARY KEY (sched_name,calendar_name)
;

CREATE TRIGGER ti_qrz_calendars
  BEFORE INSERT
  ON qrz_calendars
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_qrz_calendars
  BEFORE UPDATE
  ON qrz_calendars
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE qrz_scheduler_state(
 sched_name Character varying(120) NOT NULL,
 instance_name Character varying(200) NOT NULL,
 last_checkin_time Numeric(13,0) NOT NULL,
 checkin_interval Numeric(13,0) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_qrz_scheduler_state_1 ON qrz_scheduler_state (sched_name,instance_name)
;

ALTER TABLE qrz_scheduler_state ADD CONSTRAINT PK_QRZ_SCHEDULER_STATE PRIMARY KEY (sched_name,instance_name)
;

CREATE TRIGGER ti_qrz_scheduler_state
  BEFORE INSERT
  ON qrz_scheduler_state
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_qrz_scheduler_state
  BEFORE UPDATE
  ON qrz_scheduler_state
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE qrz_fired_triggers(
 sched_name Character varying(512) NOT NULL,
 entry_id Character varying(95) NOT NULL,
 trigger_name Character varying(200) NOT NULL,
 trigger_group Character varying(200) NOT NULL,
 instance_name Character varying(200) NOT NULL,
 fired_time Numeric(13,0) NOT NULL,
 sched_time Numeric(13,0) NOT NULL,
 priority Numeric(13,0) NOT NULL,
 state Character varying(16) NOT NULL,
 job_name Character varying(200),
 job_group Character varying(200),
 is_nonconcurrent Character varying(1),
 requests_recovery Character varying(1),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_qrz_fired_triggers_1 ON qrz_fired_triggers (sched_name,entry_id)
;

CREATE INDEX idx_qrz_fired_triggers_1 ON qrz_fired_triggers (sched_name,instance_name)
;

CREATE INDEX idx_qrz_fired_triggers_2 ON qrz_fired_triggers (sched_name,instance_name,requests_recovery)
;

CREATE INDEX idx_qrz_fired_triggers_3 ON qrz_fired_triggers (sched_name,job_name,job_group)
;

CREATE INDEX idx_qrz_fired_triggers_4 ON qrz_fired_triggers (sched_name,job_group)
;

CREATE INDEX idx_qrz_fired_triggers_5 ON qrz_fired_triggers (sched_name,trigger_name,trigger_group)
;

CREATE INDEX idx_qrz_fired_triggers_6 ON qrz_fired_triggers (sched_name,trigger_group)
;

ALTER TABLE qrz_fired_triggers ADD CONSTRAINT PK_QRZ_FIRED_TRIGGERS PRIMARY KEY (sched_name,entry_id)
;

CREATE TRIGGER ti_qrz_fired_triggers
  BEFORE INSERT
  ON qrz_fired_triggers
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_qrz_fired_triggers
  BEFORE UPDATE
  ON qrz_fired_triggers
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE qrz_blob_triggers(
 sched_name Character varying(120) NOT NULL,
 trigger_name Character varying(200) NOT NULL,
 trigger_group Character varying(200) NOT NULL,
 blob_data Bytea,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_qrz_blob_triggers_1 ON qrz_blob_triggers (sched_name,trigger_name,trigger_group)
;

ALTER TABLE qrz_blob_triggers ADD CONSTRAINT PK_QRZ_BLOB_TRIGGERS PRIMARY KEY (sched_name,trigger_name,trigger_group)
;

CREATE TRIGGER ti_qrz_blob_triggers
  BEFORE INSERT
  ON qrz_blob_triggers
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_qrz_blob_triggers
  BEFORE UPDATE
  ON qrz_blob_triggers
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE qrz_simprop_triggers(
 sched_name Character varying(120) NOT NULL,
 trigger_name Character varying(200) NOT NULL,
 trigger_group Character varying(200) NOT NULL,
 str_prop_1 Character varying(512),
 str_prop_2 Character varying(512),
 str_prop_3 Character varying(512),
 int_prop_1 Numeric(10,0),
 int_prop_2 Numeric(10,0),
 long_prop_1 Numeric(13,0),
 long_prop_2 Numeric(13,0),
 dec_prop_1 Numeric(13,4),
 dec_prop_2 Numeric(13,4),
 bool_prop_1 Character varying(1),
 bool_prop_2 Character varying(1),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_qrz_simprop_triggers_1 ON qrz_simprop_triggers (sched_name,trigger_name,trigger_group)
;

ALTER TABLE qrz_simprop_triggers ADD CONSTRAINT PK_QRZ_SIMPROP_TRIGGERS PRIMARY KEY (sched_name,trigger_name,trigger_group)
;

CREATE TRIGGER ti_qrz_simprop_triggers
  BEFORE INSERT
  ON qrz_simprop_triggers
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_qrz_simprop_triggers
  BEFORE UPDATE
  ON qrz_simprop_triggers
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE qrz_cron_triggers(
 sched_name Character varying(120) NOT NULL,
 trigger_name Character varying(200) NOT NULL,
 trigger_group Character varying(200) NOT NULL,
 cron_expression Character varying(120) NOT NULL,
 time_zone_id Character varying(80),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_qrz_cron_triggers_1 ON qrz_cron_triggers (sched_name,trigger_name,trigger_group)
;

ALTER TABLE qrz_cron_triggers ADD CONSTRAINT PK_QRZ_CRON_TRIGGERS PRIMARY KEY (sched_name,trigger_name,trigger_group)
;

CREATE TRIGGER ti_qrz_cron_triggers
  BEFORE INSERT
  ON qrz_cron_triggers
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_qrz_cron_triggers
  BEFORE UPDATE
  ON qrz_cron_triggers
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE qrz_simple_triggers(
 sched_name Character varying(120) NOT NULL,
 trigger_name Character varying(200) NOT NULL,
 trigger_group Character varying(200) NOT NULL,
 repeat_count Numeric(7,0) NOT NULL,
 repeat_interval Numeric(12,0) NOT NULL,
 times_triggered Numeric(10,0) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_qrz_simple_triggers_1 ON qrz_simple_triggers (sched_name,trigger_name,trigger_group)
;

ALTER TABLE qrz_simple_triggers ADD CONSTRAINT PK_QRZ_SIMPLE_TRIGGERS PRIMARY KEY (sched_name,trigger_name,trigger_group)
;

CREATE TRIGGER ti_qrz_simple_triggers
  BEFORE INSERT
  ON qrz_simple_triggers
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_qrz_simple_triggers
  BEFORE UPDATE
  ON qrz_simple_triggers
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE qrz_triggers(
 sched_name Character varying(120) NOT NULL,
 trigger_name Character varying(200) NOT NULL,
 trigger_group Character varying(200) NOT NULL,
 job_name Character varying(200) NOT NULL,
 job_group Character varying(200) NOT NULL,
 description Character varying(250),
 next_fire_time Numeric(13,0),
 prev_fire_time Numeric(13,0),
 priority Numeric(13,0),
 trigger_state Character varying(16),
 trigger_type Character varying(8),
 start_time Numeric(13,0),
 end_time Numeric(13,0),
 calendar_name Character varying(200),
 misfire_instr Numeric(2,0),
 job_data Bytea,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_qrz_triggers_1 ON qrz_triggers (sched_name,trigger_name,trigger_group)
;

CREATE INDEX idx_qrz_triggers_1 ON qrz_triggers (sched_name,job_name,job_group)
;

CREATE INDEX idx_qrz_triggers_2 ON qrz_triggers (sched_name,job_group)
;

CREATE INDEX idx_qrz_triggers_3 ON qrz_triggers (sched_name,calendar_name)
;

CREATE INDEX idx_qrz_triggers_4 ON qrz_triggers (sched_name,trigger_group)
;

CREATE INDEX idx_qrz_triggers_5 ON qrz_triggers (sched_name,trigger_state)
;

CREATE INDEX idx_qrz_triggers_6 ON qrz_triggers (sched_name,trigger_name,trigger_group,trigger_state)
;

CREATE INDEX idx_qrz_triggers_7 ON qrz_triggers (sched_name,trigger_group,trigger_state)
;

CREATE INDEX idx_qrz_triggers_8 ON qrz_triggers (sched_name,next_fire_time)
;

CREATE INDEX idx_qrz_triggers_9 ON qrz_triggers (sched_name,trigger_state,next_fire_time)
;

CREATE INDEX idx_qrz_triggers_10 ON qrz_triggers (sched_name,misfire_instr,next_fire_time)
;

CREATE INDEX idx_qrz_triggers_11 ON qrz_triggers (sched_name,misfire_instr,next_fire_time,trigger_state)
;

CREATE INDEX idx_qrz_triggers_12 ON qrz_triggers (sched_name,misfire_instr,next_fire_time,trigger_group,trigger_state)
;

ALTER TABLE qrz_triggers ADD CONSTRAINT PK_QRZ_TRIGGERS PRIMARY KEY (sched_name,trigger_name,trigger_group)
;

CREATE TRIGGER ti_qrz_triggers
  BEFORE INSERT
  ON qrz_triggers
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_qrz_triggers
  BEFORE UPDATE
  ON qrz_triggers
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE qrz_job_details(
 sched_name Character varying(120) NOT NULL,
 job_name Character varying(200) NOT NULL,
 job_group Character varying(200) NOT NULL,
 description Character varying(250),
 job_class_name Character varying(250) NOT NULL,
 is_durable Character varying(1) NOT NULL,
 is_nonconcurrent Character varying(1) NOT NULL,
 is_update_data Character varying(1) NOT NULL,
 requests_recovery Character varying(1) NOT NULL,
 job_data Bytea,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_qrz_job_details_1 ON qrz_job_details (sched_name,job_name,job_group)
;

CREATE INDEX idx_qrz_job_details_1 ON qrz_job_details (sched_name,requests_recovery)
;

CREATE INDEX idx_qrz_job_details_2 ON qrz_job_details (sched_name,job_group)
;

ALTER TABLE qrz_job_details ADD CONSTRAINT PK_QRZ_JOB_DETAILS PRIMARY KEY (sched_name,job_name,job_group)
;

CREATE TRIGGER ti_qrz_job_details
  BEFORE INSERT
  ON qrz_job_details
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_qrz_job_details
  BEFORE UPDATE
  ON qrz_job_details
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


CREATE TABLE spr_spring_session(
 primary_id Character varying(36) NOT NULL,
 session_id Character varying(36) NOT NULL,
 creation_time Bigint NOT NULL,
 last_access_time Bigint NOT NULL,
 max_inactive_interval Integer NOT NULL,
 expiry_time Bigint NOT NULL,
 principal_name Character varying(100),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_spr_spring_session_1 ON spr_spring_session (session_id)
;

CREATE INDEX idx_spr_spring_session_1 ON spr_spring_session (expiry_time)
;

CREATE INDEX idx_spr_pring_session_2 ON spr_spring_session (principal_name)
;

ALTER TABLE spr_spring_session ADD CONSTRAINT pk_spr_spring_session PRIMARY KEY (primary_id)
;

CREATE TRIGGER ti_spr_spring_session
  BEFORE INSERT
  ON spr_spring_session
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_spr_spring_session
  BEFORE UPDATE
  ON spr_spring_session
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE spr_spring_session_attributes(
 session_primary_id Character varying(36) NOT NULL,
 attribute_name Character varying(200) NOT NULL,
 attribute_bytes Bytea NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_spr_spring_session_attributes_1 ON spr_spring_session_attributes (session_primary_id)
;

ALTER TABLE spr_spring_session_attributes ADD CONSTRAINT PK_spr_spring_session_attributes PRIMARY KEY (session_primary_id,attribute_name)
;

CREATE TRIGGER ti_spr_spring_session_attributes
  BEFORE INSERT
  ON spr_spring_session_attributes
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_spr_spring_session_attributes
  BEFORE UPDATE
  ON spr_spring_session_attributes
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_leaser(
 protocol_leaser_id Integer NOT NULL,
 protocol_id Integer NOT NULL,
 customer_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_leaser_1 ON dpr_protocol_leaser (protocol_id)
;

CREATE INDEX idx_dpr_protocol_leaser_2 ON dpr_protocol_leaser (customer_id)
;

ALTER TABLE dpr_protocol_leaser ADD CONSTRAINT PK_dpr_protocol_leaser PRIMARY KEY (protocol_leaser_id)
;

ALTER TABLE dpr_protocol_leaser ADD CONSTRAINT ak_dpr_protocol_leaser_1 UNIQUE (protocol_id,customer_id)
;

CREATE TRIGGER ti_dpr_protocol_leaser
  BEFORE INSERT
  ON dpr_protocol_leaser
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_leaser
  BEFORE UPDATE
  ON dpr_protocol_leaser
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE VIEW v_external_system_log_for_grid
 AS
select 
  esl.external_system_log_id as external_system_log_id,
  esl.external_system_id as external_system_id,     
  esl.market_id as market_id,
  esl.mandant_id as mandant_id,
  esl.operation_type as operation_type,
  resolveDisplayName(u.first_name, u.last_name) as performed_by_user_name,
  esl.performed_at as performed_at,
  esl.data_export_type as data_export_type,
  esl.processed_record_count as processed_record_count,
  esl.document_id as document_id
  
from dsy_external_system_log esl
     join dsy_user u on (u.user_id = esl.performed_by)
;



CREATE VIEW v_protocol_base_condition_for_grid
 AS
select 
  pbc.protocol_base_condition_id as protocol_base_condition_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,        
  pbc.protocol_base_condition_name as protocol_base_condition_name,
  pt.protocol_type_name as protocol_type_name,    
  pt.protocol_level as protocol_level,
  pt.protocol_sales_type as protocol_sales_type,
  cms.car_model_set_id as car_model_set_id,
  cms.car_model_set_code as car_model_set_code,
  cms.car_model_set_name as car_model_set_name,
  (select string_agg(pc.promo_code, ', ') from dpr_protocol_base_condition_promo_code pbcpc join dpr_promo_code pc on (pc.promo_code_id = pbcpc.promo_code_id) where pbcpc.protocol_base_condition_id = pbc.protocol_base_condition_id and pbcpc.is_default = true) as default_promo_codes, 
  (select string_agg(pc.promo_code, ', ') from dpr_protocol_base_condition_promo_code pbcpc join dpr_promo_code pc on (pc.promo_code_id = pbcpc.promo_code_id) where pbcpc.protocol_base_condition_id = pbc.protocol_base_condition_id and pbcpc.is_default = false) as available_promo_codes, 
  case when current_timestamp between pbc.valid_since and pbc.valid_until then true else false end as active,
  pbc.valid_since as valid_since,
  pbc.valid_until as valid_until,
  resolveProtocolBaseConditionLifecycleState(pbc.valid_since, pbc.valid_until, pbc.document_id) as state,
  (select count(*) from dpr_protocol_base_condition_car_model pbccm where pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id and pbccm.contract_period_id is null) as car_model_count,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name, 
  pbc.create_date as created_at,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name, 
  pbc.changed_at as changed_at,
  pbc.document_id as document_id,
  d.name as document_name,
  (select count(distinct cp.contract_id) from dcu_contract_period cp where cp.protocol_base_condition_id = pbc.protocol_base_condition_id) as contract_count,
  0 as car_bonus_application_count

from dpr_protocol_base_condition pbc
     join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
     join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     left outer join lca_car_model_set cms on (cms.car_model_set_id = pbc.car_model_set_id)
     left outer join dsy_user cru on (cru.user_id = pbc.created_by)  
     left outer join dsy_user chu on (chu.user_id = pbc.changed_by)  
     left outer join dre_document d on (d.document_id = pbc.document_id)

;



CREATE VIEW v_protocol_type_for_grid
 AS
select 
  pt.protocol_type_id as protocol_type_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  pt.protocol_type_name as protocol_type_name,
  pt.protocol_level as protocol_level,
  pt.protocol_sales_type as protocol_sales_type,  
  pt.protocol_buyback_type as protocol_buyback_type,
  (case pt.active when true then 'A' else 'I' end) as state, 
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  pt.created_at as created_at, 
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  pt.changed_at as changed_at   

from dpr_protocol_type pt 
     join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     left outer join dsy_user cru on (cru.user_id = pt.created_by)  
     left outer join dsy_user chu on (chu.user_id = pt.changed_by)  

;


CREATE VIEW v_external_car_for_grid
 AS
select
  ec.external_car_id as external_car_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  null as car_bonus_application_id,
  null as application_number,   
  null as application_state,
  null as contract_type_name, 
  null as business_customer_number,
  null as customer_name,
  ec.order_number as order_number,
  ec.order_date as order_date,
  ec.production_order_number as production_order_number,
  ec.sales_contract_number as sales_contract_number,
  ec.sales_contract_date as sales_contract_date,
  ec.registration_date as registration_date,
  ec.vin as vin,
  ec.car_line_code as car_line_code,
  ec.car_line_name as car_line_name,
  ec.car_body_code as car_body_code,
  ec.car_design_code as car_design_code,
  ec.car_engine_type as car_engine_type,
  ec.car_gear_type as car_gear_type,
  ec.car_country_code as car_country_code,
  ec.car_customer_segment as car_customer_segment,
  ec.car_model_year as car_model_year,
  ec.car_model_year_version as car_model_year_version,
  ec.car_model_version as car_model_version,
  ec.car_external_equipment as car_external_equipment,
  ec.car_external_equipment_name as car_external_equipment_name,
  ec.car_external_colour_code as car_external_colour_code,
  ec.car_external_colour_name as car_external_colour_name,
  ec.car_internal_equipment as car_internal_equipment,
  ec.car_internal_equipment_name as car_internal_equipment_name,
  ec.car_internal_colour_code as car_internal_colour_code,
  ec.car_internal_colour_name as car_internal_colour_name,
  ecmv.car_fuel_code as car_fuel_code,
  ecmv.car_tax_code as car_tax_code,   
  ecmv.car_utilization_code as car_utilization_code, 
  (ec.car_line_code || ec.car_body_code || ec.car_design_code || ec.car_engine_type || ec.car_gear_type || ec.car_country_code || ec.car_customer_segment || ec.car_model_year || ec.car_model_year_version) as lcdv_code,
  ec.car_licence_plate as car_licence_plate,
  ec.customer_contract_usage_type as customer_contract_usage_type,
  ec.customer_care_type as customer_car_type,
  ec.customer_salutation_type as customer_salutation_type,
  ec.customer_name_1 as customer_name_1,
  ec.customer_name_2 as customer_name_2,
  ec.street_and_number as customer_street_and_number,
  ec.street_and_number_2 as customer_street_and_number_2,
  ec.city as customer_city,
  ec.zip as customer_zip,
  ec.region as customer_region,
  ec.country as customer_country,
  ec.phone as customer_phone,
  ec.birthday as customer_birthday,
  ec.dealer_number as dealer_number,
  ec.dealer_subsidiary_number as dealer_subsidiary_number,
  ec.salesman_number as salesman_number,
  ec.export_date as export_date
   
from eca_external_car ec  
     join lsy_market_mandant mm on (mm.market_mandant_id = ec.market_mandant_id)
	 join lsy_market mk on (mk.market_id = mm.market_id)
	 join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     left outer join eca_external_car_model_version ecmv on (ecmv.market_mandant_id = ec.market_mandant_id and ecmv.lcdv_code = (ec.car_line_code || ec.car_body_code || ec.car_design_code || ec.car_engine_type || ec.car_gear_type || ec.car_country_code || ec.car_customer_segment || ec.car_model_year || ec.car_model_year_version))

;


ALTER TABLE qrz_blob_triggers ADD CONSTRAINT rel_qrz_blob_triggers_1 FOREIGN KEY (sched_name, trigger_name, trigger_group) REFERENCES qrz_triggers (sched_name, trigger_name, trigger_group) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE qrz_simprop_triggers ADD CONSTRAINT rel_qrz_simprop_triggers_1 FOREIGN KEY (sched_name, trigger_name, trigger_group) REFERENCES qrz_triggers (sched_name, trigger_name, trigger_group) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE qrz_cron_triggers ADD CONSTRAINT rel_qrz_cron_triggers_1 FOREIGN KEY (sched_name, trigger_name, trigger_group) REFERENCES qrz_triggers (sched_name, trigger_name, trigger_group) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE qrz_simple_triggers ADD CONSTRAINT rel_qrz_simple_triggers_1 FOREIGN KEY (sched_name, trigger_name, trigger_group) REFERENCES qrz_triggers (sched_name, trigger_name, trigger_group) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE qrz_triggers ADD CONSTRAINT rel_qrz_triggers_1 FOREIGN KEY (sched_name, job_name, job_group) REFERENCES qrz_job_details (sched_name, job_name, job_group) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE spr_spring_session_attributes ADD CONSTRAINT rel_spr_spring_session_attributes_1 FOREIGN KEY (session_primary_id) REFERENCES spr_spring_session (primary_id) ON DELETE CASCADE ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_leaser ADD CONSTRAINT rel_dpr_protocol_leaser_1 FOREIGN KEY (protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_leaser ADD CONSTRAINT rel_dpr_protocol_leaser_2 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsy_external_system_log ADD CONSTRAINT rel_dsy_external_system_log_4 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsy_external_system_log ADD CONSTRAINT rel_dsy_external_system_log_5 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
