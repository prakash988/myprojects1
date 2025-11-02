/*
  Inserts external system configurations 

  (c) 2020 Baader Computer, Simon Kohout

*/

begin
transaction;

/* CRONOS - DE */

INSERT INTO public.lsy_external_system_configuration(external_system_configuration_id,
                                                     external_system_id,
                                                     market_mandant_id,
                                                     external_market_code,
                                                     external_mandant_code,
                                                     external_mandant_subsidiary_code,
                                                     is_import_supported,
                                                     is_export_supported)
VALUES (6021, 6, 21, 'DE', 'AP', null, true, false);

INSERT INTO public.lsy_external_system_configuration(external_system_configuration_id,
                                                     external_system_id,
                                                     market_mandant_id,
                                                     external_market_code,
                                                     external_mandant_code,
                                                     external_mandant_subsidiary_code,
                                                     is_import_supported,
                                                     is_export_supported)
VALUES (6022, 6, 22, 'DE', 'AC', null, true, false);

/* CRONOS - IT */

INSERT INTO public.lsy_external_system_configuration(external_system_configuration_id,
                                                     external_system_id,
                                                     market_mandant_id,
                                                     external_market_code,
                                                     external_mandant_code,
                                                     external_mandant_subsidiary_code,
                                                     is_import_supported,
                                                     is_export_supported)
VALUES (6031, 6, 31, 'IT', 'AP', null, true, false);

INSERT INTO public.lsy_external_system_configuration(external_system_configuration_id,
                                                     external_system_id,
                                                     market_mandant_id,
                                                     external_market_code,
                                                     external_mandant_code,
                                                     external_mandant_subsidiary_code,
                                                     is_import_supported,
                                                     is_export_supported)
VALUES (6032, 6, 32, 'IT', 'AC', null, true, false);

INSERT INTO public.lsy_external_system_configuration(external_system_configuration_id,
                                                     external_system_id,
                                                     market_mandant_id,
                                                     external_market_code,
                                                     external_mandant_code,
                                                     external_mandant_subsidiary_code,
                                                     is_import_supported,
                                                     is_export_supported)
VALUES (6034, 6, 34, 'IT', 'OV', null, true, false);


/* CRONOS - ES */

INSERT INTO public.lsy_external_system_configuration(external_system_configuration_id,
                                                     external_system_id,
                                                     market_mandant_id,
                                                     external_market_code,
                                                     external_mandant_code,
                                                     external_mandant_subsidiary_code,
                                                     is_import_supported,
                                                     is_export_supported)
VALUES (6041, 6, 41, 'ES', 'AP', null, true, false);

INSERT INTO public.lsy_external_system_configuration(external_system_configuration_id,
                                                     external_system_id,
                                                     market_mandant_id,
                                                     external_market_code,
                                                     external_mandant_code,
                                                     external_mandant_subsidiary_code,
                                                     is_import_supported,
                                                     is_export_supported)
VALUES (6042, 6, 42, 'ES', 'AC', null, true, false);

INSERT INTO public.lsy_external_system_configuration(external_system_configuration_id,
                                                     external_system_id,
                                                     market_mandant_id,
                                                     external_market_code,
                                                     external_mandant_code,
                                                     external_mandant_subsidiary_code,
                                                     is_import_supported,
                                                     is_export_supported)
VALUES (6044, 6, 44, 'ES', 'OV', null, true, false);

/* CRONOS - ES */

INSERT INTO public.lsy_external_system_configuration(external_system_configuration_id,
                                                     external_system_id,
                                                     market_mandant_id,
                                                     external_market_code,
                                                     external_mandant_code,
                                                     external_mandant_subsidiary_code,
                                                     is_import_supported,
                                                     is_export_supported)
VALUES (6051, 6, 51, 'PT', 'AP', null, true, false);

INSERT INTO public.lsy_external_system_configuration(external_system_configuration_id,
                                                     external_system_id,
                                                     market_mandant_id,
                                                     external_market_code,
                                                     external_mandant_code,
                                                     external_mandant_subsidiary_code,
                                                     is_import_supported,
                                                     is_export_supported)
VALUES (6052, 6, 52, 'PT', 'AC', null, true, false);

INSERT INTO public.lsy_external_system_configuration(external_system_configuration_id,
                                                     external_system_id,
                                                     market_mandant_id,
                                                     external_market_code,
                                                     external_mandant_code,
                                                     external_mandant_subsidiary_code,
                                                     is_import_supported,
                                                     is_export_supported)
VALUES (6054, 6, 54, 'PT', 'OV', null, true, false);

commit;
