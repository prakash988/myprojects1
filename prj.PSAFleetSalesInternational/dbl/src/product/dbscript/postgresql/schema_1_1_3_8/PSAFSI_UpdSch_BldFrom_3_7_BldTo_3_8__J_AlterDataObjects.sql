/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dsy_system_configuration ADD is_local_protocol_accessible_for_all_dealers Boolean;

begin transaction;

update dsy_system_configuration
set is_local_protocol_accessible_for_all_dealers = case when market_mandant_id = 64 then true else false end;

commit;

ALTER TABLE dsy_system_configuration ALTER COLUMN is_local_protocol_accessible_for_all_dealers SET NOT NULL;



ALTER TABLE dpr_protocol_dealer_access ADD is_particular_dealer Boolean;

begin transaction;

update dpr_protocol_dealer_access
set is_particular_dealer = true;

commit;

ALTER TABLE dpr_protocol_dealer_access ALTER COLUMN is_particular_dealer SET NOT NULL;
