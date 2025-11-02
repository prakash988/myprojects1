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
  new_customer_contract_minimal_customer_total_vehicle_count
)
values (
  125,
  101,
  '125',
  'Kundengruppe "K+1"',
  'K',
  0,
  1,
  1,
  1,
  0,
  'D',
  5
);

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
  new_customer_contract_minimal_customer_total_vehicle_count
)
values (
  126,
  101,
  '126',
  'Kundengruppe "K+2"',
  'K',
  0,
  1,
  1,
  1,
  0,
  'D',
  5
);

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
  new_customer_contract_minimal_customer_total_vehicle_count
)
values (
  127,
  101,
  '127',
  'Kundengruppe "K+3"',
  'K',
  0,
  1,
  1,
  1,
  0,
  'D',
  5
);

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
  new_customer_contract_minimal_customer_total_vehicle_count
)
values (
  128,
  101,
  '128',
  'Kundengruppe "K+4"',
  'K',
  0,
  1,
  1,
  1,
  0,
  'D',
  5
);

commit
go


