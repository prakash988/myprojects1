/*
  Inserts Spain "market" 

  (c) 2020 Baader Computer, Roman Kunovsky

*/

begin transaction;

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
	4,
	'ES',
	'Spain',
	false,
	27,
	1,
	'CET'
);

insert into lsy_market_mandant (
  	market_mandant_id,
	market_id,
	mandant_id,
	external_mandant_code
)
values (
  41,
  4,
  1,
  'AP'
);

insert into lsy_market_mandant (
  	market_mandant_id,
	market_id,
	mandant_id,
	external_mandant_code
)
values (
  42,
  4,
  2,
  'AC'
);

insert into lsy_market_mandant (
  	market_mandant_id,
	market_id,
	mandant_id,
	external_mandant_code
)
values (
  43,
  4,
  3,
  'DS'
);

insert into lsy_market_mandant (
  	market_mandant_id,
	market_id,
	mandant_id,
	external_mandant_code
)
values (
  44,
  4,
  4,
  'OV'
);

insert into lsy_market_country (
	market_country_id,
	market_id,
	country_id
)
values (
  	41,
	4,
	197
);


insert into dsy_system_configuration (
 system_configuration_id,	
 market_mandant_id,	
 new_customer_contract_minimal_customer_total_vehicle_count,
 new_customer_contract_minimal_contract_total_vehicle_count,
 usage_of_expired_protocol_in_days,
 opt_in_email_response_in_days,
 imported_car_model_set_name
)
select 
 market_mandant_id + 10,	
 market_mandant_id + 10,	
 new_customer_contract_minimal_customer_total_vehicle_count,
 new_customer_contract_minimal_contract_total_vehicle_count,
 usage_of_expired_protocol_in_days,
 opt_in_email_response_in_days,
 imported_car_model_set_name
from dsy_system_configuration
where market_mandant_id in (31,32,33,34);


insert into lsy_external_system_configuration (
  external_system_configuration_id,
  external_system_id,
  market_mandant_id,
  external_market_code,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_import_supported,
  is_export_supported,
  export_file_name_pattern
)
select 
  external_system_configuration_id + 10,
  external_system_id,
  market_mandant_id + 10,
  case external_market_code when 'IT' then 'ES' else null end,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_import_supported,
  is_export_supported,
  case 
    when export_file_name_pattern like '%01%' then replace(export_file_name_pattern, '01', '04')
    when export_file_name_pattern like '%02%' then replace(export_file_name_pattern, '02', '05')
    when export_file_name_pattern like '%03%' then replace(export_file_name_pattern, '03', '06')
  end
from lsy_external_system_configuration
where market_mandant_id in (31,32,33,34);


commit;
