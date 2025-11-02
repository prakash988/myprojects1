/*
  Updates the system data

  (c) 2020 Baader Computer, Simon Kohout

*/

begin transaction;

update lsy_external_system_configuration set export_file_name_pattern='ftsfi14eam00.dat' where external_system_id=11 and market_mandant_id=21;
update lsy_external_system_configuration set export_file_name_pattern='ftsfi15eam00.dat' where external_system_id=11 and market_mandant_id=22;
update lsy_external_system_configuration set export_file_name_pattern=null where external_system_id=11 and market_mandant_id=23;
update lsy_external_system_configuration set export_file_name_pattern='ftsfi02eam00.dat' where external_system_id=11 and market_mandant_id=31;
update lsy_external_system_configuration set export_file_name_pattern='ftsfi03eam00.dat' where external_system_id=11 and market_mandant_id=32;
update lsy_external_system_configuration set export_file_name_pattern=null where external_system_id=11 and market_mandant_id=33;
update lsy_external_system_configuration set export_file_name_pattern='ftsfi01eam00.dat' where external_system_id=11 and market_mandant_id=34;

commit;



