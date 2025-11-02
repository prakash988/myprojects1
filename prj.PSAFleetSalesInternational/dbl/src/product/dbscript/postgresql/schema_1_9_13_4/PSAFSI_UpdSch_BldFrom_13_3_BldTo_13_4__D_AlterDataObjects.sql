/*
  Alter database objects

  (c) 2024 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_protocol_operation_descriptor DROP CONSTRAINT protocol_operation_data_consistency_state_check;
ALTER TABLE dpr_protocol_operation_descriptor ADD CONSTRAINT protocol_operation_data_consistency_state_check CHECK (data_consistency_state in ('U', 'O', 'I', 'W', 'E'));