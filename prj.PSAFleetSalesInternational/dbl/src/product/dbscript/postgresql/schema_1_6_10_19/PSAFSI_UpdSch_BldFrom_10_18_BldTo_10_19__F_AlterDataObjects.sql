/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_protocol_operation_descriptor_message ALTER COLUMN resource_key TYPE Character varying(500);

ALTER TABLE dpr_profitability_study_message ALTER COLUMN resource_key TYPE Character varying(500);


ALTER TABLE dpr_protocol_operation_descriptor DROP CONSTRAINT rel_dpr_protocol_operation_descriptor_6;
DROP INDEX idx_dpr_protocol_operation_descriptor_6;
ALTER TABLE dpr_protocol_operation_descriptor DROP COLUMN follow_up_protocol_id;

ALTER TABLE dpr_protocol_operation_descriptor ADD follow_up_protocol_operation_descriptor_id Integer;
CREATE INDEX idx_dpr_protocol_operation_descriptor_6 ON dpr_protocol_operation_descriptor (follow_up_protocol_operation_descriptor_id);

ALTER TABLE dpr_protocol_operation_descriptor ADD CONSTRAINT rel_dpr_protocol_operation_descriptor_6 FOREIGN KEY (follow_up_protocol_operation_descriptor_id) REFERENCES dpr_protocol_operation_descriptor (protocol_operation_descriptor_id) ON DELETE NO ACTION ON UPDATE NO ACTION;
