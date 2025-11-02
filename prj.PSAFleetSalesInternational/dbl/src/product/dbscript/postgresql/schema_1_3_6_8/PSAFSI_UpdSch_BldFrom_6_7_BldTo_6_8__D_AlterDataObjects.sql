/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE lsy_market ADD is_cap_reference_supported Boolean;

begin transaction;

update lsy_market 
set is_cap_reference_supported = case when market_id = 7 then true else false end; 

commit;

ALTER TABLE lsy_market ALTER COLUMN is_cap_reference_supported SET NOT NULL;


ALTER TABLE esy_cronos_cf5x ADD is_deleted Boolean NOT NULL;
ALTER TABLE esy_cronos_cf5x ADD last_external_system_log_id Integer;

CREATE INDEX idx_esy_cronos_cf5x_2 ON esy_cronos_cf5x (last_external_system_log_id);


ALTER TABLE esy_cronos_efft ADD is_deleted Boolean NOT NULL;
ALTER TABLE esy_cronos_efft ADD last_external_system_log_id Integer;

CREATE INDEX idx_esy_cronos_efft_2 ON esy_cronos_efft (last_external_system_log_id);


ALTER TABLE esy_cronos_coft ADD is_deleted Boolean NOT NULL;
ALTER TABLE esy_cronos_coft ADD last_external_system_log_id Integer;

CREATE INDEX idx_esy_cronos_coft_2 ON esy_cronos_coft (last_external_system_log_id);


ALTER TABLE esy_cronos_cf5x ADD CONSTRAINT rel_esy_cronos_cf5x_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_cronos_efft ADD CONSTRAINT rel_esy_cronos_efft_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_cronos_coft ADD CONSTRAINT rel_esy_cronos_coft_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
