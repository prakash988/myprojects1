/*
  Inserts available user roles for contract types.

  (c) 2015 Baader Computer, Roman Kunovsky
*/

begin transaction
go

insert into lcu_contract_type_user_role
(contract_type_user_role_id, contract_type_id, user_role_def_id)
values (1079, 16, 7);

insert into lcu_contract_type_user_role
(contract_type_user_role_id, contract_type_id, user_role_def_id)
values (1080, 16, 11);

insert into lcu_contract_type_user_role
(contract_type_user_role_id, contract_type_id, user_role_def_id)
values (1081, 16, 12);

insert into lcu_contract_type_user_role
(contract_type_user_role_id, contract_type_id, user_role_def_id)
values (1082, 6, 7);

insert into lcu_contract_type_user_role
(contract_type_user_role_id, contract_type_id, user_role_def_id)
values (1083, 6, 11);

insert into lcu_contract_type_user_role
(contract_type_user_role_id, contract_type_id, user_role_def_id)
values (1084, 6, 12);


commit;