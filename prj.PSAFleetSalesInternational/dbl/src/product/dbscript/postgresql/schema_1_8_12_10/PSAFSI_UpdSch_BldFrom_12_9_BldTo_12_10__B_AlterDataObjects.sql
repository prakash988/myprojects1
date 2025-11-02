/*
  Alter database objects

  (c) 2024 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_dsy_task
  INCREMENT BY 1
  START WITH 1000000
  NO MAXVALUE
  NO MINVALUE
  CACHE 20
;

CREATE SEQUENCE s_dsy_task_executor
  INCREMENT BY 1
  START WITH 1000000
  NO MAXVALUE
  NO MINVALUE
  CACHE 20
;

CREATE SEQUENCE s_dsy_task_hazelcast_queue_item
  INCREMENT BY 1
  START WITH 1000000
  NO MAXVALUE
  NO MINVALUE
  CACHE 20
;


ALTER TABLE dsy_external_system_log_item ADD is_total_data_context Boolean;

begin transaction;

update dsy_external_system_log_item
set is_total_data_context = data_context_code is null and market_id is null;

commit;

ALTER TABLE dsy_external_system_log_item ALTER COLUMN is_total_data_context SET NOT NULL;



CREATE TABLE dsy_task
(
  task_id Integer NOT NULL,
  task_type_code Character varying(30) NOT NULL,
  task_state Character(1) NOT NULL
    CONSTRAINT task_state_check CHECK (task_state in ('C', 'W', 'R', 'E', 'D')),
  task_executor_id Integer,
  user_session_id Integer NOT NULL,
  encoded_parameters Bytea,
  created_at Timestamp(3) NOT NULL,
  scheduled_at Timestamp(3),
  started_at Timestamp(3),
  performed_at Timestamp(3),
  task_result Text,
  create_date Timestamp(3),
  create_user_id Integer,
  change_date Timestamp(3),
  change_user_id Integer,
  CONSTRAINT check_dsy_task_1 CHECK ((task_state = 'C' and task_executor_id is null and scheduled_at is null and started_at is null and performed_at is null and task_result is null) or
(task_state = 'W' and task_executor_id is null and scheduled_at is not null and started_at is null and performed_at is null and task_result is null) or
(task_state = 'R' and task_executor_id is not null and scheduled_at is not null and started_at is not null and performed_at is null and task_result is null) or
(task_state in ('E', 'D') and task_executor_id is null and scheduled_at is not null and started_at is not null and performed_at is not null))
)
WITH (
  autovacuum_enabled=true)
;


CREATE INDEX idx_dsy_task_1 ON dsy_task (task_executor_id)
;


CREATE INDEX idx_dsy_task_2 ON dsy_task (user_session_id)
;


ALTER TABLE dsy_task ADD CONSTRAINT pk_dsy_task PRIMARY KEY (task_id)
;


CREATE TRIGGER ti_dsy_task
  BEFORE INSERT
  ON dsy_task
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;


CREATE TRIGGER tu_dsy_task
  BEFORE UPDATE
  ON dsy_task
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;




CREATE TABLE dsy_task_executor
(
  task_executor_id Integer NOT NULL,
  last_checkin_at Timestamp(3) NOT NULL,
  create_date Timestamp(3),
  create_user_id Integer,
  change_date Timestamp(3),
  change_user_id Integer
)
WITH (
  autovacuum_enabled=true)
;


ALTER TABLE dsy_task_executor ADD CONSTRAINT pk_dsy_task_executor PRIMARY KEY (task_executor_id)
;


CREATE TRIGGER ti_dsy_task_executor
  BEFORE INSERT
  ON dsy_task_executor
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;


CREATE TRIGGER tu_dsy_task_executor
  BEFORE UPDATE
  ON dsy_task_executor
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;




CREATE TABLE dsy_task_hazelcast_queue_item
(
  task_hazelcast_queue_item_id Integer NOT NULL,
  task_id Integer NOT NULL,
  create_date Timestamp(3),
  create_user_id Integer,
  change_date Timestamp(3),
  change_user_id Integer
)
WITH (
  autovacuum_enabled=true)
;


CREATE INDEX idx_dsy_task_hazelcast_queue_item_1 ON dsy_task_hazelcast_queue_item (task_id)
;


ALTER TABLE dsy_task_hazelcast_queue_item ADD CONSTRAINT pk_dsy_task_hazelcast_queue_item PRIMARY KEY (task_hazelcast_queue_item_id)
;


CREATE TRIGGER ti_dsy_task_hazelcast_queue_item
  BEFORE INSERT
  ON dsy_task_hazelcast_queue_item
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;


CREATE TRIGGER tu_dsy_task_hazelcast_queue_item
  BEFORE UPDATE
  ON dsy_task_hazelcast_queue_item
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;


ALTER TABLE dsy_task
  ADD CONSTRAINT rel_dsy_task_1
    FOREIGN KEY (task_executor_id)
    REFERENCES dsy_task_executor (task_executor_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dsy_task
  ADD CONSTRAINT rel_dsy_task_2
    FOREIGN KEY (user_session_id)
    REFERENCES dsy_user_session (user_session_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dsy_task_hazelcast_queue_item
  ADD CONSTRAINT rel_dsy_task_hazelcast_queue_item_1
    FOREIGN KEY (task_id)
    REFERENCES dsy_task (task_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;
