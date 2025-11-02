/*
  Inserts Belgium "market" 

  (c) 2022 Baader Computer, Roman Kunovsky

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
	customer_without_protocol_in_days,
	nsc_name,
	is_dvla_supported,
	is_cap_reference_supported,
	is_protocol_management_supported,
	is_financial_approval_supported,
	is_login_enabled
)
values (
	10,
	'BE',
	'Belgium',
	false,
	34,
	1,
	'CET',
	'K',
	true,
	'NIF',
	40,
	30,
	null,
	false,
	false,
	false,
	true,
	false
);

insert into lsy_market_mandant (
  	market_mandant_id,
	market_id,
	mandant_id,
	external_mandant_code
)
values (
  101,
  10,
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
  102,
  10,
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
  103,
  10,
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
  104,
  10,
  4,
  'OV'
);


insert into lsy_market_country (
	market_country_id,
	market_id,
	country_id
)
values (
  	101,
	10,
	21
);


insert into dsy_system_configuration (
 system_configuration_id,	
 market_mandant_id,	
 opt_in_email_response_in_days,
 imported_car_model_set_name,
 is_local_protocol_accessible_for_all_dealers,
 profitability_study_progress_duration_in_minutes,
 is_discount_amount_supported,
 is_protocol_management_supported,	
 is_financial_approval_supported,	
 is_regular_init_export_supported,
 is_passenger_car_supported,
 is_commercial_car_supported	 	
)
select 
 market_mandant_id + 70,	
 market_mandant_id + 70,	
 opt_in_email_response_in_days,
 imported_car_model_set_name,
 is_local_protocol_accessible_for_all_dealers,
 profitability_study_progress_duration_in_minutes,
 is_discount_amount_supported,
 false,
 true,
 false,
 true,
 true
from dsy_system_configuration
where market_mandant_id in (31, 32, 33, 34);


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
  external_system_configuration_id + 70,
  external_system_id,
  market_mandant_id + 70,
  case external_market_code when 'IT' then 'BE' else null end,
  external_mandant_code,
  external_mandant_subsidiary_code,
  false,
  false,
  false,
  false,
  null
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
  customer_classification_id + 700,
  10,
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
  customer_origin_group_id + 700,
  10,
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
  customer_origin_id + 70000,
  customer_origin_group_id + 700,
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
  10,
  10,
  '10',
  'Belgium - customer branches'	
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
  customer_branch_id + 7000,
  10,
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
  car_brand_configuration_id + 700,
  10,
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
  contact_category_id + 500,
  10,
  replace(contact_category_code, '_5', '_10'),	
  contact_category_name,	
  is_dealer_category,
  is_customer_category
from dco_contact_category
where market_id = 5;

commit;
