/*
  Update the system configuration

  (c) 2022 Baader Computer, Roman Kunovsky

*/

begin transaction;

update dsy_system_configuration
set is_local_protocol_accessible_for_all_dealers = true
where market_mandant_id in (61, 62, 63);

commit;