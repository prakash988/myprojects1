/*
  Inserts FC mandants (FAW only)

  (c) 2022 Baader Computer, Simon Kohout

*/


begin transaction;

INSERT INTO public.lsy_mandant(
	mandant_id, mandant_code, mandant_name)
	VALUES (60, 'F', 'Fiat');
INSERT INTO public.lsy_mandant(
	mandant_id, mandant_code, mandant_name)
	VALUES (70, 'A', 'Abarth');
INSERT INTO public.lsy_mandant(
	mandant_id, mandant_code, mandant_name)
	VALUES (80, 'J', 'Jeep');	
INSERT INTO public.lsy_mandant(
	mandant_id, mandant_code, mandant_name)
	VALUES (90, 'CH', 'Chrysler');
INSERT INTO public.lsy_mandant(
	mandant_id, mandant_code, mandant_name)
	VALUES (100, 'AR', 'Alfa Romeo');	
INSERT INTO public.lsy_mandant(
	mandant_id, mandant_code, mandant_name)
	VALUES (110, 'DO', 'Dodge');	
INSERT INTO public.lsy_mandant(
	mandant_id, mandant_code, mandant_name)
	VALUES (120, 'L', 'Lancia');
INSERT INTO public.lsy_mandant(
	mandant_id, mandant_code, mandant_name)
	VALUES (130, 'M', 'Maserati');		

INSERT INTO public.lsy_market_mandant(
	market_mandant_id,
	market_id,
	mandant_id, 
	external_mandant_code)
	select 
	CONCAT(market_id, 60)::INTEGER,
	market_id,
	60,
	null 
	from lsy_market_mandant where mandant_id=1;
INSERT INTO public.lsy_market_mandant(
	market_mandant_id,
	market_id,
	mandant_id, 
	external_mandant_code)
	select 
	CONCAT(market_id, 70)::INTEGER,
	market_id,
	70,
	null 
	from lsy_market_mandant where mandant_id=1;	
INSERT INTO public.lsy_market_mandant(
	market_mandant_id,
	market_id,
	mandant_id, 
	external_mandant_code)
	select 
	CONCAT(market_id, 80)::INTEGER,
	market_id,
	80,
	null 
	from lsy_market_mandant where mandant_id=1;
INSERT INTO public.lsy_market_mandant(
	market_mandant_id,
	market_id,
	mandant_id, 
	external_mandant_code)
	select 
	CONCAT(market_id, 90)::INTEGER,
	market_id,
	90,
	null 
	from lsy_market_mandant where mandant_id=1;
INSERT INTO public.lsy_market_mandant(
	market_mandant_id,
	market_id,
	mandant_id, 
	external_mandant_code)
	select 
	CONCAT(market_id, 100)::INTEGER,
	market_id,
	100,
	null 
	from lsy_market_mandant where mandant_id=1;
INSERT INTO public.lsy_market_mandant(
	market_mandant_id,
	market_id,
	mandant_id, 
	external_mandant_code)
	select 
	CONCAT(market_id, 110)::INTEGER,
	market_id,
	110,
	null 
	from lsy_market_mandant where mandant_id=1;
INSERT INTO public.lsy_market_mandant(
	market_mandant_id,
	market_id,
	mandant_id, 
	external_mandant_code)
	select 
	CONCAT(market_id, 120)::INTEGER,
	market_id,
	120,
	null 
	from lsy_market_mandant where mandant_id=1;	
INSERT INTO public.lsy_market_mandant(
	market_mandant_id,
	market_id,
	mandant_id, 
	external_mandant_code)
	select 
	CONCAT(market_id, 130)::INTEGER,
	market_id,
	130,
	null 
	from lsy_market_mandant where mandant_id=1;

