/*
  Inserts new customer contract type 

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go

update lcu_contract_type 
set  
  for_mandant_customer = 1,
  for_non_mandant_customer = 0,
  new_customer_contract_minimal_customer_total_vehicle_count = null,
  is_not_used_car_models_allowed_per_default = 1,
  is_car_count_required_per_default = 0,
  is_same_dealer_number_for_customer_supported = 0
where contract_type_group_id = 101 and contract_type_name in ('Kundengruppe "K+1"', 'Kundengruppe "K+2"');


insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
select 
  1499 + (ROW_NUMBER() OVER(ORDER BY ctur.user_role_def_id ASC)),
  125,
  ctur.user_role_def_id
  
from lcu_contract_type_user_role ctur
     join lcu_contract_type ct on (ct.contract_type_id = ctur.contract_type_id)
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Kundengruppe "G"' and ctur.user_role_def_id <> 10;


insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
select 
  1509 + (ROW_NUMBER() OVER(ORDER BY ctur.user_role_def_id ASC)),
  126,
  ctur.user_role_def_id
  
from lcu_contract_type_user_role ctur
     join lcu_contract_type ct on (ct.contract_type_id = ctur.contract_type_id)
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Kundengruppe "G"' and ctur.user_role_def_id <> 10;


delete from lcu_contract_type_report
where contract_type_id in (125, 126) and report_type <> 'F';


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
  130 as contract_type_id,
  ct.contract_type_group_id,
  '130',
  'Kundengruppe "K"',
  'K',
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
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Kundengruppe "K+1"';


insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
select 
  1519 + (ROW_NUMBER() OVER(ORDER BY ctur.user_role_def_id ASC)),
  130,
  ctur.user_role_def_id
  
from lcu_contract_type_user_role ctur
     join lcu_contract_type ct on (ct.contract_type_id = ctur.contract_type_id)
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Kundengruppe "K+1"';


insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
select 
  13000 + (ROW_NUMBER() OVER(ORDER BY ctr.contract_type_report_id ASC)),
  130,
  ctr.report_type,
  ctr.contract_type_alias,
  ctr.discount_value_alias,
  ctr.is_internal
from lcu_contract_type_report ctr
     join lcu_contract_type ct on (ct.contract_type_id = ctr.contract_type_id)
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Kundengruppe "K+1"';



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
  131 as contract_type_id,
  ct.contract_type_group_id,
  '131',
  'Behinderte "H"',
  'H',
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
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Kundengruppe "K+1"';


insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
select 
  1529 + (ROW_NUMBER() OVER(ORDER BY ctur.user_role_def_id ASC)),
  131,
  ctur.user_role_def_id
  
from lcu_contract_type_user_role ctur
     join lcu_contract_type ct on (ct.contract_type_id = ctur.contract_type_id)
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Kundengruppe "K+1"';


insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
select 
  13100 + (ROW_NUMBER() OVER(ORDER BY ctr.contract_type_report_id ASC)),
  131,
  ctr.report_type,
  ctr.contract_type_alias,
  ctr.discount_value_alias,
  ctr.is_internal
from lcu_contract_type_report ctr
     join lcu_contract_type ct on (ct.contract_type_id = ctr.contract_type_id)
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Kundengruppe "K+1"';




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
  132 as contract_type_id,
  ct.contract_type_group_id,
  '132',
  'VIP-Geschäfte "Z"',
  'Z',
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
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Kundengruppe "K+1"';


insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
select 
  1539 + (ROW_NUMBER() OVER(ORDER BY ctur.user_role_def_id ASC)),
  132,
  ctur.user_role_def_id
  
from lcu_contract_type_user_role ctur
     join lcu_contract_type ct on (ct.contract_type_id = ctur.contract_type_id)
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Kundengruppe "K+1"';


insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
select 
  13200 + (ROW_NUMBER() OVER(ORDER BY ctr.contract_type_report_id ASC)),
  132,
  ctr.report_type,
  ctr.contract_type_alias,
  ctr.discount_value_alias,
  ctr.is_internal
from lcu_contract_type_report ctr
     join lcu_contract_type ct on (ct.contract_type_id = ctr.contract_type_id)
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Kundengruppe "K+1"';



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
  133 as contract_type_id,
  ct.contract_type_group_id,
  '133',
  'Taxen "T"',
  'T',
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
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Kundengruppe "K+1"';


insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
select 
  1549 + (ROW_NUMBER() OVER(ORDER BY ctur.user_role_def_id ASC)),
  133,
  ctur.user_role_def_id
  
from lcu_contract_type_user_role ctur
     join lcu_contract_type ct on (ct.contract_type_id = ctur.contract_type_id)
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Kundengruppe "K+1"';


insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
select 
  13300 + (ROW_NUMBER() OVER(ORDER BY ctr.contract_type_report_id ASC)),
  133,
  ctr.report_type,
  ctr.contract_type_alias,
  ctr.discount_value_alias,
  ctr.is_internal
from lcu_contract_type_report ctr
     join lcu_contract_type ct on (ct.contract_type_id = ctr.contract_type_id)
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Kundengruppe "K+1"';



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
  134 as contract_type_id,
  ct.contract_type_group_id,
  '134',
  'Fahrschulen "F"',
  'F',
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
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Kundengruppe "K+1"';


insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
select 
  1559 + (ROW_NUMBER() OVER(ORDER BY ctur.user_role_def_id ASC)),
  134,
  ctur.user_role_def_id
  
from lcu_contract_type_user_role ctur
     join lcu_contract_type ct on (ct.contract_type_id = ctur.contract_type_id)
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Kundengruppe "K+1"';


insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
select 
  13400 + (ROW_NUMBER() OVER(ORDER BY ctr.contract_type_report_id ASC)),
  134,
  ctr.report_type,
  ctr.contract_type_alias,
  ctr.discount_value_alias,
  ctr.is_internal
from lcu_contract_type_report ctr
     join lcu_contract_type ct on (ct.contract_type_id = ctr.contract_type_id)
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Kundengruppe "K+1"';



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
  135 as contract_type_id,
  ct.contract_type_group_id,
  '135',
  'Kommunen "X"',
  'X',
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
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Kundengruppe "K+1"';


insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
select 
  1569 + (ROW_NUMBER() OVER(ORDER BY ctur.user_role_def_id ASC)),
  135,
  ctur.user_role_def_id
  
from lcu_contract_type_user_role ctur
     join lcu_contract_type ct on (ct.contract_type_id = ctur.contract_type_id)
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Kundengruppe "K+1"';


insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
select 
  13500 + (ROW_NUMBER() OVER(ORDER BY ctr.contract_type_report_id ASC)),
  135,
  ctr.report_type,
  ctr.contract_type_alias,
  ctr.discount_value_alias,
  ctr.is_internal
from lcu_contract_type_report ctr
     join lcu_contract_type ct on (ct.contract_type_id = ctr.contract_type_id)
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Kundengruppe "K+1"';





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
  136 as contract_type_id,
  ct.contract_type_group_id,
  '136',
  'Fahrzeugumbauer "U"',
  'U',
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
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Kundengruppe "K+1"';


insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
) 
select 
  1579 + (ROW_NUMBER() OVER(ORDER BY ctur.user_role_def_id ASC)),
  136,
  ctur.user_role_def_id
  
from lcu_contract_type_user_role ctur
     join lcu_contract_type ct on (ct.contract_type_id = ctur.contract_type_id)
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Kundengruppe "K+1"';


insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
select 
  13600 + (ROW_NUMBER() OVER(ORDER BY ctr.contract_type_report_id ASC)),
  136,
  ctr.report_type,
  ctr.contract_type_alias,
  ctr.discount_value_alias,
  ctr.is_internal
from lcu_contract_type_report ctr
     join lcu_contract_type ct on (ct.contract_type_id = ctr.contract_type_id)
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Kundengruppe "K+1"';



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
  137,
  101,
  '137',
  'Sonderzusage "K"',
  'K',
  0,
  1,
  1,
  0,
  0,
  'D',
  null,
  1,
  1,
  1);

insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
select 
  13700 + (ROW_NUMBER() OVER(ORDER BY ctr.contract_type_report_id ASC)),
  137,
  ctr.report_type,
  ctr.contract_type_alias,
  ctr.discount_value_alias,
  ctr.is_internal
from lcu_contract_type_report ctr
     join lcu_contract_type ct on (ct.contract_type_id = ctr.contract_type_id)
where ct.contract_type_group_id = 101 and ct.contract_type_name = 'Kundengruppe "K+1"';


commit
go


