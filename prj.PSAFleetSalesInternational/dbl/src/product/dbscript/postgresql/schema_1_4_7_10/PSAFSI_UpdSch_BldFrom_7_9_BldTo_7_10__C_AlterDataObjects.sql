/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_protocol_request DROP CONSTRAINT check_dpr_protocol_request_4;
ALTER TABLE dpr_protocol_request DROP CONSTRAINT check_dpr_protocol_request_5;

ALTER TABLE dpr_protocol_request DROP CONSTRAINT rel_dpr_protocol_request_9;
ALTER TABLE dpr_protocol_request DROP CONSTRAINT rel_dpr_protocol_request_10;
ALTER TABLE dpr_protocol_request DROP CONSTRAINT rel_dpr_protocol_request_11;
ALTER TABLE dpr_protocol_request DROP CONSTRAINT rel_dpr_protocol_request_12;
ALTER TABLE dpr_protocol_request DROP CONSTRAINT rel_dpr_protocol_request_13;
ALTER TABLE dpr_protocol_request DROP CONSTRAINT rel_dpr_protocol_request_14;

DROP INDEX idx_dpr_protocol_request_9;
DROP INDEX idx_dpr_protocol_request_10;
DROP INDEX idx_dpr_protocol_request_11;
DROP INDEX idx_dpr_protocol_request_12;
DROP INDEX idx_dpr_protocol_request_13;
DROP INDEX idx_dpr_protocol_request_14;

ALTER TABLE dpr_protocol_request DROP COLUMN current_protocol_kam_district_id;
ALTER TABLE dpr_protocol_request DROP COLUMN current_protocol_sales_area_id;
ALTER TABLE dpr_protocol_request DROP COLUMN current_protocol_state;
ALTER TABLE dpr_protocol_request DROP COLUMN current_protocol_changed_by;
ALTER TABLE dpr_protocol_request DROP COLUMN current_protocol_changed_at;

ALTER TABLE dpr_protocol_request DROP COLUMN protocol_kam_district_id;
ALTER TABLE dpr_protocol_request DROP COLUMN protocol_sales_area_id;
ALTER TABLE dpr_protocol_request DROP COLUMN protocol_state;
ALTER TABLE dpr_protocol_request DROP COLUMN protocol_changed_by;
ALTER TABLE dpr_protocol_request DROP COLUMN protocol_changed_at;

ALTER TABLE dpr_protocol_request ADD CONSTRAINT check_dpr_protocol_request_4 CHECK ((is_protocol_data_supported = false and 
 current_protocol_valid_since is null and current_protocol_valid_until is null and
 current_protocol_comment is null and
 protocol_valid_since is null and protocol_valid_until is null and
 protocol_comment is null and 
 is_protocol_data_changed = false) or
(is_protocol_data_supported = true and 
 current_protocol_valid_since is not null and current_protocol_valid_until is not null and
 protocol_valid_since is not null and protocol_valid_until is not null));

