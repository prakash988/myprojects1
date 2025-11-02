/*
  Inserts new customer contract type 

  (c) 2019 Baader Computer, Roman Kunovsky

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
  is_same_dealer_number_for_customer_supported,
  is_default_discount_recommended_per_default,
  is_same_contract_conditions_for_contract_supported
)
values (
  48,
  1,
  '48',
  'Sonderzusage "L"',
  'L',
  1,
  0,
  1,
  0,
  0,
  'D',
  null,
  0,
  0,
  0,
  0,
  1);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
select 
  1800 + (ROW_NUMBER() OVER(ORDER BY ctur.user_role_def_id ASC)),
  48,
  ctur.user_role_def_id
  
from lcu_contract_type_user_role ctur
     join lcu_contract_type ct on (ct.contract_type_id = ctur.contract_type_id)
where ct.contract_type_group_id = 1 and ct.contract_type_name = 'Sonderzusage "E" (Sondergeschäft)';

insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
select 
  4800 + (ROW_NUMBER() OVER(ORDER BY ctr.contract_type_report_id ASC)),
  48,
  ctr.report_type,
  ctr.contract_type_alias,
  ctr.discount_value_alias,
  ctr.is_internal
from lcu_contract_type_report ctr
     join lcu_contract_type ct on (ct.contract_type_id = ctr.contract_type_id)
where ct.contract_type_group_id = 1 and ct.contract_type_name = 'Sonderzusage "E" (Sondergeschäft)';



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
  is_same_dealer_number_for_customer_supported,
  is_default_discount_recommended_per_default,
  is_same_contract_conditions_for_contract_supported
)
values (
  141,
  101,
  '141',
  'Sonderzusage "L"',
  'L',
  1,
  0,
  1,
  0,
  0,
  'D',
  null,
  0,
  0,
  0,
  0,
  1);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
select 
  1810 + (ROW_NUMBER() OVER(ORDER BY ctur.user_role_def_id ASC)),
  141,
  ctur.user_role_def_id
  
from lcu_contract_type_user_role ctur
     join lcu_contract_type ct on (ct.contract_type_id = ctur.contract_type_id)
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Sonderzusage "E" (Sondergeschäft)';

insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
select 
  14100 + (ROW_NUMBER() OVER(ORDER BY ctr.contract_type_report_id ASC)),
  141,
  ctr.report_type,
  ctr.contract_type_alias,
  ctr.discount_value_alias,
  ctr.is_internal
from lcu_contract_type_report ctr
     join lcu_contract_type ct on (ct.contract_type_id = ctr.contract_type_id)
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Sonderzusage "E" (Sondergeschäft)';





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
  is_same_dealer_number_for_customer_supported,
  is_default_discount_recommended_per_default,
  is_same_contract_conditions_for_contract_supported
)
values (
  241,
  201,
  '241',
  'Sonderzusage "L"',
  'L',
  1,
  0,
  1,
  0,
  0,
  'D',
  null,
  0,
  0,
  0,
  0,
  1);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
select 
  1810 + (ROW_NUMBER() OVER(ORDER BY ctur.user_role_def_id ASC)),
  241,
  ctur.user_role_def_id
  
from lcu_contract_type_user_role ctur
     join lcu_contract_type ct on (ct.contract_type_id = ctur.contract_type_id)
where ct.contract_type_group_id = 201 and ct.contract_type_name = 'Sonderzusage "E" (Sondergeschäft)';

insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
select 
  24100 + (ROW_NUMBER() OVER(ORDER BY ctr.contract_type_report_id ASC)),
  241,
  ctr.report_type,
  ctr.contract_type_alias,
  ctr.discount_value_alias,
  ctr.is_internal
from lcu_contract_type_report ctr
     join lcu_contract_type ct on (ct.contract_type_id = ctr.contract_type_id)
where ct.contract_type_group_id = 201 and ct.contract_type_name = 'Sonderzusage "E" (Sondergeschäft)';




commit
go


