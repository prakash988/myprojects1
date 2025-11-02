/*
  Updates the external system configuration

  (c) 2020 Baader Computer, Roman Kunovsky

*/

begin transaction;

update lsy_external_system_configuration
set export_file_name_pattern = 'ftsfi02eam[nn].dat'
where external_system_configuration_id = 11031;

update lsy_external_system_configuration
set export_file_name_pattern = 'ftsfi03eam[nn].dat'
where external_system_configuration_id in (11032, 11033);

update lsy_external_system_configuration
set export_file_name_pattern = 'ftsfi01eam[nn].dat'
where external_system_configuration_id = 11034;

rollback;