/* System configuration */
INSERT INTO dsy_system_configuration(
	system_configuration_id,
	market_mandant_id,
	opt_in_email_response_in_days,
	imported_car_model_set_name,
	profitability_study_progress_duration_in_minutes,
	is_local_protocol_accessible_for_all_dealers,
	is_discount_amount_supported,
	is_regular_init_export_supported,
	is_protocol_management_supported,
	is_financial_approval_supported,
	is_passenger_car_supported, 
	is_commercial_car_supported,
	is_national_protocol_exported_as_local,
	financial_approval_opinion_authorization_expiration_in_hours)
	select
	 CONCAT(mm.market_id, 60)::INTEGER,
	 CONCAT(mm.market_id, 60)::INTEGER,
	 sc.opt_in_email_response_in_days,
	 sc.imported_car_model_set_name,
 	 sc.profitability_study_progress_duration_in_minutes,
	 sc.is_local_protocol_accessible_for_all_dealers,
	 sc.is_discount_amount_supported,
	 false,
	 false,
	 true,
	 sc.is_passenger_car_supported, 
	 sc.is_commercial_car_supported,
	 sc.is_national_protocol_exported_as_local,
	 sc.financial_approval_opinion_authorization_expiration_in_hours
	from dsy_system_configuration sc join lsy_market_mandant mm on sc.market_mandant_id=mm.market_mandant_id where mm.mandant_id=1;
INSERT INTO dsy_system_configuration(
	system_configuration_id,
	market_mandant_id,
	opt_in_email_response_in_days,
	imported_car_model_set_name,
	profitability_study_progress_duration_in_minutes,
	is_local_protocol_accessible_for_all_dealers,
	is_discount_amount_supported,
	is_regular_init_export_supported,
	is_protocol_management_supported,
	is_financial_approval_supported,
	is_passenger_car_supported, 
	is_commercial_car_supported,
	is_national_protocol_exported_as_local,
	financial_approval_opinion_authorization_expiration_in_hours)
	select
	 CONCAT(mm.market_id, 70)::INTEGER,
	 CONCAT(mm.market_id, 70)::INTEGER,
	 sc.opt_in_email_response_in_days,
	 sc.imported_car_model_set_name,
 	 sc.profitability_study_progress_duration_in_minutes,
	 sc.is_local_protocol_accessible_for_all_dealers,
	 sc.is_discount_amount_supported,
	 false,
	 false,
	 true,
	 sc.is_passenger_car_supported, 
	 sc.is_commercial_car_supported,
	 sc.is_national_protocol_exported_as_local,
	 sc.financial_approval_opinion_authorization_expiration_in_hours
	from dsy_system_configuration sc join lsy_market_mandant mm on sc.market_mandant_id=mm.market_mandant_id where mm.mandant_id=1;
INSERT INTO dsy_system_configuration(
	system_configuration_id,
	market_mandant_id,
	opt_in_email_response_in_days,
	imported_car_model_set_name,
	profitability_study_progress_duration_in_minutes,
	is_local_protocol_accessible_for_all_dealers,
	is_discount_amount_supported,
	is_regular_init_export_supported,
	is_protocol_management_supported,
	is_financial_approval_supported,
	is_passenger_car_supported, 
	is_commercial_car_supported,
	is_national_protocol_exported_as_local,
	financial_approval_opinion_authorization_expiration_in_hours)
	select
	 CONCAT(mm.market_id, 80)::INTEGER,
	 CONCAT(mm.market_id, 80)::INTEGER,
	 sc.opt_in_email_response_in_days,
	 sc.imported_car_model_set_name,
 	 sc.profitability_study_progress_duration_in_minutes,
	 sc.is_local_protocol_accessible_for_all_dealers,
	 sc.is_discount_amount_supported,
	 false,
	 false,
	 true,
	 sc.is_passenger_car_supported, 
	 sc.is_commercial_car_supported,
	 sc.is_national_protocol_exported_as_local,
	 sc.financial_approval_opinion_authorization_expiration_in_hours
	from dsy_system_configuration sc join lsy_market_mandant mm on sc.market_mandant_id=mm.market_mandant_id where mm.mandant_id=1;
