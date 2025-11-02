/*
  Inserts new customer contract type 

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go

insert into lcu_contract_type (
  contract_type_id,
  contract_type_group_id,
  contract_type_code,
  contract_type_name,
  contract_usage_type,
  for_mandant_customer,
  for_non_mandant_customer,
  active,
  action_code_supported,
  action_bonus_supported,
  contract_bonus_type,
  new_customer_contract_minimal_customer_total_vehicle_count,
  is_not_used_car_models_allowed_per_default,
  is_car_count_required_per_default,
  is_same_dealer_number_for_customer_supported
)
select 
  44 as contract_type_id,
  ct.contract_type_group_id,
  '44',
  'RA "E" mit Sonderzusage',
  'E',
  ct.for_mandant_customer,
  ct.for_non_mandant_customer,
  ct.active,
  ct.action_code_supported,
  ct.action_bonus_supported,
  ct.contract_bonus_type,
  ct.new_customer_contract_minimal_customer_total_vehicle_count,
  ct.is_not_used_car_models_allowed_per_default,
  ct.is_car_count_required_per_default,
  ct.is_same_dealer_number_for_customer_supported
from lcu_contract_type ct
where ct.contract_type_id = 43;

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
select 
  1479 + (ROW_NUMBER() OVER(ORDER BY ctur.user_role_def_id ASC)),
  44,
  ctur.user_role_def_id
  
from lcu_contract_type_user_role ctur
where ctur.contract_type_id = 43;

insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
select 
  4400 + (ROW_NUMBER() OVER(ORDER BY ctr.contract_type_report_id ASC)),
  44,
  ctr.report_type,
  ctr.contract_type_alias,
  ctr.discount_value_alias,
  ctr.is_internal
from lcu_contract_type_report ctr
where ctr.contract_type_id = 43;



insert into lcu_contract_type (
  contract_type_id,
  contract_type_group_id,
  contract_type_code,
  contract_type_name,
  contract_usage_type,
  for_mandant_customer,
  for_non_mandant_customer,
  active,
  action_code_supported,
  action_bonus_supported,
  contract_bonus_type,
  new_customer_contract_minimal_customer_total_vehicle_count,
  is_not_used_car_models_allowed_per_default,
  is_car_count_required_per_default,
  is_same_dealer_number_for_customer_supported
)
select 
  129 as contract_type_id,
  ct.contract_type_group_id,
  '129',
  'So.Zu. Kundengruppe "E"',
  'E',
  ct.for_mandant_customer,
  ct.for_non_mandant_customer,
  ct.active,
  ct.action_code_supported,
  ct.action_bonus_supported,
  ct.contract_bonus_type,
  ct.new_customer_contract_minimal_customer_total_vehicle_count,
  ct.is_not_used_car_models_allowed_per_default,
  ct.is_car_count_required_per_default,
  ct.is_same_dealer_number_for_customer_supported
from lcu_contract_type ct
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Sonderzusage';


insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
select 
  1489 + (ROW_NUMBER() OVER(ORDER BY ctur.user_role_def_id ASC)),
  129,
  ctur.user_role_def_id
  
from lcu_contract_type_user_role ctur
     join lcu_contract_type ct on (ct.contract_type_id = ctur.contract_type_id)
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Sonderzusage';


insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
select 
  12900 + (ROW_NUMBER() OVER(ORDER BY ctr.contract_type_report_id ASC)),
  129,
  ctr.report_type,
  ctr.contract_type_alias,
  ctr.discount_value_alias,
  ctr.is_internal
from lcu_contract_type_report ctr
     join lcu_contract_type ct on (ct.contract_type_id = ctr.contract_type_id)
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Sonderzusage';


commit
go


