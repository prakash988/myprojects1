/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

ALTER TABLE esy_fpc_optional_category ADD is_deleted Boolean;
ALTER TABLE esy_fpc_optional_category ADD last_external_system_log_id Integer;

begin transaction;

update esy_fpc_optional_category 
set is_deleted = false; 

commit;

ALTER TABLE esy_fpc_optional_category ALTER COLUMN is_deleted SET NOT NULL;


CREATE INDEX idx_esy_fpc_optional_category_2 ON esy_fpc_optional_category (last_external_system_log_id)
;

ALTER TABLE esy_fpc_optional_category ADD CONSTRAINT rel_esy_fpc_optional_category_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

