/*
  Inserts new customer contract type 

  (c) 2017 Baader Computer, Roman Kunovsky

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
  contract_bonus_type
)
values (
  124,
  101,
  '124',
  'Autovermieter - überregional',
  '6',
  1,
  1,
  1,
  1,
  0,
  'D'
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1393,
  124,
  1
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1394,
  124,
  2
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1395,
  124,
  3
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1396,
  124,
  4
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1397,
  124,
  5
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1398,
  124,
  6
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1399,
  124,
  7
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1400,
  124,
  11
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1401,
  124,
  12
);


commit;
go


