/*
  Inserts Poland "market" - PSAFSI_UpdSch_BldFrom_5_2_BldTo_5_3__C_InsertPolandMarket.sql (was not executed in our test env. ...)

  (c) 2022 Baader Computer, Simon Kohout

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
	is_login_enabled,
	is_alphanumeric_zip_code_supported,
	is_c1st_customer_management_supported
)
values (
	9,
	'PL',
	'Poland',
	false,
	88,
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
	true,
	false,
	true,
	false,
	false);

insert into lsy_market_mandant (
  	market_mandant_id,
	market_id,
	mandant_id,
	external_mandant_code
)
values (
  91,
  9,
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
  92,
  9,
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
  93,
  9,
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
  94,
  9,
  4,
  'OV'
);


insert into lsy_market_country (
	market_country_id,
	market_id,
	country_id
)
values (
  	91,
	9,
	172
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
 is_commercial_car_supported,
 is_national_protocol_exported_as_local,
 financial_approval_opinion_authorization_expiration_in_hours	
)
select 
 market_mandant_id + 60,	
 market_mandant_id + 60,	
 opt_in_email_response_in_days,
 imported_car_model_set_name,
 is_local_protocol_accessible_for_all_dealers,
 profitability_study_progress_duration_in_minutes,
 is_discount_amount_supported,
 is_protocol_management_supported,	
 is_financial_approval_supported,	
 is_regular_init_export_supported,
 is_passenger_car_supported,
 is_commercial_car_supported,
 is_national_protocol_exported_as_local,
 financial_approval_opinion_authorization_expiration_in_hours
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
  external_system_configuration_id + 60,
  external_system_id,
  market_mandant_id + 60,
  case external_market_code when 'IT' then 'PL' else null end,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_external_system_supported,
  is_import_supported,
  is_export_supported,
  is_export_processing_supported,
  case 
    when export_file_name_pattern like '%01%' then replace(export_file_name_pattern, '01', '22')
    when export_file_name_pattern like '%02%' then replace(export_file_name_pattern, '02', '23')
    when export_file_name_pattern like '%03%' then replace(export_file_name_pattern, '03', '24')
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
  customer_classification_id + 600,
  9,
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
  customer_origin_group_id + 600,
  9,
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
  customer_origin_id + 60000,
  customer_origin_group_id + 600,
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
  9,
  9,
  '9',
  'Poland - customer branches'	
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
  customer_branch_id + 6000,
  9,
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
  car_brand_configuration_id + 600,
  9,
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
  contact_category_id + 400,
  9,
  replace(contact_category_code, '_5', '_9'),	
  contact_category_name,	
  is_dealer_category,
  is_customer_category
from dco_contact_category
where market_id = 5;

commit;
