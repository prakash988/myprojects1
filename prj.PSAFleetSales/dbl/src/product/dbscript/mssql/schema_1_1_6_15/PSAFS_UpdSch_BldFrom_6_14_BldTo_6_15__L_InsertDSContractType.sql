/*
  Inserts "DS" mandant data (contract type)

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
  is_car_count_required_per_default,
  is_same_dealer_number_for_customer_supported,
  is_not_used_car_models_allowed_per_default,
  is_default_discount_recommended_per_default)
select
  contract_type_id + 100,
  201,
  '2' + substring(contract_type_code, 2, 10),
  contract_type_name,
  contract_usage_type,
  for_mandant_customer,
  for_non_mandant_customer,
  active,
  action_code_supported,
  action_bonus_supported,
  contract_bonus_type,
  new_customer_contract_minimal_customer_total_vehicle_count,
  is_car_count_required_per_default,
  is_same_dealer_number_for_customer_supported,
  is_not_used_car_models_allowed_per_default,
  is_default_discount_recommended_per_default
from lcu_contract_type
where contract_type_group_id = 101 and contract_type_name in (
  'Autovermieter - überregional'
);


insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal)
select 
  ctr.contract_type_report_id + 10000,
  ct.contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
from lcu_contract_type_report ctr
     join lcu_contract_type ct on (ct.contract_type_id = ctr.contract_type_id+100)
where ct.contract_type_group_id = 201 and ct.contract_type_name in ('Autovermieter - überregional') and ctr.report_type <> 'F';




insert into lcu_contract_type_user_role(
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id)
select 
  1792 + (ROW_NUMBER() OVER (ORDER BY ctur.contract_type_user_role_id)),
  ct.contract_type_id,
  user_role_def_id
from lcu_contract_type_user_role ctur
     join lcu_contract_type ct on (ct.contract_type_id = ctur.contract_type_id+100)
where ct.contract_type_group_id = 201 and ct.contract_type_name in ('Autovermieter - überregional');


commit
go
