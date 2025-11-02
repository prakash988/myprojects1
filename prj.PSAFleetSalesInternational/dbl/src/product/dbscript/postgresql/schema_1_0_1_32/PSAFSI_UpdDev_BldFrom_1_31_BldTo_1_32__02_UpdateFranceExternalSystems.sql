/*
  Updates the mandantory fields 

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction;

update lsy_external_system_configuration
set is_import_supported = false
where external_system_id = 4 and market_mandant_id between 61 and 64;

commit;

