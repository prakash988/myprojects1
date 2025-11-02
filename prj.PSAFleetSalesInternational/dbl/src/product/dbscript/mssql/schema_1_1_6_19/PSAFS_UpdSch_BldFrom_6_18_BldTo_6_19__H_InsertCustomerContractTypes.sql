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
  142,
  101,
  '142',
  'Lieferabkommen "G"',
  'G',
  0,
  1,
  1,
  0,
  0,
  'D',
  null,
  1,
  1,
  1,
  0,
  0);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
select 
  1810 + (ROW_NUMBER() OVER(ORDER BY ctur.user_role_def_id ASC)),
  142,
  ctur.user_role_def_id
  
from lcu_contract_type_user_role ctur
     join lcu_contract_type ct on (ct.contract_type_id = ctur.contract_type_id)
where ct.contract_type_group_id = 1 and ct.contract_type_name = 'Lieferabkommen "G"';

insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
select 
  14200 + (ROW_NUMBER() OVER(ORDER BY ctr.contract_type_report_id ASC)),
  142,
  ctr.report_type,
  ctr.contract_type_alias,
  ctr.discount_value_alias,
  ctr.is_internal
from lcu_contract_type_report ctr
     join lcu_contract_type ct on (ct.contract_type_id = ctr.contract_type_id)
where ct.contract_type_group_id = 1 and ct.contract_type_name = 'Lieferabkommen "G"';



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
  143,
  101,
  '143',
  'Rahmenabkommen "C"',
  'C',
  1,
  0,
  1,
  0,
  0,
  'D',
  null,
  1,
  1,
  1,
  0,
  0);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
select 
  1820 + (ROW_NUMBER() OVER(ORDER BY ctur.user_role_def_id ASC)),
  143,
  ctur.user_role_def_id
  
from lcu_contract_type_user_role ctur
     join lcu_contract_type ct on (ct.contract_type_id = ctur.contract_type_id)
where ct.contract_type_group_id = 1 and ct.contract_type_name = 'Rahmenabkommen "C"';

insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
select 
  14300 + (ROW_NUMBER() OVER(ORDER BY ctr.contract_type_report_id ASC)),
  143,
  ctr.report_type,
  ctr.contract_type_alias,
  ctr.discount_value_alias,
  ctr.is_internal
from lcu_contract_type_report ctr
     join lcu_contract_type ct on (ct.contract_type_id = ctr.contract_type_id)
where ct.contract_type_group_id = 1 and ct.contract_type_name = 'Rahmenabkommen "C"';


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
  144,
  101,
  '144',
  'Lieferabkommen "G-Plus"',
  'G',
  0,
  1,
  1,
  0,
  0,
  'D',
  null,
  1,
  1,
  1,
  0,
  0);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
select 
  1830 + (ROW_NUMBER() OVER(ORDER BY ctur.user_role_def_id ASC)),
  144,
  ctur.user_role_def_id
  
from lcu_contract_type_user_role ctur
     join lcu_contract_type ct on (ct.contract_type_id = ctur.contract_type_id)
where ct.contract_type_group_id = 1 and ct.contract_type_name = 'Rahmenabkommen "C"';

insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
select 
  14400 + (ROW_NUMBER() OVER(ORDER BY ctr.contract_type_report_id ASC)),
  144,
  ctr.report_type,
  ctr.contract_type_alias,
  ctr.discount_value_alias,
  ctr.is_internal
from lcu_contract_type_report ctr
     join lcu_contract_type ct on (ct.contract_type_id = ctr.contract_type_id)
where ct.contract_type_group_id = 1 and ct.contract_type_name = 'Lieferabkommen "G"';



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
  145,
  101,
  '145',
  'Rahmenabkommen "C-Plus"',
  'C',
  1,
  0,
  1,
  0,
  0,
  'D',
  null,
  1,
  1,
  1,
  0,
  0);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
select 
  1840 + (ROW_NUMBER() OVER(ORDER BY ctur.user_role_def_id ASC)),
  145,
  ctur.user_role_def_id
  
from lcu_contract_type_user_role ctur
     join lcu_contract_type ct on (ct.contract_type_id = ctur.contract_type_id)
where ct.contract_type_group_id = 1 and ct.contract_type_name = 'Rahmenabkommen "C"';

insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
select 
  14500 + (ROW_NUMBER() OVER(ORDER BY ctr.contract_type_report_id ASC)),
  145,
  ctr.report_type,
  ctr.contract_type_alias,
  ctr.discount_value_alias,
  ctr.is_internal
from lcu_contract_type_report ctr
     join lcu_contract_type ct on (ct.contract_type_id = ctr.contract_type_id)
