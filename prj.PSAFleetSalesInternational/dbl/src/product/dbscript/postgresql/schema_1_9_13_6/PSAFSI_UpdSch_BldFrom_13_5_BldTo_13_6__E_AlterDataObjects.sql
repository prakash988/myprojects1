/*
  Alter database objects

  (c) 2024 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_protocol_mass_operation ADD scheduled_by_user_session Integer;
ALTER TABLE dpr_protocol_mass_operation ADD scheduled_at Timestamp(3);

ALTER TABLE dpr_protocol_mass_operation ADD CONSTRAINT check_dpr_protocol_mass_operation_4 CHECK ((operation_state = 'S' and scheduled_by_user_session is not null and scheduled_at is not null) or
(operation_state in ('X', 'E')) or
(operation_state <> 'S' and scheduled_by_user_session is null and scheduled_at is null));

CREATE INDEX idx_dpr_protocol_mass_operation_8 ON dpr_protocol_mass_operation (scheduled_by_user_session);

ALTER TABLE dpr_protocol_modification_descriptor ADD execution_result Text;
ALTER TABLE dpr_protocol_modification_descriptor ADD CONSTRAINT check_dpr_protocol_modification_descriptor_3 CHECK (execution_state in ('D', 'E') or execution_result is null);

ALTER TABLE dpr_protocol_mass_operation
  ADD CONSTRAINT rel_dpr_protocol_mass_operation_8
    FOREIGN KEY (scheduled_by_user_session)
    REFERENCES dsy_user_session (user_session_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;
