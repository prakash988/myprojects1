/*
  Inserts new customer contract type 

  (c) 2016 Baader Computer, Roman Kunovsky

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
  25,
  1,
  '25',
  'Sonderprämie Mercata',
  'G',
  1,
  0,
  1,
  0,
  0,
  'D'
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1258,
  25,
  1
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1259,
  25,
  2
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1260,
  25,
  3
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1261,
  25,
  4
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1262,
  25,
  5
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1263,
  25,
  6
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1264,
  25,
  7
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1265,
  25,
  11
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1266,
  25,
  12
);




commit
--rollback
go


