/*
  Updates the DIALOG configuration

  (c) 2023 Baader Computer, Roman Kunovsky

*/

begin transaction;

update lsy_external_system_configuration
set export_file_name_pattern = 'ftsfiPY8BRPF.tmp'
where external_system_id = 16 and export_file_name_pattern like '%PY%';

update lsy_external_system_configuration
set export_file_name_pattern = 'ftsfiD5GF048.tmp'
where external_system_id = 16 and export_file_name_pattern like '%D5%';

commit;