INSERT INTO dsy_system_configuration(
	system_configuration_id,
	market_mandant_id,
	opt_in_email_response_in_days,
	imported_car_model_set_name,
	profitability_study_progress_duration_in_minutes,
	is_local_protocol_accessible_for_all_dealers,
	is_discount_amount_supported,
	is_regular_init_export_supported,
	is_protocol_management_supported,
	is_financial_approval_supported,
	is_passenger_car_supported, 
	is_commercial_car_supported,
	is_national_protocol_exported_as_local,
	financial_approval_opinion_authorization_expiration_in_hours)
	select
	 CONCAT(mm.market_id, 90)::INTEGER,
	 CONCAT(mm.market_id, 90)::INTEGER,
	 sc.opt_in_email_response_in_days,
	 sc.imported_car_model_set_name,
 	 sc.profitability_study_progress_duration_in_minutes,
	 sc.is_local_protocol_accessible_for_all_dealers,
	 sc.is_discount_amount_supported,
	 false,
	 false,
	 true,
	 sc.is_passenger_car_supported, 
	 sc.is_commercial_car_supported,
	 sc.is_national_protocol_exported_as_local,
	 sc.financial_approval_opinion_authorization_expiration_in_hours
	from dsy_system_configuration sc join lsy_market_mandant mm on sc.market_mandant_id=mm.market_mandant_id where mm.mandant_id=1;
INSERT INTO dsy_system_configuration(
	system_configuration_id,
	market_mandant_id,
	opt_in_email_response_in_days,
	imported_car_model_set_name,
	profitability_study_progress_duration_in_minutes,
	is_local_protocol_accessible_for_all_dealers,
	is_discount_amount_supported,
	is_regular_init_export_supported,
	is_protocol_management_supported,
	is_financial_approval_supported,
	is_passenger_car_supported, 
	is_commercial_car_supported,
	is_national_protocol_exported_as_local,
	financial_approval_opinion_authorization_expiration_in_hours)
	select
	 CONCAT(mm.market_id, 100)::INTEGER,
	 CONCAT(mm.market_id, 100)::INTEGER,
	 sc.opt_in_email_response_in_days,
	 sc.imported_car_model_set_name,
 	 sc.profitability_study_progress_duration_in_minutes,
	 sc.is_local_protocol_accessible_for_all_dealers,
	 sc.is_discount_amount_supported,
	 false,
	 false,
	 true,
	 sc.is_passenger_car_supported, 
	 sc.is_commercial_car_supported,
	 sc.is_national_protocol_exported_as_local,
	 sc.financial_approval_opinion_authorization_expiration_in_hours
	from dsy_system_configuration sc join lsy_market_mandant mm on sc.market_mandant_id=mm.market_mandant_id where mm.mandant_id=1;
INSERT INTO dsy_system_configuration(
	system_configuration_id,
	market_mandant_id,
	opt_in_email_response_in_days,
	imported_car_model_set_name,
	profitability_study_progress_duration_in_minutes,
	is_local_protocol_accessible_for_all_dealers,
	is_discount_amount_supported,
	is_regular_init_export_supported,
	is_protocol_management_supported,
	is_financial_approval_supported,
	is_passenger_car_supported, 
	is_commercial_car_supported,
	is_national_protocol_exported_as_local,
	financial_approval_opinion_authorization_expiration_in_hours)
	select
	 CONCAT(mm.market_id, 110)::INTEGER,
	 CONCAT(mm.market_id, 110)::INTEGER,
	 sc.opt_in_email_response_in_days,
	 sc.imported_car_model_set_name,
 	 sc.profitability_study_progress_duration_in_minutes,
	 sc.is_local_protocol_accessible_for_all_dealers,
	 sc.is_discount_amount_supported,
	 false,
	 false,
	 true,
	 sc.is_passenger_car_supported, 
	 sc.is_commercial_car_supported,
	 sc.is_national_protocol_exported_as_local,
	 sc.financial_approval_opinion_authorization_expiration_in_hours
	from dsy_system_configuration sc join lsy_market_mandant mm on sc.market_mandant_id=mm.market_mandant_id where mm.mandant_id=1;
