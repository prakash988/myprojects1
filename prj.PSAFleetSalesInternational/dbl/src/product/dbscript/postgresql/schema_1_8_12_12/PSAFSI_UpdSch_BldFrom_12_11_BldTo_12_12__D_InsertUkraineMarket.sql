/*
  Inserts Ukraine "market" 

  (c) 2024 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into lsy_currency (
  currency_id,
  currency_code,
  currency_name,
  currency_symbol,
  iso2_code,
  iso3_code,
  external_currency_code	
)
values (
  38,
  'UKRAINIAN_HRYVNIA',
  'Ukrainian hryvnia',
  '₴',
   null,
  'UAH',
  'UAH'	
);

update lsy_language
set is_supported = true
where language_id = 128;

insert into lsy_market (
	market_id,
	market_code,
	market_name,
	nsc_name,
	is_international_market,
	preferred_language_id,
	currency_id,
	time_zone,
	distance_unit_type,
	is_ds_rrdi_shared_with_citroen,
	customer_national_ident_type,
	protocol_remaining_days_threshold,
	customer_without_protocol_in_days,
	default_discount_type,
	short_term_solicitation_analysis_in_days,
	long_term_solicitation_analysis_in_days,
	scoring_points_validity_in_days,
	is_dvla_supported,
	is_cap_reference_supported,
	is_protocol_management_supported,
	is_financial_approval_supported,
	is_login_enabled,
	is_alphanumeric_zip_code_supported,
	is_c1st_customer_management_supported
)
values (
	12,
	'UA',
	'Ukraine',
	null,
	false,
	128,
	38,
	'CET',
	'K',
	false,
	'NIF',
	40,
	30,
	'O',
	7,
	30,
	90,
	false,
	false,
	false,
	true,
	true,
	false,
	false
);

insert into lsy_market_country (
  market_country_id,
  market_id,
  country_id
)
values (
  121,
  12,
  222
);

insert into lsy_market_mandant (
  market_mandant_id,
  market_id,
  mandant_id,
  external_mandant_code
)
select
  1200 + mandant_id,
  12,
  mandant_id,
  external_mandant_code
from lsy_market_mandant
where market_id = 11;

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
  financial_approval_opinion_authorization_expiration_in_hours,
  is_profitability_study_mandatory_for_financial_approval,
  maximal_migrated_protocol_base_condition_valid_until,	
  ft_export_terminated_protocols_threshold_in_months,
  is_bonus_on_production_year_supported,
  is_scoring_tool_supported,
  is_scoring_tool_supported_for_all_dealers,
  max_automatic_solicitation_car_pool_car_count_ratio_threshold,
  max_automatic_solicitation_car_pools_ratio_threshold,
  min_automatic_solicitation_car_count_threshold	
)
select 
  market_mandant_id + 100,	
  market_mandant_id + 100,	
  opt_in_email_response_in_days,
  imported_car_model_set_name,
  is_local_protocol_accessible_for_all_dealers,
  profitability_study_progress_duration_in_minutes,
  is_discount_amount_supported,
  false,
  true,
  false,
  true,
  true,
  false,
  financial_approval_opinion_authorization_expiration_in_hours,
  false,
  maximal_migrated_protocol_base_condition_valid_until,
  ft_export_terminated_protocols_threshold_in_months,
  is_bonus_on_production_year_supported,
  false,
  false,
  null,
  null,
  null
from dsy_system_configuration
where market_mandant_id between 1100 and 1199;


insert into lsy_external_system_configuration (
  external_system_configuration_id,
  external_system_id,
  market_mandant_id,
  external_market_code,
  external_mandant_code,
  external_mandant_subsidiary_code,
  external_language_code,
  external_service_code,	
  is_external_system_supported,	
  is_import_supported,
  is_export_supported,
  is_export_processing_supported,	
  export_file_name_pattern
)
select 
  external_system_configuration_id + 100,
  external_system_id,
  market_mandant_id + 100,
  case external_market_code when 'NL' then 'UA' else null end,
  external_mandant_code,
  external_mandant_subsidiary_code,
  null,
  null,
  case when external_system_id = 18 then true else false end,
  false,
  case when external_system_id = 18 then true else false end,
  case when external_system_id = 18 then true else false end,
  null
from lsy_external_system_configuration
where market_mandant_id between 1100 and 1199;


insert into lcu_customer_classification (
  customer_classification_id,
  market_id,
  customer_classification_code,
  customer_classification_name,
  customer_care_type,
  external_customer_classification_code
)
select 
  customer_classification_id + 100,
  12,
  customer_classification_code,
  customer_classification_name,
  customer_care_type,
  external_customer_classification_code
from lcu_customer_classification
where market_id = 11;

insert into lcu_customer_origin_group (
  customer_origin_group_id,
  market_id,
  customer_origin_group_code,
  customer_origin_group_name,
  customer_care_type	
)
select 
  customer_origin_group_id + 100,
  12,
  customer_origin_group_code,
  customer_origin_group_name,
  customer_care_type	
from lcu_customer_origin_group
where market_id = 11;

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,	
  customer_origin_name,	
  active,
  external_customer_origin_code
)
select
  customer_origin_id + 10000,
  customer_origin_group_id + 100,
  customer_origin_code,	
  customer_origin_name,	
  active,
  external_customer_origin_code
from lcu_customer_origin
where customer_origin_group_id between 1101 and 1199;

insert into lcu_customer_branch_group (
  customer_branch_group_id,
  market_id,
  customer_branch_group_code,
  customer_branch_group_name
)
values (
  12,
  12,
  '12',
  'Ukraine - customer branches'	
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
  customer_branch_id + 1000,
  12,
  customer_branch_code,
  customer_branch_name,
  active,	
  external_customer_branch_code
from lcu_customer_branch
where customer_branch_group_id = 11;



insert into dco_contact_category (
  contact_category_id,
  market_id,
  contact_category_code,	
  contact_category_name,	
  is_dealer_category,
  is_customer_category)
select
  contact_category_id + 700,
  12,
  replace(contact_category_code, '_5', '_12'),	
  contact_category_name,	
  is_dealer_category,
  is_customer_category
from dco_contact_category
where market_id = 5;

commit;


