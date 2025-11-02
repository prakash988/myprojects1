/*
  Inserts Austria "market" 

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into lsy_market (
	market_id,
	market_code,
	market_name,
	is_international_market,
	preferred_language_id,
	currency_id,
	time_zone,
	distance_unit_type,
	is_ds_rrdi_shared_with_citroen,
	customer_national_ident_type,
	protocol_remaining_days_threshold,
	customer_without_protocol_in_days
)
values (
	8,
	'AT',
	'Austria',
	false,
	22,
	1,
	'CET',
	'K',
	true,
	'NIF',
	40,
	30
);

insert into lsy_market_mandant (
  	market_mandant_id,
	market_id,
	mandant_id,
	external_mandant_code
)
values (
  81,
  8,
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
  82,
  8,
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
  83,
  8,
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
  84,
  8,
  4,
  'OV'
);

insert into lsy_market_country (
	market_country_id,
	market_id,
	country_id
)
values (
  	81,
	8,
	14
);


insert into dsy_system_configuration (
 system_configuration_id,	
 market_mandant_id,	
 new_customer_contract_minimal_customer_total_vehicle_count,
 new_customer_contract_minimal_contract_total_vehicle_count,
 usage_of_expired_protocol_in_days,
 opt_in_email_response_in_days,
 imported_car_model_set_name,
 profitability_study_progress_duration_in_minutes	
)
select 
 market_mandant_id + 50,	
 market_mandant_id + 50,	
 new_customer_contract_minimal_customer_total_vehicle_count,
 new_customer_contract_minimal_contract_total_vehicle_count,
 usage_of_expired_protocol_in_days,
 opt_in_email_response_in_days,
 imported_car_model_set_name,
 profitability_study_progress_duration_in_minutes
from dsy_system_configuration
where market_mandant_id in (31, 32, 33, 34);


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
  external_system_configuration_id + 50,
  external_system_id,
  market_mandant_id + 50,
  case external_market_code when 'IT' then 'AT' else null end,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_import_supported,
  is_export_supported,
  case 
    when export_file_name_pattern like '%01%' then replace(export_file_name_pattern, '01', '19')
    when export_file_name_pattern like '%02%' then replace(export_file_name_pattern, '02', '20')
    when export_file_name_pattern like '%03%' then replace(export_file_name_pattern, '03', '21')
  end
from lsy_external_system_configuration
where market_mandant_id in (31, 32, 33, 34);


insert into lcu_customer_classification (
  customer_classification_id,
  market_id,
  customer_classification_code,
  customer_classification_name,
  customer_care_type,
  external_customer_classification_code
)
select 
  customer_classification_id + 500,
  8,
  customer_classification_code,
  customer_classification_name,
  customer_care_type,
  external_customer_classification_code
from lcu_customer_classification
where market_id = 3;


insert into lcu_customer_origin_group (
  customer_origin_group_id,
  market_id,
  customer_origin_group_code,
  customer_origin_group_name,
  customer_care_type	
)
select 
  customer_origin_group_id + 500,
  8,
  customer_origin_group_code,
  customer_origin_group_name,
  customer_care_type	
from lcu_customer_origin_group
where market_id = 3;

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,	
  customer_origin_name,	
  active,
  external_customer_origin_code
)
select
  customer_origin_id + 50000,
  customer_origin_group_id + 500,
  customer_origin_code,	
  customer_origin_name,	
  active,
  external_customer_origin_code
from lcu_customer_origin
where customer_origin_group_id between 301 and 399;


insert into lcu_customer_branch_group (
  customer_branch_group_id,
  market_id,
  customer_branch_group_code,
  customer_branch_group_name
)
values (
  8,
  8,
  '8',
  'Austria - customer branches'	
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,	
  external_customer_branch_code
)
select
  customer_branch_id + 5000,
  8,
  customer_branch_code,
  customer_branch_name,
  active,	
  external_customer_branch_code
from lcu_customer_branch
where customer_branch_group_id = 3;



insert into dca_car_brand_configuration (
  car_brand_configuration_id,
  market_id,
  year,
  car_brand_id,
  sort_order	
)
select 
  car_brand_configuration_id + 500,
  8,
  year,
  car_brand_id,
  sort_order	
from dca_car_brand_configuration
where market_id = 3;


insert into dco_contact_category (
  contact_category_id,
  market_id,
  contact_category_code,	
  contact_category_name,	
  is_dealer_category,
  is_customer_category)
select
  contact_category_id + 300,
  8,
  replace(contact_category_code, '_5', '_8'),	
  contact_category_name,	
  is_dealer_category,
  is_customer_category
from dco_contact_category
where market_id = 5;


commit;
