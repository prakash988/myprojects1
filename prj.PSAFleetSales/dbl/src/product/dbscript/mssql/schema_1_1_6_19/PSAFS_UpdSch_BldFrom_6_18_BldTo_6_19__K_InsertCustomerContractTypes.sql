/*
  Inserts new customer contract type 

  (c) 2019 Baader Computer, Roman Kunovsky

*/

begin transaction
go

/* New contract types for CITROEN */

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
  147,
  101,
  '147',
  'Sonderzusage "C" (Groﬂflotte)',
  'C',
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
  1850 + (ROW_NUMBER() OVER(ORDER BY ctur.user_role_def_id ASC)),
  147,
  ctur.user_role_def_id
  
from lcu_contract_type_user_role ctur
     join lcu_contract_type ct on (ct.contract_type_id = ctur.contract_type_id)
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Sonderzusage "G" (Groﬂflotte)';

insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
select 
  14700 + (ROW_NUMBER() OVER(ORDER BY ctr.contract_type_report_id ASC)),
  147,
  ctr.report_type,
  ctr.contract_type_alias,
  ctr.discount_value_alias,
  ctr.is_internal
from lcu_contract_type_report ctr
     join lcu_contract_type ct on (ct.contract_type_id = ctr.contract_type_id)
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Sonderzusage "G" (Groﬂflotte)';


/* New contract types for DS */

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
  247,
  201,
  '247',
  'Sonderzusage "C" (Groﬂflotte)',
  'C',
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
  1860 + (ROW_NUMBER() OVER(ORDER BY ctur.user_role_def_id ASC)),
  247,
  ctur.user_role_def_id
  
from lcu_contract_type_user_role ctur
     join lcu_contract_type ct on (ct.contract_type_id = ctur.contract_type_id)
where ct.contract_type_group_id = 201 and ct.contract_type_name = 'Sonderzusage "G" (Groﬂflotte)';

insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
select 
  24700 + (ROW_NUMBER() OVER(ORDER BY ctr.contract_type_report_id ASC)),
  247,
  ctr.report_type,
  ctr.contract_type_alias,
  ctr.discount_value_alias,
  ctr.is_internal
from lcu_contract_type_report ctr
     join lcu_contract_type ct on (ct.contract_type_id = ctr.contract_type_id)
where ct.contract_type_group_id = 201 and ct.contract_type_name = 'Sonderzusage "G" (Groﬂflotte)';



commit
go