INSERT INTO dsy_system_configuration(
	system_configuration_id,
	market_mandant_id,
	opt_in_email_response_in_days,
	imported_car_model_set_name,
	profitability_study_progress_duration_in_minutes,
	is_local_protocol_accessible_for_all_dealers,
	is_discount_amount_supported,
	is_regular_init_export_supported,
	is_protocol_management_supported,
	is_financial_approval_supported,
	is_passenger_car_supported, 
	is_commercial_car_supported,
	is_national_protocol_exported_as_local,
	financial_approval_opinion_authorization_expiration_in_hours)
	select
	 CONCAT(mm.market_id, 120)::INTEGER,
	 CONCAT(mm.market_id, 120)::INTEGER,
	 sc.opt_in_email_response_in_days,
	 sc.imported_car_model_set_name,
 	 sc.profitability_study_progress_duration_in_minutes,
	 sc.is_local_protocol_accessible_for_all_dealers,
	 sc.is_discount_amount_supported,
	 false,
	 false,
	 true,
	 sc.is_passenger_car_supported, 
	 sc.is_commercial_car_supported,
	 sc.is_national_protocol_exported_as_local,
	 sc.financial_approval_opinion_authorization_expiration_in_hours
	from dsy_system_configuration sc join lsy_market_mandant mm on sc.market_mandant_id=mm.market_mandant_id where mm.mandant_id=1;			
INSERT INTO dsy_system_configuration(
	system_configuration_id,
	market_mandant_id,
	opt_in_email_response_in_days,
	imported_car_model_set_name,
	profitability_study_progress_duration_in_minutes,
	is_local_protocol_accessible_for_all_dealers,
	is_discount_amount_supported,
	is_regular_init_export_supported,
	is_protocol_management_supported,
	is_financial_approval_supported,
	is_passenger_car_supported, 
	is_commercial_car_supported,
	is_national_protocol_exported_as_local,
	financial_approval_opinion_authorization_expiration_in_hours)
	select
	 CONCAT(mm.market_id, 130)::INTEGER,
	 CONCAT(mm.market_id, 130)::INTEGER,
	 sc.opt_in_email_response_in_days,
	 sc.imported_car_model_set_name,
 	 sc.profitability_study_progress_duration_in_minutes,
	 sc.is_local_protocol_accessible_for_all_dealers,
	 sc.is_discount_amount_supported,
	 false,
	 false,
	 true,
	 sc.is_passenger_car_supported, 
	 sc.is_commercial_car_supported,
	 sc.is_national_protocol_exported_as_local,
	 sc.financial_approval_opinion_authorization_expiration_in_hours
	from dsy_system_configuration sc join lsy_market_mandant mm on sc.market_mandant_id=mm.market_mandant_id where mm.mandant_id=1;		
	
/* External system configuration */	

insert into lsy_external_system_configuration (
  external_system_configuration_id,
  external_system_id,
  market_mandant_id,
  external_market_code,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_external_system_supported,	
  is_import_supported,
  is_export_supported,
  is_export_processing_supported,	
  export_file_name_pattern
)
select 
  CONCAT(esc.external_system_id,'0',mm.market_id, 60)::INTEGER,
  esc.external_system_id,
  CONCAT(mm.market_id, 60)::INTEGER,
  esc.external_market_code,
  null,
  null,
  false,
  false,
  false,
  false,
  null
from lsy_external_system_configuration esc join lsy_market_mandant mm on esc.market_mandant_id=mm.market_mandant_id where mm.mandant_id=1;

insert into lsy_external_system_configuration (
  external_system_configuration_id,
  external_system_id,
  market_mandant_id,
  external_market_code,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_external_system_supported,	
  is_import_supported,
  is_export_supported,
  is_export_processing_supported,	
  export_file_name_pattern
)
select 
  CONCAT(esc.external_system_id,'0',mm.market_id, 70)::INTEGER,
  esc.external_system_id,
  CONCAT(mm.market_id, 70)::INTEGER,
  esc.external_market_code,
  null,
  null,
  false,
  false,
  false,
  false,
  null
from lsy_external_system_configuration esc join lsy_market_mandant mm on esc.market_mandant_id=mm.market_mandant_id where mm.mandant_id=1;

