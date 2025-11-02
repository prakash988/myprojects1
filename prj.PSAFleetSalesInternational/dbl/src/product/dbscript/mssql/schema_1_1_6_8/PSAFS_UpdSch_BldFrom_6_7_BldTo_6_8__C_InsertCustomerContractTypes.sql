/*
  Inserts new customer contract type 

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go

update lcu_contract_type
set active = 0
where contract_type_group_id = 1 and contract_type_name in ('RA "C" mit Sonderzusage', 'RA "E" mit Sonderzusage', 'Verband So.Zu.');

update lcu_contract_type
set active = 0
where contract_type_group_id = 101 and contract_type_name in ('Sonderzusage', 'So.Zu. Kundengruppe "E"');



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
values (
  45,
  1,
  '45',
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
  0);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
select 
  1590 + (ROW_NUMBER() OVER(ORDER BY ctur.user_role_def_id ASC)),
  45,
  ctur.user_role_def_id
  
from lcu_contract_type_user_role ctur
     join lcu_contract_type ct on (ct.contract_type_id = ctur.contract_type_id)
where ct.contract_type_group_id = 1 and ct.contract_type_name = 'RA "C" mit Sonderzusage';

insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
select 
  4500 + (ROW_NUMBER() OVER(ORDER BY ctr.contract_type_report_id ASC)),
  45,
  ctr.report_type,
  ctr.contract_type_alias,
  ctr.discount_value_alias,
  ctr.is_internal
from lcu_contract_type_report ctr
     join lcu_contract_type ct on (ct.contract_type_id = ctr.contract_type_id)
where ct.contract_type_group_id = 1 and ct.contract_type_name = 'RA "C" mit Sonderzusage';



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
values (
  46,
  1,
  '46',
  'Sonderzusage "E" (Sondergesch‰ft)',
  'E',
  1,
  0,
  1,
  0,
  0,
  'D',
  null,
  0,
  0,
  0);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
select 
  1600 + (ROW_NUMBER() OVER(ORDER BY ctur.user_role_def_id ASC)),
  46,
  ctur.user_role_def_id
  
from lcu_contract_type_user_role ctur
     join lcu_contract_type ct on (ct.contract_type_id = ctur.contract_type_id)
where ct.contract_type_group_id = 1 and ct.contract_type_name = 'RA "E" mit Sonderzusage';

insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
select 
  4600 + (ROW_NUMBER() OVER(ORDER BY ctr.contract_type_report_id ASC)),
  46,
  ctr.report_type,
  ctr.contract_type_alias,
  ctr.discount_value_alias,
  ctr.is_internal
from lcu_contract_type_report ctr
     join lcu_contract_type ct on (ct.contract_type_id = ctr.contract_type_id)
where ct.contract_type_group_id = 1 and ct.contract_type_name = 'RA "E" mit Sonderzusage';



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
values (
  47,
  1,
  '47',
  'Sonderzusage "A" (Verband)',
  'A',
  1,
  1,
  1,
  0,
  0,
  'D',
  null,
  0,
  0,
  0);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
select 
  1610 + (ROW_NUMBER() OVER(ORDER BY ctur.user_role_def_id ASC)),
  47,
  ctur.user_role_def_id
  
from lcu_contract_type_user_role ctur
     join lcu_contract_type ct on (ct.contract_type_id = ctur.contract_type_id)
where ct.contract_type_group_id = 1 and ct.contract_type_name = 'Verband So.Zu.';

insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
select 
  4700 + (ROW_NUMBER() OVER(ORDER BY ctr.contract_type_report_id ASC)),
  47,
  ctr.report_type,
  ctr.contract_type_alias,
  ctr.discount_value_alias,
  ctr.is_internal
from lcu_contract_type_report ctr
     join lcu_contract_type ct on (ct.contract_type_id = ctr.contract_type_id)
where ct.contract_type_group_id = 1 and ct.contract_type_name = 'Verband So.Zu.';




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
values (
  138,
  101,
  '138',
  'Sonderzusage "G" (Groﬂflotte)',
  'G',
  1,
  1,
  1,
  1,
  0,
  'D',
  null,
  0,
  0,
  0);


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
values (
  139,
  101,
  '139',
  'Sonderzusage "E" (Sondergesch‰ft)',
  'E',
  1,
  1,
  1,
  1,
  0,
  'D',
  null,
  0,
  0,
  0);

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
values (
  140,
  101,
  '140',
  'Sonderzusage "A" (Verband)',
  'A',
  1,
  1,
  1,
  1,
  0,
  'D',
  null,
  0,
  0,
  0);

commit
go


