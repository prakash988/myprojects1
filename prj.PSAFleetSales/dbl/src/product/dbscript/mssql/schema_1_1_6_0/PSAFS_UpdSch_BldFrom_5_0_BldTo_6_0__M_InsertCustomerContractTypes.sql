/*
  Inserts new customer contract type 

  (c) 2016 Baader Computer, Roman Kunovsky

*/

begin transaction
go


update lcu_contract_type set active=0 where contract_type_id=5;
update lcu_contract_type set active=0 where contract_type_id=7;

/* PEU */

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
  contract_bonus_type
)
values (
  38,
  1,
  '38',
  'LA "G"',
  'G',
  0,
  1,
  1,
  0,
  0,
  'D'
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
  contract_bonus_type
)
values (
  39,
  1,
  '39',
  'LA "G+1"',
  'G',
  0,
  1,
  1,
  0,
  0,
  'D'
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
  contract_bonus_type
)
values (
  40,
  1,
  '40',
  'LA "G+2"',
  'G',
  0,
  1,
  1,
  0,
  0,
  'D'
);

/* CIT */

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
  contract_bonus_type
)
values (
  121,
  101,
  '121',
  'LA "G"',
  'G',
  0,
  1,
  1,
  1,
  0,
  'D'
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
  contract_bonus_type
)
values (
  122,
  101,
  '122',
  'LA "G+1"',
  'G',
  0,
  1,
  1,
  1,
  0,
  'D'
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
  contract_bonus_type
)
values (
  123,
  101,
  '123',
  'LA "G+2"',
  'G',
  0,
  1,
  1,
  1,
  0,
  'D'
);

commit;
go