where ct.contract_type_group_id = 1 and ct.contract_type_name = 'Rahmenabkommen "C"';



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
  242,
  201,
  '242',
  'Lieferabkommen "G"',
  'G',
  0,
  1,
  1,
  0,
  0,
  'D',
  null,
  1,
  1,
  1,
  0,
  0);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
select 
  1850 + (ROW_NUMBER() OVER(ORDER BY ctur.user_role_def_id ASC)),
  242,
  ctur.user_role_def_id
  
from lcu_contract_type_user_role ctur
     join lcu_contract_type ct on (ct.contract_type_id = ctur.contract_type_id)
where ct.contract_type_group_id = 1 and ct.contract_type_name = 'Lieferabkommen "G"';

insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
select 
  24200 + (ROW_NUMBER() OVER(ORDER BY ctr.contract_type_report_id ASC)),
  242,
  ctr.report_type,
  ctr.contract_type_alias,
  ctr.discount_value_alias,
  ctr.is_internal
from lcu_contract_type_report ctr
     join lcu_contract_type ct on (ct.contract_type_id = ctr.contract_type_id)
where ct.contract_type_group_id = 1 and ct.contract_type_name = 'Lieferabkommen "G"';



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
  243,
  201,
  '243',
  'Rahmenabkommen "C"',
  'C',
  1,
  0,
  1,
  0,
  0,
  'D',
  null,
  1,
  1,
  1,
  0,
  0);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
select 
  1860 + (ROW_NUMBER() OVER(ORDER BY ctur.user_role_def_id ASC)),
  243,
  ctur.user_role_def_id
  
from lcu_contract_type_user_role ctur
     join lcu_contract_type ct on (ct.contract_type_id = ctur.contract_type_id)
where ct.contract_type_group_id = 1 and ct.contract_type_name = 'Rahmenabkommen "C"';

insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
select 
  24300 + (ROW_NUMBER() OVER(ORDER BY ctr.contract_type_report_id ASC)),
  243,
  ctr.report_type,
  ctr.contract_type_alias,
  ctr.discount_value_alias,
  ctr.is_internal
from lcu_contract_type_report ctr
     join lcu_contract_type ct on (ct.contract_type_id = ctr.contract_type_id)
where ct.contract_type_group_id = 1 and ct.contract_type_name = 'Rahmenabkommen "C"';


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
  244,
  201,
  '244',
  'Lieferabkommen "G-Plus"',
  'G',
  0,
  1,
  1,
  0,
  0,
  'D',
  null,
  1,
  1,
  1,
  0,
  0);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
select 
  1870 + (ROW_NUMBER() OVER(ORDER BY ctur.user_role_def_id ASC)),
  244,
  ctur.user_role_def_id
  
from lcu_contract_type_user_role ctur
     join lcu_contract_type ct on (ct.contract_type_id = ctur.contract_type_id)
where ct.contract_type_group_id = 1 and ct.contract_type_name = 'Rahmenabkommen "C"';

insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
select 
  24400 + (ROW_NUMBER() OVER(ORDER BY ctr.contract_type_report_id ASC)),
  244,
  ctr.report_type,
  ctr.contract_type_alias,
  ctr.discount_value_alias,
  ctr.is_internal
from lcu_contract_type_report ctr
     join lcu_contract_type ct on (ct.contract_type_id = ctr.contract_type_id)
where ct.contract_type_group_id = 1 and ct.contract_type_name = 'Lieferabkommen "G"';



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
  245,
  201,
  '245',
  'Rahmenabkommen "C-Plus"',
  'C',
  1,
  0,
  1,
  0,
  0,
  'D',
  null,
  1,
  1,
  1,
  0,
  0);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
select 
  1880 + (ROW_NUMBER() OVER(ORDER BY ctur.user_role_def_id ASC)),
  245,
  ctur.user_role_def_id
  
from lcu_contract_type_user_role ctur
     join lcu_contract_type ct on (ct.contract_type_id = ctur.contract_type_id)
where ct.contract_type_group_id = 1 and ct.contract_type_name = 'Rahmenabkommen "C"';

insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
select 
  24500 + (ROW_NUMBER() OVER(ORDER BY ctr.contract_type_report_id ASC)),
  245,
  ctr.report_type,
  ctr.contract_type_alias,
  ctr.discount_value_alias,
  ctr.is_internal
from lcu_contract_type_report ctr
     join lcu_contract_type ct on (ct.contract_type_id = ctr.contract_type_id)
where ct.contract_type_group_id = 1 and ct.contract_type_name = 'Rahmenabkommen "C"';



commit
go


