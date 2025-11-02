/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_protocol_base_condition_ccb DROP CONSTRAINT ak_dpr_protocol_base_condition_ccb_1;

ALTER TABLE dpr_protocol_base_condition_ccb ADD CONSTRAINT ak_dpr_protocol_base_condition_ccb_1 UNIQUE (protocol_base_condition_id,ccb_type,ccb_code);