/*
  Reclid external system

  (c) 2020 Baader Computer, Simon Kohout

*/
begin transaction;
/* IFDB */
update lsy_external_system set external_system_code='IFDB',external_system_name='IFDB' where external_system_id=2;
insert into lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported,
	export_file_name_pattern)
	VALUES (2021, 2, 21, 'DE', 'AP', null, false, true, null);	
insert into lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported,
	export_file_name_pattern)
	VALUES (2022, 2, 22, 'DE', 'AC', 'AC', false, true, null);	
insert into lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported,
	export_file_name_pattern)
	VALUES (2023, 2, 23, 'DE', 'AC', 'AC', false, true, null);	

insert into lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported,
	export_file_name_pattern)
	VALUES (2031, 2, 31, 'IT', 'AP', null, false, true, null);	
insert into lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported,
	export_file_name_pattern)
	VALUES (2032, 2, 32, 'IT', 'AC', 'AC', false, true, null);	
insert into lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported,
	export_file_name_pattern)
	VALUES (2033, 2, 33, 'IT', 'AC', 'AC', false, true, null);	
insert into lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported,
	export_file_name_pattern)
	VALUES (2034, 2, 34, 'IT', 'OV', null, false, true, null);		
	

/* SDH */
update lsy_external_system set external_system_code='SDH',external_system_name='SDH' where external_system_id=3;
insert into lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported,
	export_file_name_pattern)
	VALUES (3021, 3, 21, null,null, null, false, true, 'ftsfi14ecm00.dat');	
insert into lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported,
	export_file_name_pattern)
	VALUES (3022, 3, 22, null,null, null, false, true, 'ftsfi15ecm00.dat');	

insert into lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported,
	export_file_name_pattern)
	VALUES (3031, 3, 31, null,null, null,false, true, 'ftsfi02ecm00.dat');	
insert into lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported,
	export_file_name_pattern)
	VALUES (3032, 3, 32, null,null, null, false, true, 'ftsfi03ecm00.dat');	
insert into lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported,
	export_file_name_pattern)
	VALUES (3034, 3, 34, null,null, null, false, true, 'ftsfi01ecm00.dat');	

/* BO DISTRI */
update lsy_external_system set external_system_code='BD',external_system_name='BO_DISTRI' where external_system_id=10;
insert into lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported,
	export_file_name_pattern)
	VALUES (10021, 10, 21, null,null, null, false, true, 'ftsfi14edm00.dat');	
insert into lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported,
	export_file_name_pattern)
	VALUES (10022, 10, 22, null,null, null, false, true, 'ftsfi15edm00.dat');	


insert into lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported,
	export_file_name_pattern)
	VALUES (10031, 10, 31, null,null, null, false, true, 'ftsfi02edm00.dat');	
insert into lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported,
	export_file_name_pattern)
	VALUES (10032, 10, 32, null,null, null, false, true, 'ftsfi03edm00.dat');	
insert into lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported,
	export_file_name_pattern)
	VALUES (10034, 10, 34, null,null, null, false, true, 'ftsfi01edm00.dat');	
	
/* PROFLEETS */	

insert into lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported,
	export_file_name_pattern)
	VALUES (8021, 8, 21, null,null, null, false, true, 'ftsfi14ebm00.dat');	
insert into lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported,
	export_file_name_pattern)
	VALUES (8022, 8, 22, null,null, null, false, true, 'ftsfi15ebm00.dat');	


insert into lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported,
	export_file_name_pattern)
	VALUES (8031, 8, 31, null,null, null, false, true, 'ftsfi02ebm00.dat');	
insert into lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported,
	export_file_name_pattern)
	VALUES (8032, 8, 32, null,null, null, false, true, 'ftsfi03ebm00.dat');	
insert into lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported,
	export_file_name_pattern)
	VALUES (8034, 8, 34, null,null, null, false, true, 'ftsfi01ebm00.dat');	

commit;	