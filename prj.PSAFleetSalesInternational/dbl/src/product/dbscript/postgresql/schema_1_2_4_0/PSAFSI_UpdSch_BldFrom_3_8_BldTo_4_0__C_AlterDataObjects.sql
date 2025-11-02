/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_protocol_trn ADD is_current_profitability_study_valid Boolean;

begin transaction;

update dpr_protocol_trn 
set is_current_profitability_study_valid = false; 

commit;

ALTER TABLE dpr_protocol_trn ALTER COLUMN is_current_profitability_study_valid SET NOT NULL;


ALTER TABLE dpr_profitability_study ADD expired_at Timestamp(3);

ALTER TABLE dpr_profitability_study DROP CONSTRAINT check_dpr_profitability_study_1;

ALTER TABLE dpr_profitability_study ADD CONSTRAINT check_dpr_profitability_study_1 CHECK ((state in ('R', 'V') and profitability_study_code is not null and valid_since is not null and expired_at is null) or
(state in ('C', 'P') and profitability_study_code is null and valid_since is null and valid_until is null and annual_potential_car_count is null 
                     and estimated_rbcv_percentage is null and estimated_rbcv_per_car is null and exchange_rate is null and currency_id is null and expired_at is not null));


ALTER TABLE dsy_system_configuration ADD profitability_study_progress_duration_in_minutes Integer;

begin transaction;

update dsy_system_configuration
set profitability_study_progress_duration_in_minutes = 120;

commit;

ALTER TABLE dsy_system_configuration ALTER COLUMN profitability_study_progress_duration_in_minutes SET NOT NULL;
