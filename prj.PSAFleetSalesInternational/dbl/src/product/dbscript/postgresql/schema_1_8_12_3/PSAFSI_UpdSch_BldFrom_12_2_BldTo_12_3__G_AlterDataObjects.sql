/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

ALTER TABLE lsy_market ADD short_term_solicitation_analysis_in_days Integer;
ALTER TABLE lsy_market ADD long_term_solicitation_analysis_in_days Integer;

begin transaction;

update lsy_market
set short_term_solicitation_analysis_in_days = 7, 
    long_term_solicitation_analysis_in_days = 30;

commit;


ALTER TABLE lsy_market ALTER COLUMN short_term_solicitation_analysis_in_days SET NOT NULL;
ALTER TABLE lsy_market ALTER COLUMN long_term_solicitation_analysis_in_days SET NOT NULL;



ALTER TABLE dsy_system_configuration ADD scoring_points_validity_in_days Integer;
ALTER TABLE dsy_system_configuration DROP CONSTRAINT check_dsy_system_configuration_2;

begin transaction;

update dsy_system_configuration
set scoring_points_validity_in_days = 90
where is_scoring_tool_supported = true;

commit;

ALTER TABLE dsy_system_configuration ADD CONSTRAINT check_dsy_system_configuration_2 CHECK ((is_scoring_tool_supported = true and scoring_points_validity_in_days is not null and max_automatic_solicitation_car_pools_ratio_threshold is not null and max_automatic_solicitation_car_pool_car_count_ratio_threshold is not null) or
(is_scoring_tool_supported = false and is_scoring_tool_supported_for_all_dealers = false));