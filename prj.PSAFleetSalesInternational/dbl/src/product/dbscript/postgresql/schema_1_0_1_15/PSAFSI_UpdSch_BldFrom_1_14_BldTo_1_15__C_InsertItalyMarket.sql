/*
  Inserts Italy "market" 

  (c) 2020 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into lsy_mandant (
  mandant_id,
  mandant_code,
  mandant_name
)
values (
  4,
  'O',
  'Opel'	
);

insert into lsy_mandant (
  mandant_id,
  mandant_code,
  mandant_name
)
values (
  5,
  'V',
  'Vauxhall'	
);

insert into lsy_market (
	market_id,
	market_code,
	market_name,
	is_international_market,
	preferred_language_id,
	currency_id,
	time_zone
)
values (
	3,
	'IT',
	'Italy',
	false,
	52,
	1,
	'CET'
);

insert into lsy_market_mandant (
  	market_mandant_id,
	market_id,
	mandant_id
)
values (
  34,
  3,
  4	
);

insert into lsy_market_country (
	market_country_id,
	market_id,
	country_id
)
values (
  	31,
	3,
	106
);


insert into dsy_system_configuration (
 system_configuration_id,	
 market_mandant_id,	
 new_customer_contract_minimal_customer_total_vehicle_count,
 new_customer_contract_minimal_contract_total_vehicle_count,
 usage_of_expired_customer_contract_in_days,
 opt_in_email_response_in_days,
 max_diff_between_application_and_sales_contract_date_in_days,
 max_diff_between_application_and_sales_contract_date_warning,
 max_diff_between_new_application_and_missing_ext_car_in_days,
 min_diff_between_ext_car_first_reg_date_and_app_exp_in_days ,
 advertising_subsidy_export_since,
 profleets_contract_export_since,
 profleets_application_export_since,
 customer_contract_period_split_required_since,
 last_dialog_import_at
)
select 
  4,
  34,
 new_customer_contract_minimal_customer_total_vehicle_count,
 new_customer_contract_minimal_contract_total_vehicle_count,
 usage_of_expired_customer_contract_in_days,
 opt_in_email_response_in_days,
 max_diff_between_application_and_sales_contract_date_in_days,
 max_diff_between_application_and_sales_contract_date_warning,
 max_diff_between_new_application_and_missing_ext_car_in_days,
 min_diff_between_ext_car_first_reg_date_and_app_exp_in_days ,
 advertising_subsidy_export_since,
 profleets_contract_export_since,
 profleets_application_export_since,
 customer_contract_period_split_required_since,
 last_dialog_import_at
from dsy_system_configuration
where system_configuration_id = 3;


insert into lsy_external_system_configuration (
  external_system_configuration_id,
  external_system_id,
  market_mandant_id,
  external_market_code,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_import_supported,
  is_export_supported
)
values (
  4034,
  4,
  34,
  'IT',
  'OV',
  null,
  true,
  false
);


insert into lsy_external_system_configuration (
  external_system_configuration_id,
  external_system_id,
  market_mandant_id,
  external_market_code,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_import_supported,
  is_export_supported
)
values (
  9034,
  9,
  34,
  'IT',
  'OV',
  null,
  true,
  false
);

update lsy_salutation
set salutation_code = 'M'
where salutation_id = 1;

commit;
