/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dsy_system_configuration ADD maximal_migrated_protocol_base_condition_valid_until Timestamp(3);
ALTER TABLE dsy_system_configuration ADD ft_export_terminated_protocols_threshold_in_months Integer;

begin transaction;

update dsy_system_configuration
set ft_export_terminated_protocols_threshold_in_months = 3,
    maximal_migrated_protocol_base_condition_valid_until = (case when market_mandant_id / 100 in (1, 2, 3, 4, 5, 6) then '2021-12-31 23:59:59.999' else '2022-12-31 23:59:59.999' end)::Timestamp;

commit;

ALTER TABLE dsy_system_configuration ALTER COLUMN maximal_migrated_protocol_base_condition_valid_until SET NOT NULL;
ALTER TABLE dsy_system_configuration ALTER COLUMN ft_export_terminated_protocols_threshold_in_months SET NOT NULL;

ALTER TABLE dpr_opportunity ADD opportunity_name Character varying(100);
