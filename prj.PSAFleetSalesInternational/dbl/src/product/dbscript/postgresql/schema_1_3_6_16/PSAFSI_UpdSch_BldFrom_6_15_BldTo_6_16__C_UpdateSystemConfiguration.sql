/*
  Updates the system configuration

  (c) 2022 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into lsy_market_mandant (
  market_mandant_id,
  market_id,
  mandant_id,
  external_mandant_code	
)
values (
  14,
  1,
  4,
  'OV'	
);

insert into lsy_market_mandant (
  market_mandant_id,
  market_id,
  mandant_id,
  external_mandant_code	
)
values (
  15,
  1,
  5,
  'VA'	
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
  market_mandant_id - 20,	
  market_mandant_id - 20,	
  opt_in_email_response_in_days,
  imported_car_model_set_name,
  false,
  profitability_study_progress_duration_in_minutes,
  is_discount_amount_supported,
  true,
  true,
  false,
  true,
  true
from dsy_system_configuration
where market_mandant_id in (31, 32, 33, 34);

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
  15,	
  15,	
  opt_in_email_response_in_days,
  imported_car_model_set_name,
  false,
  profitability_study_progress_duration_in_minutes,
  is_discount_amount_supported,
  true,
  true,
  false,
  true,
  true
from dsy_system_configuration
where market_mandant_id in (34);

commit;

