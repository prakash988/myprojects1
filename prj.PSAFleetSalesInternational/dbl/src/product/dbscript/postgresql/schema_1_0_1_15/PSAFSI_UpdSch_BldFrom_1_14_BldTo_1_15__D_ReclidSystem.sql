/*
  Reclid external system

  (c) 2020 Baader Computer, Simon Kohout

*/
begin transaction;
INSERT INTO public.lsy_external_system(
	external_system_id, external_system_code, external_system_name)
	VALUES (11, 'RECLID', 'RECLID');
	
	INSERT INTO public.lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported)
	VALUES (11021, 11, 21, 'DE', 'AP', null, false, true);
	
INSERT INTO public.lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported)
	VALUES (11022, 11, 22, 'DE', 'AC', 'AC', false, true);

INSERT INTO public.lsy_external_system_configuration(
	external_system_configuration_id,
	external_system_id,
	market_mandant_id,
	external_market_code,
	external_mandant_code,
	external_mandant_subsidiary_code,
	is_import_supported,
	is_export_supported)
	VALUES (11023, 11, 23, 'DE', 'AC', 'AC', false, true);	
	
commit;	