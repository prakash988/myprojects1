/*
  Inserts external system configurations 

  (c) 2020 Baader Computer, Simon Kohout

*/

begin transaction;

/* ARCAD */

INSERT INTO public.lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported)
	VALUES (4021, 4, 21, 'DE', 'AP', null, true, false);
	
INSERT INTO public.lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported)
	VALUES (4022, 4, 22, 'DE', 'AC', null, true, false);

INSERT INTO public.lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported)
	VALUES (4023, 4, 23, 'DE', 'DS', null, true, false);	

/* GEOS */

INSERT INTO public.lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported)
	VALUES (9021, 9, 21, 'DE', 'AP', 'AP', true, false);
	
INSERT INTO public.lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported)
	VALUES (9022, 9, 22, 'DE', 'AC', 'AC', true, false);

INSERT INTO public.lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported)
	VALUES (9023, 9, 23, 'DE', 'AC', 'DS', true, false);		


commit;
