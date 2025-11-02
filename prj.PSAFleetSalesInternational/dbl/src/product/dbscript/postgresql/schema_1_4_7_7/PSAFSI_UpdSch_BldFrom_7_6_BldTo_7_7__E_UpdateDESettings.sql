/*
  Updates the settings for Germany (PSAFSI-2135)

  (c) 2022 Baader Computer, Roman Kunovsky

*/

begin transaction;

update dsy_system_configuration
set is_national_protocol_exported_as_local = true
where market_mandant_id in (201, 202, 203, 204);

commit;