insert into lsy_external_system_configuration (
  external_system_configuration_id,
  external_system_id,
  market_mandant_id,
  external_market_code,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_external_system_supported,	
  is_import_supported,
  is_export_supported,
  is_export_processing_supported,	
  export_file_name_pattern
)
select 
  CONCAT(esc.external_system_id,'0',mm.market_id, 80)::INTEGER,
  esc.external_system_id,
  CONCAT(mm.market_id, 80)::INTEGER,
  esc.external_market_code,
  null,
  null,
  false,
  false,
  false,
  false,
  null
from lsy_external_system_configuration esc join lsy_market_mandant mm on esc.market_mandant_id=mm.market_mandant_id where mm.mandant_id=1;

insert into lsy_external_system_configuration (
  external_system_configuration_id,
  external_system_id,
  market_mandant_id,
  external_market_code,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_external_system_supported,	
  is_import_supported,
  is_export_supported,
  is_export_processing_supported,	
  export_file_name_pattern
)
select 
  CONCAT(esc.external_system_id,'0',mm.market_id, 90)::INTEGER,
  esc.external_system_id,
  CONCAT(mm.market_id, 90)::INTEGER,
  esc.external_market_code,
  null,
  null,
  false,
  false,
  false,
  false,
  null
from lsy_external_system_configuration esc join lsy_market_mandant mm on esc.market_mandant_id=mm.market_mandant_id where mm.mandant_id=1;

insert into lsy_external_system_configuration (
  external_system_configuration_id,
  external_system_id,
  market_mandant_id,
  external_market_code,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_external_system_supported,	
  is_import_supported,
  is_export_supported,
  is_export_processing_supported,	
  export_file_name_pattern
)
select 
  CONCAT(esc.external_system_id,'0',mm.market_id, 100)::INTEGER,
  esc.external_system_id,
  CONCAT(mm.market_id, 100)::INTEGER,
  esc.external_market_code,
  null,
  null,
  false,
  false,
  false,
  false,
  null
from lsy_external_system_configuration esc join lsy_market_mandant mm on esc.market_mandant_id=mm.market_mandant_id where mm.mandant_id=1;

insert into lsy_external_system_configuration (
  external_system_configuration_id,
  external_system_id,
  market_mandant_id,
  external_market_code,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_external_system_supported,	
  is_import_supported,
  is_export_supported,
  is_export_processing_supported,	
  export_file_name_pattern
)
select 
  CONCAT(esc.external_system_id,'0',mm.market_id, 110)::INTEGER,
  esc.external_system_id,
  CONCAT(mm.market_id, 110)::INTEGER,
  esc.external_market_code,
  null,
  null,
  false,
  false,
  false,
  false,
  null
from lsy_external_system_configuration esc join lsy_market_mandant mm on esc.market_mandant_id=mm.market_mandant_id where mm.mandant_id=1;

insert into lsy_external_system_configuration (
  external_system_configuration_id,
  external_system_id,
  market_mandant_id,
  external_market_code,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_external_system_supported,	
  is_import_supported,
  is_export_supported,
  is_export_processing_supported,	
  export_file_name_pattern
)
select 
  CONCAT(esc.external_system_id,'0',mm.market_id, 120)::INTEGER,
  esc.external_system_id,
  CONCAT(mm.market_id, 120)::INTEGER,
  esc.external_market_code,
  null,
  null,
  false,
  false,
  false,
  false,
  null
from lsy_external_system_configuration esc join lsy_market_mandant mm on esc.market_mandant_id=mm.market_mandant_id where mm.mandant_id=1;

insert into lsy_external_system_configuration (
  external_system_configuration_id,
  external_system_id,
  market_mandant_id,
  external_market_code,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_external_system_supported,	
  is_import_supported,
  is_export_supported,
  is_export_processing_supported,	
  export_file_name_pattern
)
select 
  CONCAT(esc.external_system_id,'0',mm.market_id, 130)::INTEGER,
  esc.external_system_id,
  CONCAT(mm.market_id, 130)::INTEGER,
  esc.external_market_code,
  null,
  null,
  false,
  false,
  false,
  false,
  null
from lsy_external_system_configuration esc join lsy_market_mandant mm on esc.market_mandant_id=mm.market_mandant_id where mm.mandant_id=1;

commit;
